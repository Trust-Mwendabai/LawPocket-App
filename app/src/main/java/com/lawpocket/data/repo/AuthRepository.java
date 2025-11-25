package com.lawpocket.data.repo;

import android.content.Context;
import android.content.SharedPreferences;
import android.util.Log;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;

import com.lawpocket.data.db.AppDatabase;
import com.lawpocket.data.db.User;
import com.lawpocket.data.db.UserDao;

import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;

public class AuthRepository {
    private static final String PREFS_NAME = "auth_prefs";
    private static final String KEY_USER_ID = "user_id";
    private static final String KEY_IS_LOGGED_IN = "is_logged_in";
    
    private final UserDao userDao;
    private final SharedPreferences prefs;
    private final Executor executor;
    private final MutableLiveData<User> currentUser = new MutableLiveData<>();
    
    public AuthRepository(Context context, AppDatabase database) {
        this.userDao = database.userDao();
        this.prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE);
        this.executor = Executors.newSingleThreadExecutor();
        
        // Check for existing session
        long userId = prefs.getLong(KEY_USER_ID, -1);
        if (userId != -1) {
            loadUser(userId);
        }
    }
    
    public LiveData<User> getCurrentUser() {
        return currentUser;
    }
    
    public boolean isLoggedIn() {
        return prefs.getBoolean(KEY_IS_LOGGED_IN, false);
    }
    
    public void login(String email, String password, AuthCallback callback) {
        executor.execute(() -> {
            try {
                String passwordHash = hashPassword(password);
                User user = userDao.findByEmailAndPassword(email, passwordHash);
                
                if (user != null && user.isActive) {
                    // Update last login
                    try {
                        userDao.updateLastLoginDate(user.id, System.currentTimeMillis());
                    } catch (Exception e) {
                        Log.w("AuthRepository", "Failed to update last login date", e);
                    }
                    
                    // Save session
                    prefs.edit()
                        .putLong(KEY_USER_ID, user.id)
                        .putBoolean(KEY_IS_LOGGED_IN, true)
                        .apply();
                    
                    currentUser.postValue(user);
                    callback.onSuccess(user);
                } else {
                    callback.onError("Invalid email or password");
                }
            } catch (Exception e) {
                Log.e("AuthRepository", "Login error", e);
                callback.onError("Login failed: " + e.getMessage());
            }
        });
    }
    
    public void register(String email, String password, String fullName, 
                        String lawFirm, String phoneNumber, AuthCallback callback) {
        executor.execute(() -> {
            try {
                // Check if email already exists
                if (userDao.emailExists(email) > 0) {
                    callback.onError("Email already registered");
                    return;
                }
                
                // Validate input
                if (email == null || email.trim().isEmpty() || !email.contains("@")) {
                    callback.onError("Invalid email address");
                    return;
                }
                
                if (password == null || password.length() < 6) {
                    callback.onError("Password must be at least 6 characters");
                    return;
                }
                
                // Create new user
                String passwordHash = hashPassword(password);
                User user = new User(email, passwordHash, fullName, lawFirm, phoneNumber);
                long userId = userDao.insert(user);
                user.id = userId;
                
                callback.onSuccess(user);
            } catch (Exception e) {
                callback.onError("Registration failed: " + e.getMessage());
            }
        });
    }
    
    public void logout() {
        executor.execute(() -> {
            // Clear session
            prefs.edit()
                .remove(KEY_USER_ID)
                .putBoolean(KEY_IS_LOGGED_IN, false)
                .apply();
            
            currentUser.postValue(null);
        });
    }
    
    private void loadUser(long userId) {
        executor.execute(() -> {
            User user = userDao.findById(userId);
            if (user != null && user.isActive) {
                currentUser.postValue(user);
            } else {
                // Clear invalid session
                logout();
            }
        });
    }
    
    private String hashPassword(String password) {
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
    
    public interface AuthCallback {
        void onSuccess(User user);
        void onError(String error);
    }
}
