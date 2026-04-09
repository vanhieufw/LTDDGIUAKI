package com.example.ltddgiuaki.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.ltddgiuaki.data.repository.AuthRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

sealed class AuthState {
    data object Idle : AuthState()
    data object Loading : AuthState()
    data class Success(val role: String) : AuthState()
    data class Error(val message: String) : AuthState()
}

class AuthViewModel : ViewModel() {
    // Nên để Repository là private để đảm bảo tính đóng gói
    private val repo = AuthRepository()

    private val _state = MutableStateFlow<AuthState>(AuthState.Idle)
    val state: StateFlow<AuthState> = _state

    fun login(email: String, password: String) {
        viewModelScope.launch {
            _state.value = AuthState.Loading
            try {

                val user = repo.login(email, password)


                if (user != null) {
                    _state.value = AuthState.Success(user.role)
                } else {
                    _state.value = AuthState.Error("Email hoặc mật khẩu không đúng")
                }
            } catch (e: Exception) {
                _state.value = AuthState.Error(e.message ?: "Lỗi kết nối Firebase")
            }
        }
    }

    fun logout() {
        repo.logout()
        _state.value = AuthState.Idle
    }

    fun resetState() {
        _state.value = AuthState.Idle
    }
}