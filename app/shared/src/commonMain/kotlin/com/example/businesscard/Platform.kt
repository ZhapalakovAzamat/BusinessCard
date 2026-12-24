package com.example.businesscard

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform
