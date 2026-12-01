package com.example.tugas5pam_124140073

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform