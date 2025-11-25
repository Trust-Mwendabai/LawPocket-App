package com.lawpocket.data.db;

import androidx.lifecycle.LiveData;
import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.OnConflictStrategy;
import androidx.room.Query;
import androidx.room.Update;

import java.util.List;

@Dao
public interface UserDao {
    
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    long insert(User user);
    
    @Update
    void update(User user);
    
    @Delete
    void delete(User user);
    
    @Query("SELECT * FROM users WHERE email = :email LIMIT 1")
    User findByEmail(String email);
    
    @Query("SELECT * FROM users WHERE email = :email AND passwordHash = :passwordHash LIMIT 1")
    User findByEmailAndPassword(String email, String passwordHash);
    
    @Query("SELECT * FROM users WHERE id = :id LIMIT 1")
    User findById(long id);
    
    @Query("SELECT * FROM users WHERE isActive = 1")
    LiveData<List<User>> getAllActiveUsers();
    
    @Query("UPDATE users SET lastLoginDate = :timestamp WHERE id = :userId")
    void updateLastLoginDate(long userId, long timestamp);
    
    @Query("UPDATE users SET isEmailVerified = 1 WHERE id = :userId")
    void verifyEmail(long userId);
    
    @Query("UPDATE users SET isActive = 0 WHERE id = :userId")
    void deactivateUser(long userId);
    
    @Query("SELECT COUNT(*) FROM users WHERE email = :email")
    int emailExists(String email);
}
