package com.atta.myapp.ui.vm

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.atta.myapp.data.entity.AccountEntity
import com.atta.myapp.data.repository.AccountRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn

@HiltViewModel
class AccountViewModel @Inject constructor(
    private val repo: AccountRepository
) : ViewModel() {
    val accounts: StateFlow<List<AccountEntity>> = repo.observeAll()
        .stateIn(viewModelScope, SharingStarted.Lazily, emptyList())

    suspend fun add(name: String) = repo.upsert(name)
    suspend fun delete(account: AccountEntity) = repo.delete(account)
}
