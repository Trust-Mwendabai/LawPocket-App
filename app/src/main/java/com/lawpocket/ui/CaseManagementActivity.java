package com.lawpocket.ui;

import android.app.AlertDialog;
import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;

import com.lawpocket.LawPocketApp;
import com.lawpocket.R;
import com.lawpocket.data.db.LegalCase;
import com.lawpocket.data.db.AppDatabase;
import com.lawpocket.data.db.LegalCaseDao;
import com.lawpocket.ui.adapters.CaseAdapter;

import java.util.List;

public class CaseManagementActivity extends AppCompatActivity {
    
    private LegalCaseDao caseDao;
    private CaseAdapter caseAdapter;
    private EditText searchEditText;
    
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_case_management);
        
        // Initialize database
        AppDatabase database = LawPocketApp.getDb();
        caseDao = database.legalCaseDao();
        
        // Setup UI
        setupToolbar();
        setupRecyclerView();
        setupSearch();
        setupAddCaseButton();
        
        // Load cases
        loadCases();
    }
    
    private void setupToolbar() {
        findViewById(R.id.toolbar).setOnClickListener(v -> finish());
    }
    
    private void setupRecyclerView() {
        androidx.recyclerview.widget.RecyclerView recyclerView = findViewById(R.id.casesRecyclerView);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        
        caseAdapter = new CaseAdapter(this, this::onCaseClick, this::onCaseLongClick);
        recyclerView.setAdapter(caseAdapter);
    }
    
    private void setupSearch() {
        searchEditText = findViewById(R.id.searchCases);
        searchEditText.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {}
            
            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                searchCases(s.toString());
            }
            
            @Override
            public void afterTextChanged(Editable s) {}
        });
    }
    
    private void setupAddCaseButton() {
        findViewById(R.id.addCaseBtn).setOnClickListener(v -> showAddCaseDialog());
    }
    
    private void loadCases() {
        caseDao.getAllActiveCases().observe(this, cases -> {
            caseAdapter.updateCases(cases);
            updateCaseCount(cases.size());
        });
    }
    
    private void searchCases(String query) {
        if (query.isEmpty()) {
            loadCases();
        } else {
            caseDao.searchCases(query).observe(this, cases -> {
                caseAdapter.updateCases(cases);
                updateCaseCount(cases.size());
            });
        }
    }
    
    private void updateCaseCount(int count) {
        TextView countView = findViewById(R.id.caseCount);
        countView.setText(String.valueOf(count));
    }
    
    private void onCaseClick(LegalCase legalCase) {
        // Open case details or assign articles to case
        // TODO: Create CaseDetailActivity
        // Intent intent = new Intent(this, CaseDetailActivity.class);
        // intent.putExtra("caseId", legalCase.id);
        // startActivity(intent);
        
        // For now, just show a toast
        Toast.makeText(this, "Case: " + legalCase.caseName, Toast.LENGTH_SHORT).show();
    }
    
    private void onCaseLongClick(LegalCase legalCase) {
        showCaseOptionsDialog(legalCase);
    }
    
    private void showAddCaseDialog() {
        View dialogView = LayoutInflater.from(this).inflate(R.layout.dialog_add_case, null);
        
        EditText caseNameEdit = dialogView.findViewById(R.id.caseName);
        EditText caseNumberEdit = dialogView.findViewById(R.id.caseNumber);
        EditText clientNameEdit = dialogView.findViewById(R.id.clientName);
        EditText descriptionEdit = dialogView.findViewById(R.id.description);
        EditText caseTypeEdit = dialogView.findViewById(R.id.caseType);
        
        AlertDialog dialog = new AlertDialog.Builder(this)
                .setTitle("Add New Case")
                .setView(dialogView)
                .setPositiveButton("Save", null)
                .setNegativeButton("Cancel", null)
                .create();
        
        dialog.show();
        
        dialog.getButton(AlertDialog.BUTTON_POSITIVE).setOnClickListener(v -> {
            String caseName = caseNameEdit.getText().toString().trim();
            String caseNumber = caseNumberEdit.getText().toString().trim();
            String clientName = clientNameEdit.getText().toString().trim();
            String description = descriptionEdit.getText().toString().trim();
            String caseType = caseTypeEdit.getText().toString().trim();
            
            if (caseName.isEmpty() || caseNumber.isEmpty()) {
                Toast.makeText(this, "Case name and number are required", Toast.LENGTH_SHORT).show();
                return;
            }
            
            LegalCase newCase = new LegalCase(caseName, caseNumber, clientName, description, caseType);
            
            new Thread(() -> {
                long caseId = caseDao.insert(newCase);
                runOnUiThread(() -> {
                    Toast.makeText(this, "Case created successfully", Toast.LENGTH_SHORT).show();
                    dialog.dismiss();
                });
            }).start();
        });
    }
    
    private void showCaseOptionsDialog(LegalCase legalCase) {
        String[] options = {"Edit Case", "View Articles", "Archive Case", "Delete"};
        
        new AlertDialog.Builder(this)
                .setTitle(legalCase.caseName)
                .setItems(options, (dialog, which) -> {
                    switch (which) {
                        case 0: // Edit
                            showEditCaseDialog(legalCase);
                            break;
                        case 1: // View Articles
                            // Open articles filtered by this case
                            break;
                        case 2: // Archive
                            archiveCase(legalCase);
                            break;
                        case 3: // Delete
                            showDeleteConfirmation(legalCase);
                            break;
                    }
                })
                .show();
    }
    
    private void showEditCaseDialog(LegalCase legalCase) {
        // Similar to add case dialog but pre-filled with existing data
        // Implementation similar to showAddCaseDialog
    }
    
    private void archiveCase(LegalCase legalCase) {
        new Thread(() -> {
            caseDao.archiveCase(legalCase.id);
            runOnUiThread(() -> Toast.makeText(this, "Case archived", Toast.LENGTH_SHORT).show());
        }).start();
    }
    
    private void showDeleteConfirmation(LegalCase legalCase) {
        new AlertDialog.Builder(this)
                .setTitle("Delete Case")
                .setMessage("Are you sure you want to delete '" + legalCase.caseName + "'? This action cannot be undone.")
                .setPositiveButton("Delete", (dialog, which) -> {
                    new Thread(() -> {
                        caseDao.delete(legalCase);
                        runOnUiThread(() -> Toast.makeText(this, "Case deleted", Toast.LENGTH_SHORT).show());
                    }).start();
                })
                .setNegativeButton("Cancel", null)
                .show();
    }
}
