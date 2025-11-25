package com.lawpocket.data.db;

import com.lawpocket.data.repo.AppExecutors;

public final class LocalSeeder {
    private LocalSeeder() {}

    public static void seedMinor(AppDatabase db) {
        AppExecutors.io().execute(() -> {
            try {
                LegalArticleDao dao = db.legalArticleDao();
                maybeInsert(dao, new LegalArticle("16", "Grounds for Divorce",
                        "Lists circumstances for dissolution of marriage including adultery, cruelty, desertion, and irretrievable breakdown.",
                        "Family", false));
                maybeInsert(dao, new LegalArticle("54", "Maintenance",
                        "Empowers courts to issue maintenance orders for spouses and children, ensuring support based on needs and ability to pay.",
                        "Family", false));
                maybeInsert(dao, new LegalArticle("Common Law Principle", "Contract Formation",
                        "A valid contract requires offer, acceptance, consideration, intention to create legal relations, and capacity; courts rely on English common law with local statutes.",
                        "Civil", false));
                maybeInsert(dao, new LegalArticle("3", "Admissibility",
                        "Evidence must be relevant and legally obtained to be admissible; provides general rules for evaluation.",
                        "Civil/Criminal Procedure", false));
            } catch (Throwable ignored) {
            }
        });
    }

    private static void maybeInsert(LegalArticleDao dao, LegalArticle item) {
        LegalArticle existing = dao.getBySection(item.section);
        if (existing == null) {
            dao.insert(item);
        }
    }
}
