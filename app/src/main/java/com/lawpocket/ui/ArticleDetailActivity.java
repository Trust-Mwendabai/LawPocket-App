package com.lawpocket.ui;

import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.method.ScrollingMovementMethod;
import android.text.style.BackgroundColorSpan;
import android.text.style.UnderlineSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.CompoundButton;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.lawpocket.LawPocketApp;
import com.lawpocket.R;
import com.lawpocket.data.db.Annotation;
import com.lawpocket.data.db.Citation;
import com.lawpocket.data.db.LegalArticle;
import com.lawpocket.data.repo.LawRepository;
import com.lawpocket.databinding.ActivityArticleDetailBinding;
import com.lawpocket.ui.adapters.AnnotationAdapter;
import com.lawpocket.utils.CitationGenerator;

import java.util.List;

public class ArticleDetailActivity extends AppCompatActivity {
    private static final String EXTRA_ID = "extra_id";

    public static void start(Context ctx, long id) {
        Intent i = new Intent(ctx, ArticleDetailActivity.class);
        i.putExtra(EXTRA_ID, id);
        ctx.startActivity(i);
    }

    private ActivityArticleDetailBinding binding;
    private LawRepository repo;
    private long articleId;
    private LegalArticle currentArticle;
    private List<Annotation> annotations;
    private AnnotationAdapter annotationAdapter;
    private RecyclerView annotationsRecyclerView;

    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        try {
            binding = ActivityArticleDetailBinding.inflate(getLayoutInflater());
            setContentView(binding.getRoot());
            setSupportActionBar(binding.toolbar);
            if (getSupportActionBar() != null) {
                getSupportActionBar().setDisplayHomeAsUpEnabled(true);
            }
            binding.toolbar.setNavigationOnClickListener(v -> finish());

            repo = LawPocketApp.getRepository();
            if (repo == null) {
                android.util.Log.e("ArticleDetailActivity", "Repository is null");
                Toast.makeText(this, "Application initialization failed", Toast.LENGTH_LONG).show();
                finish();
                return;
            }
            articleId = getIntent().getLongExtra(EXTRA_ID, -1);

            binding.content.setMovementMethod(new ScrollingMovementMethod());
            
            // Setup annotations
            setupAnnotations();
            
            // Setup professional tools buttons
            setupProfessionalTools();

            repo.getById(articleId).observe(this, a -> {
                if (a == null) return;
                currentArticle = a;
                binding.toolbar.setTitle(a.section + " • " + a.title);
                binding.category.setText(a.category);
                binding.content.setText(a.body);
                binding.bookmark.setOnCheckedChangeListener(null);
                binding.bookmark.setChecked(a.bookmarked);
                binding.bookmark.setOnCheckedChangeListener((CompoundButton buttonView, boolean isChecked) -> repo.toggleBookmark(a.id, isChecked));
                binding.share.setOnClickListener(v -> shareArticle(a));
                
                // Load annotations for this article
                loadAnnotations();
            });
        } catch (Exception e) {
            android.util.Log.e("ArticleDetailActivity", "Error in onCreate", e);
            Toast.makeText(this, "Error loading article: " + e.getMessage(), Toast.LENGTH_LONG).show();
            finish();
        }
    }

    private void setupAnnotations() {
        annotationAdapter = new AnnotationAdapter(this, this::onAnnotationClick, this::onAnnotationLongClick);
        // TODO: Add annotations RecyclerView to layout
    }
    
    private void setupProfessionalTools() {
        // Add annotation button
        binding.share.setOnLongClickListener(v -> {
            showAnnotationDialog();
            return true;
        });
        
        // Add citation button (reuse share button with different action)
        // TODO: Add dedicated citation button to layout
    }
    
    private void loadAnnotations() {
        // TODO: Load annotations from database and apply to text
        applyAnnotationsToText();
    }
    
    private void applyAnnotationsToText() {
        try {
            if (currentArticle == null || annotations == null) return;
            
            SpannableString spannableText = new SpannableString(currentArticle.body);
            
            for (Annotation annotation : annotations) {
                if (annotation.startIndex >= 0 && annotation.endIndex <= currentArticle.body.length()) {
                    switch (annotation.type) {
                        case "HIGHLIGHT":
                            BackgroundColorSpan highlightColor = getHighlightColor(annotation.color);
                            spannableText.setSpan(highlightColor, annotation.startIndex, annotation.endIndex, 0);
                            break;
                        case "UNDERLINE":
                            spannableText.setSpan(new UnderlineSpan(), annotation.startIndex, annotation.endIndex, 0);
                            break;
                    }
                }
            }
            
            if (binding != null) {
                binding.content.setText(spannableText);
            }
        } catch (Exception e) {
            android.util.Log.e("ArticleDetailActivity", "Error applying annotations", e);
        }
    }
    
    private BackgroundColorSpan getHighlightColor(String colorName) {
        switch (colorName) {
            case "YELLOW":
                return new BackgroundColorSpan(getResources().getColor(android.R.color.holo_orange_light));
            case "GREEN":
                return new BackgroundColorSpan(getResources().getColor(android.R.color.holo_green_light));
            case "BLUE":
                return new BackgroundColorSpan(getResources().getColor(android.R.color.holo_blue_light));
            case "PINK":
                return new BackgroundColorSpan(getResources().getColor(android.R.color.holo_purple));
            case "ORANGE":
                return new BackgroundColorSpan(getResources().getColor(android.R.color.holo_orange_dark));
            default:
                return new BackgroundColorSpan(getResources().getColor(android.R.color.holo_orange_light));
        }
    }
    
    private void showAnnotationDialog() {
        // TODO: Show annotation dialog
        Toast.makeText(this, "Annotation feature coming soon", Toast.LENGTH_SHORT).show();
    }
    
    private void showCitationDialog() {
        // TODO: Show citation generator dialog
        Toast.makeText(this, "Citation generator coming soon", Toast.LENGTH_SHORT).show();
    }
    
    private void onAnnotationClick(Annotation annotation) {
        // Show annotation details
        if (annotation.noteText != null && !annotation.noteText.isEmpty()) {
            new androidx.appcompat.app.AlertDialog.Builder(this)
                    .setTitle("Note")
                    .setMessage(annotation.noteText)
                    .setPositiveButton("OK", null)
                    .show();
        }
    }
    
    private void onAnnotationLongClick(Annotation annotation) {
        // Show options to edit/delete annotation
        String[] options = {"Edit", "Delete"};
        new androidx.appcompat.app.AlertDialog.Builder(this)
                .setTitle("Annotation Options")
                .setItems(options, (dialog, which) -> {
                    if (which == 0) {
                        // Edit annotation
                    } else {
                        // Delete annotation
                    }
                })
                .show();
    }
    
    private void shareArticle(LegalArticle a) {
        String text = a.section + " • " + a.title + "\n\n" + a.body;
        Intent send = new Intent(Intent.ACTION_SEND);
        send.setType("text/plain");
        send.putExtra(Intent.EXTRA_TEXT, text);
        startActivity(Intent.createChooser(send, "Share legal article"));
    }
    
    private void copyCitation(String citation) {
        ClipboardManager clipboard = (ClipboardManager) getSystemService(Context.CLIPBOARD_SERVICE);
        ClipData clip = ClipData.newPlainText("Citation", citation);
        clipboard.setPrimaryClip(clip);
        Toast.makeText(this, "Citation copied to clipboard", Toast.LENGTH_SHORT).show();
    }
}
