package com.example.demo.auth

import com.example.demo.user.User
import com.example.demo.user.UserService
import com.example.demo.utils.JwtUtils
import org.springframework.http.ResponseEntity
import org.springframework.security.authentication.AuthenticationManager
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.RequestBody
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RestController

@RestController
@RequestMapping("/api/auth")
class AuthController(
    private val userService: UserService,
    private val  authenticationManager: AuthenticationManager,
    private val jwtUtils: JwtUtils
) {

    @PostMapping("/signin")
    fun register(
        @RequestBody user: User
    ): ResponseEntity<User> {
        return ResponseEntity.ok(userService.saveUser(user))
    }

    @PostMapping("/login")
    fun login(
        @RequestBody user: AuthDto
    ): ResponseEntity<String> {
        try {
            val result = authenticationManager.authenticate(
                UsernamePasswordAuthenticationToken(
                    user.username,
                    user.password
                )
            )
            return ResponseEntity.ok(jwtUtils.generateToken(result.name))
        } catch ( e: Exception) {
            return ResponseEntity.badRequest().body("Login failed: ${e.message}")
        }
    }

}