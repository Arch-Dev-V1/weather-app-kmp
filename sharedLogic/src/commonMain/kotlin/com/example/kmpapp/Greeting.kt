package com.example.kmpapp

class Greeting {
    private var tapCount = 0

    fun getWelcomeMessage(): String {
        return "Hello from shared Kotlin logic!"
    }

    fun incrementAndGetStatus(): String {
        tapCount++
        return "Button tapped $tapCount times across shared state"
    }
}
