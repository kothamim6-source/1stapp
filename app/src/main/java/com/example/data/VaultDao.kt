package com.example.data

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface VaultDao {
    @Query("SELECT * FROM totp_accounts ORDER BY createdAt DESC")
    fun observeTotpAccounts(): Flow<List<TotpAccountEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertTotpAccount(account: TotpAccountEntity)

    @Query("DELETE FROM totp_accounts WHERE id = :id")
    suspend fun deleteTotpAccount(id: Int)

    @Query("SELECT * FROM password_entries ORDER BY createdAt DESC")
    fun observePasswordEntries(): Flow<List<PasswordEntryEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertPasswordEntry(entry: PasswordEntryEntity)

    @Query("DELETE FROM password_entries WHERE id = :id")
    suspend fun deletePasswordEntry(id: Int)

    @Query("SELECT * FROM identity_notes ORDER BY createdAt DESC")
    fun observeIdentityNotes(): Flow<List<IdentityNoteEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertIdentityNote(note: IdentityNoteEntity)

    @Query("DELETE FROM identity_notes WHERE id = :id")
    suspend fun deleteIdentityNote(id: Int)

    @Query("DELETE FROM totp_accounts")
    suspend fun clearAllTotpAccounts()

    @Query("DELETE FROM password_entries")
    suspend fun clearAllPasswordEntries()

    @Query("DELETE FROM identity_notes")
    suspend fun clearAllIdentityNotes()
}
