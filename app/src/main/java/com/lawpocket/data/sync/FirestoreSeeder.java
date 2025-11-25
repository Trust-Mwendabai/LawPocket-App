package com.lawpocket.data.sync;

import android.content.Context;
import android.content.SharedPreferences;
import android.util.Log;

import androidx.annotation.Nullable;

import com.google.firebase.firestore.FirebaseFirestore;

import java.util.HashMap;
import java.util.Map;

/** Seeds major laws into Firestore once, if Firebase is configured. */
public final class FirestoreSeeder {
    private static final String TAG = "FirestoreSeeder";
    private static final String PREFS = "lawpocket_seed_prefs";
    private static final String KEY_MAJOR_DONE = "seed_major_done";

    private FirestoreSeeder() {}

    public static void seedMajorIfNeeded(Context context) {
        if (!FirestoreSync.isFirebaseReady(context)) return;
        SharedPreferences sp = context.getSharedPreferences(PREFS, Context.MODE_PRIVATE);
        if (sp.getBoolean(KEY_MAJOR_DONE, false)) return;
        try {
            FirebaseFirestore fs = FirebaseFirestore.getInstance();
            // Batch-like simple writes (fire-and-forget). If any fail, we won't set the done flag.
            put(fs, doc("272", "Theft", "Defines theft as the dishonest appropriation of property belonging to another with intent to permanently deprive the owner; elements include dishonesty, intention, and lack of consent.", "Criminal"));
            put(fs, doc("295", "Assault Causing Bodily Harm", "Criminalises any unlawful assault that results in physical injury, pain, or harm; emphasizes the unlawful nature of the attack and resultant bodily harm.", "Criminal"));
            put(fs, doc("230", "Fraud", "Penalises deceit, false representations, or fraudulent conduct to obtain money, goods, or advantage; includes fraudulent disposition of property and abuse of trust.", "Criminal"));
            put(fs, doc("319A", "Defilement", "Offence to have unlawful carnal knowledge of a child under sixteen; imposes severe penalties due to inability of minors to legally consent.", "Criminal"));

            put(fs, doc("Article 11", "Fundamental Rights", "Guarantees basic human rights and freedoms for every person without discrimination, including equality, liberty, security, and protection of the law.", "Constitutional"));
            put(fs, doc("Article 20", "Freedom of Expression", "Grants the right to freely express ideas, opinions, and information; sets lawful limitations such as public security or morality.", "Constitutional"));
            put(fs, doc("Article 60", "Political Rights", "Outlines the role and responsibilities of political parties, ensuring pluralism, transparency, and accountability.", "Constitutional"));

            put(fs, doc("57", "Unauthorized Access", "Offence to intentionally access a computer system or data without permission; protects systems from intrusion and breaches.", "Cyber"));
            put(fs, doc("60", "Digital Forgery", "Criminalises manipulation, alteration, or creation of digital data with intent to deceive or commit fraud.", "Cyber"));

            // Mark as done
            sp.edit().putBoolean(KEY_MAJOR_DONE, true).apply();
        } catch (Throwable t) {
            Log.w(TAG, "Seeding failed", t);
        }
    }

    private static void put(FirebaseFirestore fs, Map<String, Object> m) {
        fs.collection("articles").add(m);
    }

    private static Map<String, Object> doc(String section, String title, String body, String category) {
        Map<String, Object> m = new HashMap<>();
        m.put("section", section);
        m.put("title", title);
        m.put("body", body);
        m.put("category", category);
        m.put("bookmarked", false);
        return m;
    }
}
