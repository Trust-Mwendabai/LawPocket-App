package com.lawpocket.data.db;

import androidx.annotation.NonNull;
import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "users")
public class User {
    @PrimaryKey(autoGenerate = true)
    public long id;

    @NonNull
    public String email;

    @NonNull
    public String passwordHash;

    public String fullName;
    public String lawFirm;
    public String phoneNumber;
    public boolean isEmailVerified;
    public long createdDate;
    public long lastLoginDate;
    public boolean isActive;

    public User(@NonNull String email, @NonNull String passwordHash, String fullName, 
                String lawFirm, String phoneNumber) {
        this.email = email;
        this.passwordHash = passwordHash;
        this.fullName = fullName;
        this.lawFirm = lawFirm;
        this.phoneNumber = phoneNumber;
        this.isEmailVerified = false;
        this.createdDate = System.currentTimeMillis();
        this.lastLoginDate = 0;
        this.isActive = true;
    }
}
