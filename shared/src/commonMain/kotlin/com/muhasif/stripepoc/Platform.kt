package com.muhasif.stripepoc

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform
