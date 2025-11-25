package com.lawpocket.ui.adapters;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.lawpocket.R;
import com.lawpocket.data.db.LegalCase;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public class CaseAdapter extends RecyclerView.Adapter<CaseAdapter.CaseViewHolder> {
    
    private List<LegalCase> cases = new ArrayList<>();
    private final Context context;
    private final OnCaseClickListener clickListener;
    private final OnCaseLongClickListener longClickListener;
    
    public interface OnCaseClickListener {
        void onCaseClick(LegalCase legalCase);
    }
    
    public interface OnCaseLongClickListener {
        void onCaseLongClick(LegalCase legalCase);
    }
    
    public CaseAdapter(Context context, OnCaseClickListener clickListener, OnCaseLongClickListener longClickListener) {
        this.context = context;
        this.clickListener = clickListener;
        this.longClickListener = longClickListener;
    }
    
    public void updateCases(List<LegalCase> newCases) {
        this.cases = newCases;
        notifyDataSetChanged();
    }
    
    @NonNull
    @Override
    public CaseViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.item_case, parent, false);
        return new CaseViewHolder(view);
    }
    
    @Override
    public void onBindViewHolder(@NonNull CaseViewHolder holder, int position) {
        LegalCase legalCase = cases.get(position);
        holder.bind(legalCase);
    }
    
    @Override
    public int getItemCount() {
        return cases.size();
    }
    
    class CaseViewHolder extends RecyclerView.ViewHolder {
        private final TextView caseNameText;
        private final TextView caseTypeText;
        private final TextView caseNumberText;
        private final TextView clientNameText;
        private final TextView descriptionText;
        private final TextView lastModifiedText;
        private final TextView articleCountText;
        
        public CaseViewHolder(@NonNull View itemView) {
            super(itemView);
            caseNameText = itemView.findViewById(R.id.caseName);
            caseTypeText = itemView.findViewById(R.id.caseType);
            caseNumberText = itemView.findViewById(R.id.caseNumber);
            clientNameText = itemView.findViewById(R.id.clientName);
            descriptionText = itemView.findViewById(R.id.description);
            lastModifiedText = itemView.findViewById(R.id.lastModified);
            articleCountText = itemView.findViewById(R.id.articleCount);
        }
        
        public void bind(LegalCase legalCase) {
            caseNameText.setText(legalCase.caseName);
            caseTypeText.setText(legalCase.caseType != null ? legalCase.caseType : "General");
            caseNumberText.setText("Case No: " + legalCase.caseNumber);
            
            if (legalCase.clientName != null && !legalCase.clientName.isEmpty()) {
                clientNameText.setText("Client: " + legalCase.clientName);
                clientNameText.setVisibility(View.VISIBLE);
            } else {
                clientNameText.setVisibility(View.GONE);
            }
            
            if (legalCase.description != null && !legalCase.description.isEmpty()) {
                descriptionText.setText(legalCase.description);
                descriptionText.setVisibility(View.VISIBLE);
            } else {
                descriptionText.setVisibility(View.GONE);
            }
            
            // Format last modified date
            SimpleDateFormat dateFormat = new SimpleDateFormat("MMM dd, yyyy", Locale.getDefault());
            lastModifiedText.setText("Updated: " + dateFormat.format(legalCase.lastModifiedDate));
            
            // TODO: Get actual article count from database
            articleCountText.setText("0 Articles");
            
            // Set click listeners
            itemView.setOnClickListener(v -> clickListener.onCaseClick(legalCase));
            itemView.setOnLongClickListener(v -> {
                longClickListener.onCaseLongClick(legalCase);
                return true;
            });
        }
    }
}
