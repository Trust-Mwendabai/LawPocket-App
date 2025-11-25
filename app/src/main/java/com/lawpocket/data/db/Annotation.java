package com.lawpocket.data.db;

import androidx.annotation.NonNull;
import androidx.room.Entity;
import androidx.room.ForeignKey;
import androidx.room.Index;
import androidx.room.PrimaryKey;

@Entity(tableName = "annotations",
        foreignKeys = @ForeignKey(
                entity = LegalArticle.class,
                parentColumns = "id",
                childColumns = "articleId",
                onDelete = ForeignKey.CASCADE
        ),
        indices = {@Index("articleId")})
public class Annotation {
    @PrimaryKey(autoGenerate = true)
    public long id;

    public long articleId;

    @NonNull
    public String type; // HIGHLIGHT, UNDERLINE, NOTE

    @NonNull
    public String content;

    public int startIndex;
    public int endIndex;
    public String color; // YELLOW, GREEN, BLUE, PINK, etc.
    public String noteText;
    public long createdDate;
    public long lastModifiedDate;

    public Annotation(long articleId, @NonNull String type, @NonNull String content, 
                     int startIndex, int endIndex, String color, String noteText) {
        this.articleId = articleId;
        this.type = type;
        this.content = content;
        this.startIndex = startIndex;
        this.endIndex = endIndex;
        this.color = color;
        this.noteText = noteText;
        this.createdDate = System.currentTimeMillis();
        this.lastModifiedDate = System.currentTimeMillis();
    }
}
