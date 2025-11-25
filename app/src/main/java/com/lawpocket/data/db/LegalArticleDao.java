package com.lawpocket.data.db;

import androidx.lifecycle.LiveData;
import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.OnConflictStrategy;
import androidx.room.Query;
import androidx.room.Update;

import java.util.List;

@Dao
public interface LegalArticleDao {
    @Query("SELECT * FROM legal_articles ORDER BY section ASC")
    LiveData<List<LegalArticle>> getAll();

    @Query("SELECT * FROM legal_articles WHERE bookmarked = 1 ORDER BY section ASC")
    LiveData<List<LegalArticle>> getBookmarked();

    @Query("SELECT * FROM legal_articles WHERE section LIKE '%' || :q || '%' OR title LIKE '%' || :q || '%' OR body LIKE '%' || :q || '%' OR category LIKE '%' || :q || '%' ORDER BY section ASC")
    LiveData<List<LegalArticle>> search(String q);

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    void upsertAll(List<LegalArticle> items);

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    long insert(LegalArticle item);

    @Update
    void update(LegalArticle item);

    @Query("UPDATE legal_articles SET bookmarked = :bookmarked WHERE id = :id")
    void setBookmarked(long id, boolean bookmarked);

    @Query("SELECT * FROM legal_articles WHERE section = :section LIMIT 1")
    LegalArticle getBySection(String section);

    @Query("SELECT DISTINCT category FROM legal_articles ORDER BY category ASC")
    List<String> categories();

    @Query("SELECT * FROM legal_articles WHERE id = :id LIMIT 1")
    LiveData<LegalArticle> getById(long id);

    @Query("SELECT * FROM legal_articles WHERE (:category = '' OR category = :category) AND (:onlyBookmarks = 0 OR bookmarked = 1) AND (section LIKE '%' || :q || '%' OR title LIKE '%' || :q || '%' OR body LIKE '%' || :q || '%' OR category LIKE '%' || :q || '%') ORDER BY section ASC")
    LiveData<List<LegalArticle>> filter(String category, int onlyBookmarks, String q);
}
