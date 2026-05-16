package com.sisteminformasi.g_keychan.data

import kotlinx.coroutines.flow.Flow

class CredentialRepository(private val credentialDao: CredentialDao) {
    val allCredentials: Flow<List<Credential>> = credentialDao.getAllCredentials()

    fun getCredentialsByCategory(category: String): Flow<List<Credential>> {
        return credentialDao.getCredentialsByCategory(category)
    }

    suspend fun getCredentialById(id: Long): Credential? {
        return credentialDao.getCredentialById(id)
    }

    suspend fun insert(credential: Credential) {
        credentialDao.insertCredential(credential)
    }

    suspend fun update(credential: Credential) {
        credentialDao.updateCredential(credential)
    }

    suspend fun delete(credential: Credential) {
        credentialDao.deleteCredential(credential)
    }
}
