package com.lawpocket.data.repo;

import androidx.lifecycle.LiveData;

import com.lawpocket.data.db.AppDatabase;
import com.lawpocket.data.db.LegalArticle;

import java.util.List;

public class LawRepository {
    private final AppDatabase db;

    public LawRepository(AppDatabase db) {
        this.db = db;
    }

    public LiveData<List<LegalArticle>> getAll() {
        return db.legalArticleDao().getAll();
    }

    public LiveData<List<LegalArticle>> getBookmarked() {
        return db.legalArticleDao().getBookmarked();
    }

    public LiveData<List<LegalArticle>> search(String q) {
        return db.legalArticleDao().search(q);
    }

    public void toggleBookmark(long id, boolean bookmarked) {
        AppExecutors.io().execute(() -> db.legalArticleDao().setBookmarked(id, bookmarked));
    }

    public LiveData<List<LegalArticle>> filter(String category, boolean onlyBookmarks, String q) {
        return db.legalArticleDao().filter(category == null ? "" : category, onlyBookmarks ? 1 : 0, q == null ? "" : q);
    }

    public LiveData<LegalArticle> getById(long id) {
        return db.legalArticleDao().getById(id);
    }

    public List<String> categoriesSync() {
        return db.legalArticleDao().categories();
    }
}
