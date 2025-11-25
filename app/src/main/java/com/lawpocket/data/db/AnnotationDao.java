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
public interface AnnotationDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    long insert(Annotation annotation);

    @Update
    void update(Annotation annotation);

    @Delete
    void delete(Annotation annotation);

    @Query("SELECT * FROM annotations WHERE articleId = :articleId ORDER BY startIndex")
    LiveData<List<Annotation>> getAnnotationsForArticle(long articleId);

    @Query("SELECT * FROM annotations WHERE articleId = :articleId AND type = :type ORDER BY startIndex")
    LiveData<List<Annotation>> getAnnotationsForArticleByType(long articleId, String type);

    @Query("SELECT * FROM annotations WHERE id = :annotationId")
    Annotation getAnnotationById(long annotationId);

    @Query("DELETE FROM annotations WHERE articleId = :articleId")
    void deleteAnnotationsForArticle(long articleId);

    @Query("SELECT COUNT(*) FROM annotations WHERE articleId = :articleId")
    LiveData<Integer> getAnnotationCountForArticle(long articleId);

    @Query("SELECT * FROM annotations WHERE noteText IS NOT NULL AND noteText != '' ORDER BY createdDate DESC")
    LiveData<List<Annotation>> getAllNotes();
}
