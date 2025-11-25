package com.lawpocket.data.sync;

import android.content.Context;
import android.util.Log;

import com.google.firebase.FirebaseApp;
import com.google.firebase.firestore.DocumentSnapshot;
import com.google.firebase.firestore.FirebaseFirestore;
import com.lawpocket.data.db.AppDatabase;
import com.lawpocket.data.db.LegalArticle;
import com.lawpocket.data.db.LegalArticleDao;
import com.lawpocket.data.repo.AppExecutors;

import java.util.ArrayList;
import java.util.List;

public class FirestoreSync {
    private static final String TAG = "FirestoreSync";

    public static boolean isFirebaseReady(Context context) {
        try {
            return FirebaseApp.getApps(context) != null && !FirebaseApp.getApps(context).isEmpty();
        } catch (Throwable t) {
            return false;
        }
    }

    public static void syncOnce(Context context, AppDatabase db) {
        if (!isFirebaseReady(context)) {
            Log.d(TAG, "Firebase not configured; skipping sync.");
            return;
        }
        FirebaseFirestore fs = FirebaseFirestore.getInstance();
        fs.collection("articles").get()
                .addOnSuccessListener(AppExecutors.io(), qs -> {
                    List<LegalArticle> toInsert = new ArrayList<>();
                    LegalArticleDao dao = db.legalArticleDao();
                    for (DocumentSnapshot d : qs.getDocuments()) {
                        String section = safeString(d.getString("section"));
                        String title = safeString(d.getString("title"));
                        String body = safeString(d.getString("body"));
                        String category = safeString(d.getString("category"));
                        boolean bookmarkedRemote = boolValue(d.get("bookmarked"));
                        if (section.isEmpty()) continue;
                        LegalArticle existing = dao.getBySection(section);
                        boolean keepBookmark = existing != null ? existing.bookmarked : bookmarkedRemote;
                        LegalArticle item = new LegalArticle(section, title, body, category, keepBookmark);
                        if (existing != null) item.id = existing.id;
                        toInsert.add(item);
                    }
                    if (!toInsert.isEmpty()) dao.upsertAll(toInsert);
                })
                .addOnFailureListener(e -> Log.w(TAG, "Sync failed", e));
    }

    private static String safeString(String s) { return s == null ? "" : s; }
    private static boolean boolValue(Object o) {
        if (o instanceof Boolean) return (Boolean) o;
        if (o instanceof String) return Boolean.parseBoolean((String) o);
        if (o instanceof Number) return ((Number) o).intValue() != 0;
        return false;
    }
}
