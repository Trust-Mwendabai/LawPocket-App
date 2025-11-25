package com.lawpocket.ui;

import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CompoundButton;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.ListAdapter;

import com.lawpocket.data.db.LegalArticle;
import com.lawpocket.databinding.ItemArticleBinding;

import java.util.ArrayList;
import java.util.List;

public class LegalArticleAdapter extends ListAdapter<LegalArticle, LegalArticleAdapter.VH> {
    public interface Listener {
        void onToggleBookmark(LegalArticle article, boolean bookmarked);
        void onClickArticle(LegalArticle article);
    }

    private final Listener listener;

    public LegalArticleAdapter(Listener listener) {
        super(DIFF);
        this.listener = listener;
    }

    private static final DiffUtil.ItemCallback<LegalArticle> DIFF = new DiffUtil.ItemCallback<LegalArticle>() {
        @Override
        public boolean areItemsTheSame(@NonNull LegalArticle oldItem, @NonNull LegalArticle newItem) {
            return oldItem.id == newItem.id;
        }

        @Override
        public boolean areContentsTheSame(@NonNull LegalArticle oldItem, @NonNull LegalArticle newItem) {
            return oldItem.id == newItem.id
                    && oldItem.bookmarked == newItem.bookmarked
                    && oldItem.section.equals(newItem.section)
                    && oldItem.title.equals(newItem.title)
                    && oldItem.body.equals(newItem.body)
                    && oldItem.category.equals(newItem.category);
        }
    };

    @NonNull
    @Override
    public VH onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        ItemArticleBinding b = ItemArticleBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false);
        return new VH(b);
    }

    @Override
    public void onBindViewHolder(@NonNull VH holder, int position) {
        try {
            LegalArticle item = getItem(position);
            if (item != null) {
                holder.bind(item);
            }
        } catch (Exception e) {
            Log.e("LegalArticleAdapter", "Error binding view holder", e);
        }
    }

    class VH extends androidx.recyclerview.widget.RecyclerView.ViewHolder {
        private final ItemArticleBinding b;
        VH(ItemArticleBinding b) {
            super(b.getRoot());
            this.b = b;
        }
        void bind(LegalArticle a) {
            b.title.setText(a.section + " • " + a.title);
            b.body.setText(a.body);
            b.category.setText(a.category);
            b.bookmark.setOnCheckedChangeListener(null);
            b.bookmark.setChecked(a.bookmarked);
            b.bookmark.setOnCheckedChangeListener((CompoundButton buttonView, boolean isChecked) -> listener.onToggleBookmark(a, isChecked));
            b.getRoot().setOnClickListener(v -> listener.onClickArticle(a));
        }
    }
}
