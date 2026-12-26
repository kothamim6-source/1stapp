package com.example.data

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "totp_accounts")
data class TotpAccountEntity(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val issuer: String,
    val accountName: String,
    val secretBase32: String,
    val createdAt: Long = System.currentTimeMillis(),
)

@Entity(tableName = "password_entries")
data class PasswordEntryEntity(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val serviceName: String,
    val username: String,
    val password: String,
    val createdAt: Long = System.currentTimeMillis(),
)

@Entity(tableName = "identity_notes")
data class IdentityNoteEntity(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val category: String, // "Name & Alias" or "Contact Note"
    val label: String,
    val value: String,
    val createdAt: Long = System.currentTimeMillis(),
)
