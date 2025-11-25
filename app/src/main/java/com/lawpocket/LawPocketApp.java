package com.lawpocket;

import android.app.Application;
import android.util.Log;

import androidx.room.Room;

import com.lawpocket.data.db.AppDatabase;
import com.lawpocket.data.db.LocalSeeder;
import com.lawpocket.data.db.User;
import com.lawpocket.data.repo.AuthRepository;
import com.lawpocket.data.repo.LawRepository;

import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
// Firebase imports temporarily disabled
// import androidx.work.Constraints;
// import androidx.work.ExistingPeriodicWorkPolicy;
// import androidx.work.NetworkType;
// import androidx.work.PeriodicWorkRequest;
// import androidx.work.WorkManager;
// import com.lawpocket.data.sync.FirestoreSyncWorker;
// import com.lawpocket.data.sync.FirestoreSeeder;
// import com.lawpocket.data.sync.FirestoreSync;

public class LawPocketApp extends Application {
    private static final String TAG = "LawPocketApp";
    private static AppDatabase db;
    private static LawRepository repository;
    private static AuthRepository authRepository;

    @Override
    public void onCreate() {
        super.onCreate();
        Log.d(TAG, "Application onCreate started");
        
        // Set up global exception handler
        Thread.setDefaultUncaughtExceptionHandler((thread, throwable) -> {
            Log.e(TAG, "Uncaught exception in thread: " + thread.getName(), throwable);
            throwable.printStackTrace();
        });
        
        try {
            // Initialize database
            Log.d(TAG, "Initializing database...");
            db = Room.databaseBuilder(getApplicationContext(), AppDatabase.class, "lawpocket.db")
                    .fallbackToDestructiveMigration()
                    .addCallback(AppDatabase.getPrepopulateCallback(getApplicationContext()))
                    .build();
            Log.d(TAG, "Database initialized successfully");
            
            // Initialize repositories
            Log.d(TAG, "Initializing repositories...");
            repository = new LawRepository(db);
            authRepository = new AuthRepository(getApplicationContext(), db);
            Log.d(TAG, "Repositories initialized successfully");
            
            // Seed local data
            Log.d(TAG, "Seeding local data...");
            try {
                LocalSeeder.seedMinor(db);
                Log.d(TAG, "Local data seeded successfully");
            } catch (Exception e) {
                Log.w(TAG, "Local seeding failed, continuing without it", e);
            }
            
            // Add test user for development (on background thread to avoid blocking)
            Log.d(TAG, "Scheduling test user creation...");
            try {
                new Thread(() -> {
                    try {
                        Thread.sleep(1000); // Wait for database to be fully ready
                        User testUser = db.userDao().findByEmail("test@example.com");
                        if (testUser == null) {
                            User user = new User("test@example.com", hashPassword("password123"), "Test User", "Test Law Firm", "1234567890");
                            db.userDao().insert(user);
                            Log.d(TAG, "Test user added successfully");
                        } else {
                            Log.d(TAG, "Test user already exists");
                        }
                    } catch (Exception e) {
                        Log.w(TAG, "Failed to add test user", e);
                    }
                }).start();
            } catch (Exception e) {
                Log.w(TAG, "Test user setup failed", e);
            }

            // Initialize Firebase/Firestore (temporarily disabled)
            try {
                Log.d(TAG, "Firebase temporarily disabled - skipping Firestore initialization");
                // FirestoreSeeder.seedMajorIfNeeded(getApplicationContext());
                // FirestoreSync.syncOnce(getApplicationContext(), db);
                Log.d(TAG, "Firebase initialization skipped");
            } catch (Exception e) {
                Log.w(TAG, "Firebase initialization failed, continuing without it", e);
            }

            // Setup periodic sync (temporarily disabled)
            try {
                Log.d(TAG, "Periodic sync temporarily disabled - skipping WorkManager setup");
                // Constraints constraints = new Constraints.Builder()
                //         .setRequiredNetworkType(NetworkType.CONNECTED)
                //         .build();
                // PeriodicWorkRequest periodic = new PeriodicWorkRequest.Builder(
                //         FirestoreSyncWorker.class,
                //         12, java.util.concurrent.TimeUnit.HOURS)
                //         .setConstraints(constraints)
                //         .build();
                // WorkManager.getInstance(this).enqueueUniquePeriodicWork(
                //         FirestoreSyncWorker.UNIQUE_NAME,
                //         ExistingPeriodicWorkPolicy.KEEP,
                //         periodic
                // );
                Log.d(TAG, "Periodic sync setup skipped");
            } catch (Exception e) {
                Log.w(TAG, "Periodic sync setup failed, continuing without it", e);
            }
            
            Log.d(TAG, "Application initialization completed successfully");
            
        } catch (Throwable e) {
            Log.e(TAG, "CRITICAL: Application initialization failed", e);
            e.printStackTrace();
            // Don't re-throw, let the app continue but log the error
            // Try to at least create a minimal database
            try {
                if (db == null) {
                    db = Room.databaseBuilder(getApplicationContext(), AppDatabase.class, "lawpocket.db")
                            .fallbackToDestructiveMigration()
                            .build();
                }
                if (repository == null) {
                    repository = new LawRepository(db);
                }
                if (authRepository == null) {
                    authRepository = new AuthRepository(getApplicationContext(), db);
                }
            } catch (Throwable t) {
                Log.e(TAG, "Failed to create minimal database", t);
            }
        }
    }

    public static AppDatabase getDb() {
        if (db == null) {
            Log.e(TAG, "Database accessed before initialization!");
        }
        return db;
    }

    public static LawRepository getRepository() {
        if (repository == null) {
            Log.e(TAG, "Repository accessed before initialization!");
        }
        return repository;
    }

    public static AuthRepository getAuthRepository() {
        if (authRepository == null) {
            Log.e(TAG, "AuthRepository accessed before initialization!");
        }
        return authRepository;
    }
    
    private static String hashPassword(String password) {
        try {
            MessageDigest digest = MessageDigest.getInstance("SHA-256");
            byte[] hash = digest.digest(password.getBytes());
            StringBuilder hexString = new StringBuilder();
            for (byte b : hash) {
                String hex = Integer.toHexString(0xff & b);
                if (hex.length() == 1) hexString.append('0');
                hexString.append(hex);
            }
            return hexString.toString();
        } catch (NoSuchAlgorithmException e) {
            throw new RuntimeException("Failed to hash password", e);
        }
    }
}
