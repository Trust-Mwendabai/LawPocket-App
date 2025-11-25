package com.lawpocket.data.db;

import android.content.Context;

import androidx.annotation.NonNull;
import androidx.room.Database;
import androidx.room.Room;
import androidx.room.RoomDatabase;
import androidx.sqlite.db.SupportSQLiteDatabase;

import java.util.concurrent.Executors;

@Database(entities = {LegalArticle.class, LegalCase.class, Annotation.class, Citation.class, User.class}, version = 2, exportSchema = false)
public abstract class AppDatabase extends RoomDatabase {
    public abstract LegalArticleDao legalArticleDao();
    public abstract LegalCaseDao legalCaseDao();
    public abstract AnnotationDao annotationDao();
    public abstract CitationDao citationDao();
    public abstract UserDao userDao();

    public static RoomDatabase.Callback getPrepopulateCallback(Context context) {
        return new RoomDatabase.Callback() {
            @Override
            public void onCreate(@NonNull SupportSQLiteDatabase db) {
                super.onCreate(db);
                Executors.newSingleThreadExecutor().execute(() -> {
                    db.execSQL("INSERT INTO legal_articles (id, section, title, body, category, bookmarked) VALUES (NULL, 'S. 10', 'Arrest without Warrant', 'A police officer may arrest without warrant under conditions ...', 'Criminal Procedure', 0)");
                    db.execSQL("INSERT INTO legal_articles (id, section, title, body, category, bookmarked) VALUES (NULL, 'S. 45', 'Speed Limits', 'The prescribed speed limits for urban areas are ...', 'Traffic', 0)");
                    db.execSQL("INSERT INTO legal_articles (id, section, title, body, category, bookmarked) VALUES (NULL, 'S. 78', 'Search and Seizure', 'Procedure for conducting searches and seizures ...', 'Evidence', 0)");
                    // Minor local entries (available offline by default)
                    db.execSQL("INSERT INTO legal_articles (id, section, title, body, category, bookmarked) VALUES (NULL, '16', 'Grounds for Divorce', 'Lists circumstances for dissolution of marriage including adultery, cruelty, desertion, and irretrievable breakdown.', 'Family', 0)");
                    db.execSQL("INSERT INTO legal_articles (id, section, title, body, category, bookmarked) VALUES (NULL, '54', 'Maintenance', 'Empowers courts to issue maintenance orders for spouses and children, ensuring support based on needs and ability to pay.', 'Family', 0)");
                    db.execSQL("INSERT INTO legal_articles (id, section, title, body, category, bookmarked) VALUES (NULL, 'Common Law Principle', 'Contract Formation', 'A valid contract requires offer, acceptance, consideration, intention to create legal relations, and capacity; courts rely on English common law with local statutes.', 'Civil', 0)");
                    db.execSQL("INSERT INTO legal_articles (id, section, title, body, category, bookmarked) VALUES (NULL, '3', 'Admissibility', 'Evidence must be relevant and legally obtained to be admissible; provides general rules for evaluation.', 'Civil/Criminal Procedure', 0)");
                });
            }
        };
    }
}
