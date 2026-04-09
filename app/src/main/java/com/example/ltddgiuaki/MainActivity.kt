package com.example.ltddgiuaki

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.ui.Modifier
import com.cloudinary.android.MediaManager
import com.example.ltddgiuaki.navigation.AppNavigation
import com.example.ltddgiuaki.ui.theme.LTDDGIUAKITheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // KHỞI TẠO CLOUDINARY (Dùng thông số của Hiếu)
        try {
            val config = mapOf(
                "cloud_name" to "dtdalxvs3",
                "api_key" to "839363577141669",
                "api_secret" to "0jT-YwRhuXLwJqqQPgi2HToVJ-w" // Nhớ thay mã secret thật vào đây nhé
            )
            MediaManager.init(this, config)
        } catch (e: Exception) {
            // Nếu đã init rồi thì bỏ qua
        }

        setContent {
            LTDDGIUAKITheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    AppNavigation()
                }
            }
        }
    }
}