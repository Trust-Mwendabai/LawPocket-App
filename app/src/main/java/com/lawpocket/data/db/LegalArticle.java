package com.lawpocket.data.db;

import androidx.annotation.NonNull;
import androidx.room.Entity;
import androidx.room.Index;
import androidx.room.PrimaryKey;

@Entity(tableName = "legal_articles", indices = {@Index(value = {"section"}, unique = false), @Index(value = {"category"})})
public class LegalArticle {
    @PrimaryKey(autoGenerate = true)
    public long id;

    @NonNull
    public String section;

    @NonNull
    public String title;

    @NonNull
    public String body;

    @NonNull
    public String category;

    public boolean bookmarked;

    public LegalArticle(@NonNull String section, @NonNull String title, @NonNull String body, @NonNull String category, boolean bookmarked) {
        this.section = section;
        this.title = title;
        this.body = body;
        this.category = category;
        this.bookmarked = bookmarked;
    }
}
