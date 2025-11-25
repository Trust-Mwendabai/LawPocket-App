package com.lawpocket.ui;

import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.CompoundButton;
import android.widget.Toast;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.LiveData;
import androidx.recyclerview.widget.LinearLayoutManager;

import com.google.android.material.chip.Chip;
import com.google.android.material.snackbar.Snackbar;
import com.lawpocket.LawPocketApp;
import com.lawpocket.R;
import com.lawpocket.data.db.LegalArticle;
import com.lawpocket.data.db.User;
import com.lawpocket.data.repo.AuthRepository;
import com.lawpocket.data.repo.LawRepository;
import com.lawpocket.databinding.ActivityMainBinding;
import com.lawpocket.data.sync.FirestoreSync;
import com.lawpocket.ui.auth.LoginActivity;

import java.util.List;

public class MainActivity extends AppCompatActivity implements LegalArticleAdapter.Listener {
    private ActivityMainBinding binding;
    private LawRepository repo;
    private AuthRepository authRepository;
    private LegalArticleAdapter adapter;
    private LiveData<List<LegalArticle>> current;
    private String selectedCategory = "";

    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        try {
            binding = ActivityMainBinding.inflate(getLayoutInflater());
            setContentView(binding.getRoot());
        } catch (Exception e) {
            android.util.Log.e("MainActivity", "Error inflating layout", e);
            Toast.makeText(this, "Error loading layout: " + e.getMessage(), Toast.LENGTH_LONG).show();
            finish();
            return;
        }
        
        repo = LawPocketApp.getRepository();
        authRepository = LawPocketApp.getAuthRepository();
        
        // Check if repositories are initialized
        if (repo == null || authRepository == null) {
            android.util.Log.e("MainActivity", "Repositories not initialized");
            Toast.makeText(this, "Application initialization failed", Toast.LENGTH_LONG).show();
            startActivity(new Intent(this, LoginActivity.class));
            finish();
            return;
        }
        
        // TEMPORARY: Skip authentication check for testing
        android.util.Log.d("MainActivity", "TEMPORARY: Skipping authentication check");
        /*
        // Check authentication with error handling
        try {
            if (!authRepository.isLoggedIn()) {
                startActivity(new Intent(this, LoginActivity.class));
                finish();
                return;
            }
        } catch (Exception e) {
            // If there's any error with auth, go to login
            android.util.Log.e("MainActivity", "Auth check failed", e);
            startActivity(new Intent(this, LoginActivity.class));
            finish();
            return;
        }
        */

        try {
            adapter = new LegalArticleAdapter(this);
            binding.recycler.setLayoutManager(new LinearLayoutManager(this));
            binding.recycler.setAdapter(adapter);

            binding.switchBookmarks.setOnCheckedChangeListener((buttonView, isChecked) -> reload());

            binding.swipeRefresh.setOnRefreshListener(() -> {
                try {
                    FirestoreSync.syncOnce(getApplicationContext(), LawPocketApp.getDb());
                    binding.swipeRefresh.setRefreshing(false);
                    Snackbar.make(binding.getRoot(), "Sync requested", Snackbar.LENGTH_SHORT).show();
                } catch (Exception e) {
                    android.util.Log.e("MainActivity", "Sync failed", e);
                    binding.swipeRefresh.setRefreshing(false);
                }
            });

            binding.search.addTextChangedListener(new TextWatcher() {
                @Override public void beforeTextChanged(CharSequence s, int start, int count, int after) {}
                @Override public void onTextChanged(CharSequence s, int start, int before, int count) {}
                @Override public void afterTextChanged(Editable s) { reload(); }
            });

            loadCategories();
            reload();
        } catch (Exception e) {
            android.util.Log.e("MainActivity", "Error during UI setup", e);
            Toast.makeText(this, "Error loading main screen: " + e.getMessage(), Toast.LENGTH_LONG).show();
            finish();
        }
    }
    
    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        try {
            getMenuInflater().inflate(R.menu.main_menu, menu);
            return true;
        } catch (Exception e) {
            android.util.Log.e("MainActivity", "Error creating options menu", e);
            return false;
        }
    }
    
    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        if (item.getItemId() == R.id.action_logout) {
            logout();
            return true;
        }
        return super.onOptionsItemSelected(item);
    }
    
    private void logout() {
        authRepository.logout();
        startActivity(new Intent(this, LoginActivity.class));
        finish();
    }

    private void observe(LiveData<List<LegalArticle>> data) {
        try {
            if (current != null) current.removeObservers(this);
            current = data;
            if (current != null) {
                current.observe(this, items -> {
                    try {
                        if (adapter != null && binding != null) {
                            adapter.submitList(items);
                            binding.empty.setVisibility(items == null || items.isEmpty() ? View.VISIBLE : View.GONE);
                        }
                    } catch (Exception e) {
                        android.util.Log.e("MainActivity", "Error in observe callback", e);
                    }
                });
            }
        } catch (Exception e) {
            android.util.Log.e("MainActivity", "Error in observe", e);
        }
    }

    private void reload() {
        try {
            String q = "";
            if (binding != null && binding.search != null && binding.search.getText() != null) {
                q = binding.search.getText().toString().trim();
            }
            if (binding != null && binding.switchBookmarks != null && repo != null) {
                observe(repo.filter(selectedCategory, binding.switchBookmarks.isChecked(), q));
            }
        } catch (Exception e) {
            android.util.Log.e("MainActivity", "Error in reload", e);
        }
    }

    @Override
    public void onToggleBookmark(LegalArticle article, boolean bookmarked) {
        try {
            if (repo != null && article != null) {
                repo.toggleBookmark(article.id, bookmarked);
            }
        } catch (Exception e) {
            android.util.Log.e("MainActivity", "Error toggling bookmark", e);
        }
    }

    @Override
    public void onClickArticle(LegalArticle article) {
        try {
            if (article != null) {
                ArticleDetailActivity.start(this, article.id);
            }
        } catch (Exception e) {
            android.util.Log.e("MainActivity", "Error clicking article", e);
        }
    }

    private void loadCategories() {
        com.lawpocket.data.repo.AppExecutors.io().execute(() -> {
            try {
                List<String> cats = repo.categoriesSync();
                runOnUiThread(() -> {
                    try {
                        if (binding == null || binding.chipGroupCategories == null) {
                            return;
                        }
                        binding.chipGroupCategories.removeAllViews();
                        Chip allChip = new Chip(this);
                        allChip.setText("All");
                        allChip.setCheckable(true);
                        allChip.setChecked(true);
                        allChip.setOnCheckedChangeListener((CompoundButton buttonView, boolean isChecked) -> {
                            if (isChecked) { selectedCategory = ""; reload(); }
                        });
                        binding.chipGroupCategories.addView(allChip);
                        if (cats != null) {
                            for (String c : cats) {
                                Chip chip = new Chip(this);
                                chip.setText(c);
                                chip.setCheckable(true);
                                chip.setOnCheckedChangeListener((CompoundButton buttonView, boolean isChecked) -> {
                                    if (isChecked) { selectedCategory = c; reload(); }
                                });
                                binding.chipGroupCategories.addView(chip);
                            }
                        }
                    } catch (Exception e) {
                        android.util.Log.e("MainActivity", "Error loading categories on UI thread", e);
                    }
                });
            } catch (Exception e) {
                android.util.Log.e("MainActivity", "Error loading categories", e);
            }
        });
    }
}
