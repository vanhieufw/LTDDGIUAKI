package com.example.ltddgiuaki.navigation

import androidx.compose.runtime.Composable
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.ltddgiuaki.ui.screen.AddEditUserScreen
import com.example.ltddgiuaki.ui.screen.AdminScreen
import com.example.ltddgiuaki.ui.screen.LoginScreen
import com.example.ltddgiuaki.ui.screen.RegisterScreen // Import file mới tạo
import com.example.ltddgiuaki.ui.viewmodel.UserViewModel // ✅ THÊM IMPORT NÀY

sealed class Route(val path: String) {
    data object Login : Route("login")
    data object Admin : Route("admin")
    data object UserHome : Route("user_home")
    data object AddUser : Route("add_user")
    data object EditUser : Route("edit_user")
    data object Register : Route("register") // Route dành riêng cho đăng ký
}

@Composable
fun AppNavigation() {
    val navController = rememberNavController()

    // ✅ CHỈ THÊM DÒNG NÀY - share 1 instance UserViewModel cho toàn app
    val userViewModel: UserViewModel = viewModel()

    NavHost(navController = navController, startDestination = Route.Login.path) {

        // MÀN HÌNH ĐĂNG NHẬP
        composable(Route.Login.path) {
            LoginScreen(
                onLoginSuccess = { role ->
                    if (role == "admin") {
                        navController.navigate(Route.Admin.path) {
                            popUpTo(Route.Login.path) { inclusive = true }
                        }
                    } else {
                        navController.navigate(Route.UserHome.path) {
                            popUpTo(Route.Login.path) { inclusive = true }
                        }
                    }
                },
                // Thêm callback để chuyển sang trang Register
                onRegisterClick = {
                    navController.navigate(Route.Register.path)
                }
            )
        }

        // MÀN HÌNH ĐĂNG KÝ (MỚI)
        composable(Route.Register.path) {
            RegisterScreen(
                onRegisterSuccess = {
                    // Đăng ký xong quay về Login
                    navController.popBackStack()
                },
                onBack = {
                    navController.popBackStack()
                }
            )
        }

        // MÀN HÌNH ADMIN (QUẢN LÝ USER)
        composable(Route.Admin.path) {
            AdminScreen(
                onAddClick = { navController.navigate(Route.AddUser.path) },
                onEditClick = { navController.navigate(Route.EditUser.path) },
                onLogout = {
                    navController.navigate(Route.Login.path) {
                        popUpTo(Route.Login.path) { inclusive = true }
                    }
                },
                vm = userViewModel // ✅ THÊM DÒNG NÀY
            )
        }

        // MÀN HÌNH USER THƯỜNG
        composable(Route.UserHome.path) {
            // Thay bằng UserHomeScreen của bạn sau này
            androidx.compose.material3.Text("Chào mừng User! Đây là màn hình trang chủ.")
        }

        // CÁC MÀN HÌNH PHỤ CHO ADMIN
        composable(Route.AddUser.path) {
            AddEditUserScreen(isEdit = false, onDone = { navController.popBackStack() },
                vm = userViewModel) // ✅ THÊM DÒNG NÀY
        }

        composable(Route.EditUser.path) {
            AddEditUserScreen(isEdit = true, onDone = { navController.popBackStack() },
                vm = userViewModel) // ✅ THÊM DÒNG NÀY
        }
    }
}