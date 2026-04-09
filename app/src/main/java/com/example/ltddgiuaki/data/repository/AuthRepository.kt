package com.example.ltddgiuaki.data.repository

import com.example.ltddgiuaki.data.model.User
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore
import kotlinx.coroutines.tasks.await

class AuthRepository {
    private val auth = FirebaseAuth.getInstance()
    private val db = FirebaseFirestore.getInstance()

    // Hàm login
    suspend fun login(email: String, pass: String): User? {
        val result = auth.signInWithEmailAndPassword(email, pass).await()
        val uid = result.user?.uid ?: return null
        return db.collection("users").document(uid).get().await().toObject(User::class.java)
    }

    // Hàm tạo tài khoản - QUAN TRỌNG: Để lỗi văng ra để chặn trùng
    suspend fun createUser(email: String, pass: String, name: String, role: String): String? {
        val result = auth.createUserWithEmailAndPassword(email, pass).await()
        val uid = result.user?.uid ?: return null

        val userMap = hashMapOf(
            "uid" to uid,
            "email" to email,
            "username" to name,
            "role" to role,
            "imageUrl" to ""
        )
        db.collection("users").document(uid).set(userMap).await()
        return uid
    }

    fun logout() { auth.signOut() }
    fun getCurrentUid(): String? = auth.currentUser?.uid
}