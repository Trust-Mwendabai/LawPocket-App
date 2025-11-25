package com.lawpocket.data.sync;

import android.content.Context;

import androidx.annotation.NonNull;
import androidx.work.Worker;
import androidx.work.WorkerParameters;

import com.lawpocket.LawPocketApp;

public class FirestoreSyncWorker extends Worker {
    public static final String UNIQUE_NAME = "lawpocket_firestore_sync";

    public FirestoreSyncWorker(@NonNull Context context, @NonNull WorkerParameters workerParams) {
        super(context, workerParams);
    }

    @NonNull
    @Override
    public Result doWork() {
        try {
            FirestoreSync.syncOnce(getApplicationContext(), LawPocketApp.getDb());
            return Result.success();
        } catch (Throwable t) {
            return Result.retry();
        }
    }
}
