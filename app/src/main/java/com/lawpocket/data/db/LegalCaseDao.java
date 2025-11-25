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
public interface LegalCaseDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    long insert(LegalCase legalCase);

    @Update
    void update(LegalCase legalCase);

    @Delete
    void delete(LegalCase legalCase);

    @Query("SELECT * FROM legal_cases WHERE isActive = 1 ORDER BY lastModifiedDate DESC")
    LiveData<List<LegalCase>> getAllActiveCases();

    @Query("SELECT * FROM legal_cases WHERE id = :caseId")
    LegalCase getCaseById(long caseId);

    @Query("SELECT * FROM legal_cases WHERE caseName LIKE '%' || :query || '%' OR clientName LIKE '%' || :query || '%' OR caseNumber LIKE '%' || :query || '%'")
    LiveData<List<LegalCase>> searchCases(String query);

    @Query("UPDATE legal_cases SET isActive = 0 WHERE id = :caseId")
    void archiveCase(long caseId);

    @Query("SELECT COUNT(*) FROM legal_cases WHERE isActive = 1")
    LiveData<Integer> getActiveCaseCount();
}
