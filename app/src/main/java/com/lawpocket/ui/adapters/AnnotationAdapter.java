package com.lawpocket.ui.adapters;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.lawpocket.R;
import com.lawpocket.data.db.Annotation;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public class AnnotationAdapter extends RecyclerView.Adapter<AnnotationAdapter.AnnotationViewHolder> {
    
    private List<Annotation> annotations = new ArrayList<>();
    private final Context context;
    private final OnAnnotationClickListener clickListener;
    private final OnAnnotationLongClickListener longClickListener;
    
    public interface OnAnnotationClickListener {
        void onAnnotationClick(Annotation annotation);
    }
    
    public interface OnAnnotationLongClickListener {
        void onAnnotationLongClick(Annotation annotation);
    }
    
    public AnnotationAdapter(Context context, OnAnnotationClickListener clickListener, OnAnnotationLongClickListener longClickListener) {
        this.context = context;
        this.clickListener = clickListener;
        this.longClickListener = longClickListener;
    }
    
    public void updateAnnotations(List<Annotation> newAnnotations) {
        this.annotations = newAnnotations;
        notifyDataSetChanged();
    }
    
    @NonNull
    @Override
    public AnnotationViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.item_annotation, parent, false);
        return new AnnotationViewHolder(view);
    }
    
    @Override
    public void onBindViewHolder(@NonNull AnnotationViewHolder holder, int position) {
        Annotation annotation = annotations.get(position);
        holder.bind(annotation);
    }
    
    @Override
    public int getItemCount() {
        return annotations.size();
    }
    
    class AnnotationViewHolder extends RecyclerView.ViewHolder {
        private final TextView typeText;
        private final TextView contentText;
        private final TextView colorText;
        private final TextView noteText;
        private final TextView dateText;
        
        public AnnotationViewHolder(@NonNull View itemView) {
            super(itemView);
            typeText = itemView.findViewById(R.id.annotationType);
            contentText = itemView.findViewById(R.id.annotationContent);
            colorText = itemView.findViewById(R.id.annotationColor);
            noteText = itemView.findViewById(R.id.annotationNote);
            dateText = itemView.findViewById(R.id.annotationDate);
        }
        
        public void bind(Annotation annotation) {
            typeText.setText(annotation.type);
            
            // Show excerpt of content (first 50 characters)
            String contentExcerpt = annotation.content.length() > 50 
                ? annotation.content.substring(0, 50) + "..." 
                : annotation.content;
            contentText.setText(contentExcerpt);
            
            // Show color if available
            if (annotation.color != null && !annotation.color.isEmpty()) {
                colorText.setText("Color: " + annotation.color);
                colorText.setVisibility(View.VISIBLE);
            } else {
                colorText.setVisibility(View.GONE);
            }
            
            // Show note if available
            if (annotation.noteText != null && !annotation.noteText.isEmpty()) {
                String noteExcerpt = annotation.noteText.length() > 30
                    ? annotation.noteText.substring(0, 30) + "..."
                    : annotation.noteText;
                noteText.setText("Note: " + noteExcerpt);
                noteText.setVisibility(View.VISIBLE);
            } else {
                noteText.setVisibility(View.GONE);
            }
            
            // Format creation date
            SimpleDateFormat dateFormat = new SimpleDateFormat("MMM dd, yyyy", Locale.getDefault());
            dateText.setText("Created: " + dateFormat.format(annotation.createdDate));
            
            // Set click listeners
            itemView.setOnClickListener(v -> clickListener.onAnnotationClick(annotation));
            itemView.setOnLongClickListener(v -> {
                longClickListener.onAnnotationLongClick(annotation);
                return true;
            });
        }
    }
}
