package com.joncasagrande.brincadeirasgostosas

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform