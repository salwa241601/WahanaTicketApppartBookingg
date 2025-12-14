package com.example.wahanaticketapp.data.remote

import io.github.jan.supabase.createSupabaseClient
import io.github.jan.supabase.gotrue.Auth
import io.github.jan.supabase.gotrue.auth

object SupabaseClient {

    val client = createSupabaseClient(
        supabaseUrl = "https://sndvjzmbnyjqiqwmdusf.supabase.co",
        supabaseKey = "eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9.eyJpc3MiOiJzdXBhYmFzZSIsInJlZiI6InNuZHZqem1ibnlqcWlxd21kdXNmIiwicm9sZSI6ImFub24iLCJpYXQiOjE3NjU2OTQ1OTgsImV4cCI6MjA4MTI3MDU5OH0.bAQoBCo_xcUeFRpqtw0a_AJp-zO4a_a1t2Saqbaqg4A"
    ) {
        install(Auth)
    }

    fun isLoggedIn(): Boolean {
        return client.auth.currentSessionOrNull() != null
    }

}
