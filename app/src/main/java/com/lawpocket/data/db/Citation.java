package com.lawpocket.data.db;

import androidx.annotation.NonNull;
import androidx.room.Entity;
import androidx.room.ForeignKey;
import androidx.room.Index;
import androidx.room.PrimaryKey;

@Entity(tableName = "citations",
        foreignKeys = @ForeignKey(
                entity = LegalArticle.class,
                parentColumns = "id",
                childColumns = "articleId",
                onDelete = ForeignKey.CASCADE
        ),
        indices = {@Index("articleId")})
public class Citation {
    @PrimaryKey(autoGenerate = true)
    public long id;

    public long articleId;

    @NonNull
    public String citationStyle; // BLUEBOOK, APA, MLA, CHICAGO, etc.

    @NonNull
    public String formattedCitation;

    public String caseName;
    public String volume;
    public String reporter;
    public String page;
    public String court;
    public String year;
    public String url;
    public long createdDate;
    public long lastModifiedDate;

    public Citation(long articleId, @NonNull String citationStyle, @NonNull String formattedCitation,
                    String caseName, String volume, String reporter, String page, 
                    String court, String year, String url) {
        this.articleId = articleId;
        this.citationStyle = citationStyle;
        this.formattedCitation = formattedCitation;
        this.caseName = caseName;
        this.volume = volume;
        this.reporter = reporter;
        this.page = page;
        this.court = court;
        this.year = year;
        this.url = url;
        this.createdDate = System.currentTimeMillis();
        this.lastModifiedDate = System.currentTimeMillis();
    }
}
