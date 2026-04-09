package com.example.ltddgiuaki.data.repository

import android.net.Uri
import com.cloudinary.android.MediaManager
import com.cloudinary.android.callback.ErrorInfo
import com.cloudinary.android.callback.UploadCallback
import com.example.ltddgiuaki.data.model.User
import com.google.firebase.firestore.FirebaseFirestore
import kotlinx.coroutines.channels.awaitClose
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.callbackFlow
import kotlinx.coroutines.suspendCancellableCoroutine
import kotlinx.coroutines.tasks.await
import kotlin.coroutines.resume
import kotlin.coroutines.resumeWithException

class UserRepository {
    private val db = FirebaseFirestore.getInstance()
    private val authRepo = AuthRepository()

    fun getUsers(): Flow<List<User>> = callbackFlow {
        val listener = db.collection("users")
            .addSnapshotListener { snapshot, error ->
                if (error != null) return@addSnapshotListener
                val users = snapshot?.documents?.mapNotNull { it.toObject(User::class.java) } ?: emptyList()
                trySend(users)
            }
        awaitClose { listener.remove() }
    }

    private suspend fun uploadToCloudinary(uri: Uri): String = suspendCancellableCoroutine { continuation ->
        MediaManager.get().upload(uri)
            .option("unsigned", true)
            .option("upload_preset", "uor7h6we")
            .callback(object : UploadCallback {
                override fun onStart(requestId: String?) {}
                override fun onProgress(requestId: String?, bytes: Long, totalBytes: Long) {}
                override fun onSuccess(requestId: String?, resultData: Map<*, *>?) {
                    val url = resultData?.get("secure_url")?.toString() ?: ""
                    continuation.resume(url)
                }
                override fun onError(requestId: String?, error: ErrorInfo?) {
                    continuation.resumeWithException(Exception(error?.description ?: "Lỗi Cloudinary"))
                }
                override fun onReschedule(requestId: String?, error: ErrorInfo?) {}
            }).dispatch()
    }

    suspend fun addUser(email: String, password: String, username: String, role: String, imageUri: Uri?) {
        val uid = authRepo.createUser(email, password, username, role)
        if (uid != null && imageUri != null) {
            val url = uploadToCloudinary(imageUri)
            // HIẾU KIỂM TRA: Nếu model User là 'imageUrl' thì giữ nguyên, nếu là 'avatar' thì đổi tên trường này
            db.collection("users").document(uid).update("imageUrl", url).await()
        }
    }

    suspend fun updateUser(uid: String, username: String, role: String, uri: Uri?) {
        // TẠO MAP CẬP NHẬT: Phải khớp 100% tên trường trong Firestore của bạn
        val updates = hashMapOf<String, Any>(
            "username" to username,
            "role" to role
        )

        // Nếu chọn ảnh mới mới upload
        if (uri != null) {
            val url = uploadToCloudinary(uri)
            updates["imageUrl"] = url
        }

        // DÙNG .update ĐỂ TRÁNH GHI ĐÈ MẤT EMAIL
        db.collection("users").document(uid).update(updates).await()
    }

    suspend fun deleteUser(uid: String) {
        db.collection("users").document(uid).delete().await()
    }
}