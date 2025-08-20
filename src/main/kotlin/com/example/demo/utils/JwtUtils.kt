package com.example.demo.utils

import io.jsonwebtoken.Claims
import io.jsonwebtoken.Jwts
import io.jsonwebtoken.security.Keys
import org.springframework.stereotype.Component
import java.util.*
import javax.crypto.SecretKey

@Component
class JwtUtils {

    private val SECRET_KEY = "TaK+HaV^uvCHEFsEVfypW#7g9^k*Z8qwe"

    private fun getSigningKey(): SecretKey =
        Keys.hmacShaKeyFor(SECRET_KEY.toByteArray())

    private fun extractClaims(token: String): Claims {
        return Jwts.parser()
            .verifyWith(getSigningKey())
            .build()
            .parseSignedClaims(token)
            .payload
    }

    fun extractUsername(token: String): String = extractClaims(token).subject

    fun extractExpiration(token: String): Long? = extractClaims(token).expiration.time


    fun isTokenExpired(token: String): Boolean = extractExpiration(token)?.let {
        it < System.currentTimeMillis()
    } ?: true

    fun validateToken(token: String, username: String): Boolean {
        val extractedUsername = extractUsername(token)
        return (extractedUsername == username && !isTokenExpired(token))
    }

    fun generateToken(
        username: String,
        claims: Map<String, Any> = emptyMap(),
    ): String {
        return Jwts.builder()
            .claims(claims)
            .subject(username)
            .header().empty().add("typ", "JWT")
            .and()
            .issuedAt(Date())
            .expiration(Date(System.currentTimeMillis() + 1000 * 60 * 60)) // 24 hours
            .signWith(getSigningKey())
            .compact()
    }




}