//package com.example.ltddgiuaki.ui.viewmodel
//
//import android.net.Uri
//import androidx.lifecycle.ViewModel
//import androidx.lifecycle.viewModelScope
//import com.example.ltddgiuaki.data.model.User
//import com.example.ltddgiuaki.data.repository.UserRepository
//import kotlinx.coroutines.flow.*
//import kotlinx.coroutines.launch
//
//sealed class UserState {
//    object Idle : UserState()
//    object Loading : UserState()
//    object Success : UserState()
//    data class Error(val message: String) : UserState()
//}
//
//class UserViewModel : ViewModel() {
//    private val repo = UserRepository()
//
//    val users: StateFlow<List<User>> = repo.getUsers()
//        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())
//
//    private val _state = MutableStateFlow<UserState>(UserState.Idle)
//    val state: StateFlow<UserState> = _state
//
//    private val _selectedUser = MutableStateFlow<User?>(null)
//    val selectedUser: StateFlow<User?> = _selectedUser
//
//    fun selectUser(user: User) { _selectedUser.value = user }
//
//    fun addUser(email: String, password: String, username: String, role: String, uri: Uri?) {
//        viewModelScope.launch {
//            _state.value = UserState.Loading
//            runCatching {
//                repo.addUser(email, password, username, role, uri)
//            }.onSuccess {
//                _state.value = UserState.Success
//            }.onFailure { exception ->
//                // Kiểm tra lỗi trùng email từ Firebase
//                val errorMsg = when {
//                    exception.message?.contains("already in use") == true ->
//                        "Email này đã được đăng ký rồi Hiếu ơi!"
//                    exception.message?.contains("password") == true ->
//                        "Mật khẩu phải có ít nhất 6 ký tự!"
//                    else -> exception.message ?: "Lỗi hệ thống không xác định"
//                }
//                _state.value = UserState.Error(errorMsg)
//            }
//        }
//    }
//
//    fun updateUser(uid: String, username: String, role: String, uri: Uri?) {
//        viewModelScope.launch {
//            _state.value = UserState.Loading
//            runCatching { repo.updateUser(uid, username, role, uri) }
//                .onSuccess { _state.value = UserState.Success }
//                .onFailure { _state.value = UserState.Error(it.message ?: "Lỗi cập nhật") }
//        }
//    }
//
//    fun deleteUser(uid: String) {
//        viewModelScope.launch {
//            runCatching { repo.deleteUser(uid) }
//                .onFailure { _state.value = UserState.Error(it.message ?: "Lỗi xóa user") }
//        }
//    }
//
//    fun resetState() { _state.value = UserState.Idle }
//}

package com.example.ltddgiuaki.ui.viewmodel

import android.net.Uri
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.ltddgiuaki.data.model.User
import com.example.ltddgiuaki.data.repository.UserRepository
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch

sealed class UserState {
    object Idle : UserState()
    object Loading : UserState()
    object Success : UserState()
    data class Error(val message: String) : UserState()
}

class UserViewModel : ViewModel() {
    private val repo = UserRepository()

    val users: StateFlow<List<User>> = repo.getUsers()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    private val _state = MutableStateFlow<UserState>(UserState.Idle)
    val state: StateFlow<UserState> = _state

    private val _selectedUser = MutableStateFlow<User?>(null)
    val selectedUser: StateFlow<User?> = _selectedUser

    fun selectUser(user: User) { _selectedUser.value = user }

    fun addUser(email: String, password: String, username: String, role: String, uri: Uri?) {
        viewModelScope.launch {
            _state.value = UserState.Loading
            runCatching { repo.addUser(email, password, username, role, uri) }
                .onSuccess { _state.value = UserState.Success }
                .onFailure { _state.value = UserState.Error(it.message ?: "Lỗi đăng ký") }
        }
    }

    fun updateUser(uid: String, username: String, role: String, uri: Uri?) {
        viewModelScope.launch {
            _state.value = UserState.Loading
            runCatching { repo.updateUser(uid, username, role, uri) }
                .onSuccess { _state.value = UserState.Success }
                .onFailure { _state.value = UserState.Error(it.message ?: "Lỗi cập nhật") }
        }
    }

    fun deleteUser(uid: String) {
        viewModelScope.launch {
            runCatching { repo.deleteUser(uid) }
                .onFailure { _state.value = UserState.Error(it.message ?: "Lỗi xóa") }
        }
    }

    fun resetState() { _state.value = UserState.Idle }
}