//package com.example.ltddgiuaki.ui.screen
//
//import android.net.Uri
//import androidx.activity.compose.rememberLauncherForActivityResult
//import androidx.activity.result.contract.ActivityResultContracts
//import androidx.compose.foundation.clickable
//import androidx.compose.foundation.layout.*
//import androidx.compose.foundation.rememberScrollState
//import androidx.compose.foundation.shape.CircleShape
//import androidx.compose.foundation.verticalScroll
//import androidx.compose.material.icons.Icons
//import androidx.compose.material.icons.filled.ArrowBack
//import androidx.compose.material.icons.filled.Person
//import androidx.compose.material3.*
//import androidx.compose.runtime.*
//import androidx.compose.ui.Alignment
//import androidx.compose.ui.Modifier
//import androidx.compose.ui.draw.clip
//import androidx.compose.ui.graphics.Color
//import androidx.compose.ui.layout.ContentScale
//import androidx.compose.ui.unit.dp
//import androidx.lifecycle.viewmodel.compose.viewModel
//import coil.compose.AsyncImage
//import com.example.ltddgiuaki.ui.viewmodel.UserState
//import com.example.ltddgiuaki.ui.viewmodel.UserViewModel
//
//@OptIn(ExperimentalMaterial3Api::class)
//@Composable
//fun AddEditUserScreen(
//    isEdit: Boolean,
//    onDone: () -> Unit,
//    vm: UserViewModel = viewModel()
//) {
//    val selectedUser by vm.selectedUser.collectAsState()
//    val state by vm.state.collectAsState()
//
//    var email by remember { mutableStateOf("") }
//    var password by remember { mutableStateOf("") }
//    var username by remember { mutableStateOf("") }
//    var role by remember { mutableStateOf("admin") }
//    var imageUri by remember { mutableStateOf<Uri?>(null) }
//
//    // Cập nhật dữ liệu nếu là chế độ Sửa
//    LaunchedEffect(isEdit, selectedUser) {
//        if (isEdit && selectedUser != null) {
//            username = selectedUser!!.username
//            role = selectedUser!!.role
//            email = selectedUser!!.email
//            // password thường không sửa trực tiếp ở đây vì lý do bảo mật Firebase
//        }
//    }
//
//    // Xử lý sau khi thêm/sửa thành công
//    LaunchedEffect(state) {
//        if (state is UserState.Success) {
//            onDone()
//            vm.resetState()
//        }
//    }
//
//    val launcher = rememberLauncherForActivityResult(ActivityResultContracts.GetContent()) {
//        imageUri = it
//    }
//
//    Scaffold(
//        topBar = {
//            TopAppBar(
//                title = { Text(if (isEdit) "Sửa Người Dùng" else "Thêm Người Dùng") },
//                navigationIcon = {
//                    IconButton(onClick = onDone) {
//                        Icon(Icons.Default.ArrowBack, contentDescription = null)
//                    }
//                }
//            )
//        }
//    ) { padding ->
//        Column(
//            modifier = Modifier
//                .padding(padding)
//                .fillMaxSize()
//                .verticalScroll(rememberScrollState())
//                .padding(16.dp),
//            horizontalAlignment = Alignment.CenterHorizontally
//        ) {
//            // Phần chọn ảnh đại diện
//            Box(
//                modifier = Modifier
//                    .size(100.dp)
//                    .clip(CircleShape)
//                    .clickable { launcher.launch("image/*") },
//                contentAlignment = Alignment.Center
//            ) {
//                if (imageUri != null) {
//                    AsyncImage(
//                        model = imageUri,
//                        contentDescription = null,
//                        modifier = Modifier.fillMaxSize(),
//                        contentScale = ContentScale.Crop
//                    )
//                } else {
//                    Icon(Icons.Default.Person, null, modifier = Modifier.size(60.dp))
//                }
//            }
//            Text("Chọn ảnh", style = MaterialTheme.typography.bodySmall)
//
//            Spacer(Modifier.height(16.dp))
//
//            OutlinedTextField(value = username, onValueChange = { username = it }, label = { Text("Tên người dùng") }, modifier = Modifier.fillMaxWidth())
//
//            if (!isEdit) {
//                Spacer(Modifier.height(8.dp))
//                OutlinedTextField(value = email, onValueChange = { email = it }, label = { Text("Email") }, modifier = Modifier.fillMaxWidth())
//                Spacer(Modifier.height(8.dp))
//                OutlinedTextField(value = password, onValueChange = { password = it }, label = { Text("Mật khẩu") }, modifier = Modifier.fillMaxWidth())
//            }
//
//            Spacer(Modifier.height(16.dp))
//            Text("Vai trò:", modifier = Modifier.align(Alignment.Start))
//            Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.fillMaxWidth()) {
//                RadioButton(selected = role == "admin", onClick = { role = "admin" })
//                Text("Admin")
//                Spacer(Modifier.width(16.dp))
//                RadioButton(selected = role == "user", onClick = { role = "user" })
//                Text("User")
//            }
//
//            if (state is UserState.Error) {
//                Text(text = (state as UserState.Error).message, color = Color.Red)
//            }
//
//            Spacer(Modifier.height(24.dp))
//            Button(
//                onClick = {
//                    if (isEdit) {
//                        vm.updateUser(selectedUser!!.uid, username, role, imageUri)
//                    } else {
//                        vm.addUser(email, password, username, role, imageUri)
//                    }
//                },
//                modifier = Modifier.fillMaxWidth(),
//                enabled = state !is UserState.Loading
//            ) {
//                if (state is UserState.Loading) CircularProgressIndicator(modifier = Modifier.size(20.dp))
//                else Text(if (isEdit) "Cập Nhật" else "Thêm Mới")
//            }
//        }
//    }
//}

package com.example.ltddgiuaki.ui.screen

import android.net.Uri
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import coil.compose.AsyncImage
import com.example.ltddgiuaki.ui.viewmodel.UserState
import com.example.ltddgiuaki.ui.viewmodel.UserViewModel

/**
 * Màn hình Thêm hoặc Chỉnh sửa thông tin Người dùng.
 * Hỗ trợ cập nhật Username, Role và Avatar thông qua Cloudinary.
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AddEditUserScreen(
    isEdit: Boolean,
    onDone: () -> Unit,
    vm: UserViewModel = viewModel()
) {
    // 1. Thu thập trạng thái từ ViewModel
    val selectedUser by vm.selectedUser.collectAsState()
    val state by vm.state.collectAsState()

    // 2. Khai báo các biến trạng thái giao diện
    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var username by remember { mutableStateOf("") }
    var role by remember { mutableStateOf("user") }
    var imageUri by remember { mutableStateOf<Uri?>(null) }

    // 3. Đồng bộ dữ liệu: Khi mở màn hình Sửa, phải gán dữ liệu cũ vào TextField
    // Sử dụng LaunchedEffect để theo dõi sự thay đổi của selectedUser
    LaunchedEffect(selectedUser) {
        if (isEdit && selectedUser != null) {
            // Chỉ gán khi giá trị thực sự tồn tại trong Firestore
            username = selectedUser?.username ?: ""
            role = selectedUser?.role ?: "user"
            email = selectedUser?.email ?: ""
        }
    }

    // 4. Theo dõi trạng thái thực thi (Thành công/Lỗi)
    LaunchedEffect(state) {
        if (state is UserState.Success) {
            // Nếu thành công thì quay về màn hình trước và làm sạch state
            onDone()
            vm.resetState()
        }
    }

    // Bộ chọn ảnh từ thư viện thiết bị
    val launcher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.GetContent()
    ) { uri: Uri? ->
        imageUri = uri
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(if (isEdit) "Sửa Người Dùng" else "Thêm Người Dùng") },
                navigationIcon = {
                    IconButton(onClick = onDone) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "Quay lại")
                    }
                }
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .padding(padding)
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            // Khu vực hiển thị và chọn ảnh đại diện
            Box(
                modifier = Modifier
                    .size(110.dp)
                    .clip(CircleShape)
                    .clickable { launcher.launch("image/*") },
                contentAlignment = Alignment.Center
            ) {
                // Ưu tiên hiển thị: Ảnh mới chọn -> Ảnh cũ trên mây -> Icon mặc định
                val imageSource = when {
                    imageUri != null -> imageUri
                    selectedUser?.imageUrl?.isNotEmpty() == true -> selectedUser?.imageUrl
                    else -> "https://cdn-icons-png.flaticon.com/512/149/149071.png"
                }

                AsyncImage(
                    model = imageSource,
                    contentDescription = "Avatar",
                    modifier = Modifier.fillMaxSize(),
                    contentScale = ContentScale.Crop
                )
            }
            Text(
                text = "Chạm để đổi ảnh",
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.primary,
                modifier = Modifier.padding(top = 8.dp)
            )

            Spacer(Modifier.height(24.dp))

            // Nhập Tên người dùng
            OutlinedTextField(
                value = username,
                onValueChange = { username = it },
                label = { Text("Tên người dùng") },
                modifier = Modifier.fillMaxWidth(),
                singleLine = true
            )

            // Nếu đang sửa thì không cho đổi Email và Pass (để bảo mật Firebase Auth)
            if (!isEdit) {
                Spacer(Modifier.height(12.dp))
                OutlinedTextField(
                    value = email,
                    onValueChange = { email = it },
                    label = { Text("Địa chỉ Email") },
                    modifier = Modifier.fillMaxWidth()
                )
                Spacer(Modifier.height(12.dp))
                OutlinedTextField(
                    value = password,
                    onValueChange = { password = it },
                    label = { Text("Mật khẩu truy cập") },
                    modifier = Modifier.fillMaxWidth()
                )
            }

            Spacer(Modifier.height(20.dp))

            // Lựa chọn vai trò (Role)
            Text(
                text = "Phân quyền hệ thống:",
                modifier = Modifier.align(Alignment.Start),
                style = MaterialTheme.typography.labelLarge
            )
            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.fillMaxWidth()
            ) {
                RadioButton(selected = role == "admin", onClick = { role = "admin" })
                Text("Quản trị viên (Admin)")
                Spacer(Modifier.width(16.dp))
                RadioButton(selected = role == "user", onClick = { role = "user" })
                Text("Người dùng (User)")
            }

            // Hiển thị thông báo lỗi nếu có (Ví dụ: Trùng email)
            if (state is UserState.Error) {
                Spacer(Modifier.height(8.dp))
                Text(
                    text = (state as UserState.Error).message,
                    color = MaterialTheme.colorScheme.error,
                    style = MaterialTheme.typography.bodyMedium
                )
            }

            Spacer(Modifier.height(32.dp))

            // Nút bấm thực hiện lệnh
            Button(
                onClick = {
                    if (isEdit) {
                        // FIX CRASH: Chỉ cập nhật khi selectedUser hợp lệ và UID không null
                        val currentUid = selectedUser?.uid
                        if (currentUid != null) {
                            vm.updateUser(
                                uid = currentUid,
                                username = username,
                                role = role,
                                uri = imageUri
                            )
                        }
                    } else {
                        // Thêm người dùng mới
                        vm.addUser(email, password, username, role, imageUri)
                    }
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(50.dp),
                enabled = state !is UserState.Loading // Khóa nút khi đang xử lý
            ) {
                if (state is UserState.Loading) {
                    CircularProgressIndicator(
                        modifier = Modifier.size(24.dp),
                        color = Color.White,
                        strokeWidth = 2.dp
                    )
                } else {
                    Text(if (isEdit) "XÁC NHẬN CẬP NHẬT" else "TẠO NGƯỜI DÙNG MỚI")
                }
            }

            // Padding bổ sung để tránh bị che bởi bàn phím ảo
            Spacer(Modifier.height(50.dp))
        }
    }
}