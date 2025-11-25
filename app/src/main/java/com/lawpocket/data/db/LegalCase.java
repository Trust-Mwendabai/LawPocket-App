package com.lawpocket.data.db;

import androidx.annotation.NonNull;
import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "legal_cases")
public class LegalCase {
    @PrimaryKey(autoGenerate = true)
    public long id;

    @NonNull
    public String caseName;

    @NonNull
    public String caseNumber;

    public String clientName;
    public String description;
    public String caseType; // Civil, Criminal, Corporate, etc.
    public long createdDate;
    public long lastModifiedDate;
    public boolean isActive;

    public LegalCase(@NonNull String caseName, @NonNull String caseNumber, 
                     String clientName, String description, String caseType) {
        this.caseName = caseName;
        this.caseNumber = caseNumber;
        this.clientName = clientName;
        this.description = description;
        this.caseType = caseType;
        this.createdDate = System.currentTimeMillis();
        this.lastModifiedDate = System.currentTimeMillis();
        this.isActive = true;
    }
}
