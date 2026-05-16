package com.sisteminformasi.g_keychan.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.sisteminformasi.g_keychan.data.Credential
import com.sisteminformasi.g_keychan.data.CredentialRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.launch

class CredentialViewModel(private val repository: CredentialRepository) : ViewModel() {

    val allCredentials: Flow<List<Credential>> = repository.allCredentials

    fun getCredentialsByCategory(category: String): Flow<List<Credential>> {
        return repository.getCredentialsByCategory(category)
    }

    fun insert(credential: Credential) = viewModelScope.launch {
        repository.insert(credential)
    }

    fun update(credential: Credential) = viewModelScope.launch {
        repository.update(credential)
    }

    fun delete(credential: Credential) = viewModelScope.launch {
        repository.delete(credential)
    }
}

class CredentialViewModelFactory(private val repository: CredentialRepository) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(CredentialViewModel::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return CredentialViewModel(repository) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}
