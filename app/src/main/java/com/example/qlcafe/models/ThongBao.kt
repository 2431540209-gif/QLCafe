package com.example.qlcafe.models
data class ThongBao(
    val id: Int = 0,
    val type: String,          // "INVENTORY", "EVENT"
    val title: String,         // Tiêu đề
    val short_content: String, // Nội dung tóm tắt
    val details: String?,      // Chi tiết
    val created_at: String? = null
)