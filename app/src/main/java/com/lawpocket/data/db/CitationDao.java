package com.lawpocket.data.db;

import androidx.lifecycle.LiveData;
import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.OnConflictStrategy;
import androidx.room.Query;
import androidx.room.Update;

import java.util.List;

@Dao
public interface CitationDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    long insert(Citation citation);

    @Update
    void update(Citation citation);

    @Delete
    void delete(Citation citation);

    @Query("SELECT * FROM citations WHERE articleId = :articleId ORDER BY createdDate DESC")
    LiveData<List<Citation>> getCitationsForArticle(long articleId);

    @Query("SELECT * FROM citations WHERE articleId = :articleId AND citationStyle = :style")
    LiveData<List<Citation>> getCitationsForArticleByStyle(long articleId, String style);

    @Query("SELECT * FROM citations WHERE id = :citationId")
    Citation getCitationById(long citationId);

    @Query("DELETE FROM citations WHERE articleId = :articleId")
    void deleteCitationsForArticle(long articleId);

    @Query("SELECT COUNT(*) FROM citations WHERE articleId = :articleId")
    LiveData<Integer> getCitationCountForArticle(long articleId);

    @Query("SELECT * FROM citations ORDER BY createdDate DESC LIMIT :limit")
    LiveData<List<Citation>> getRecentCitations(int limit);
}
