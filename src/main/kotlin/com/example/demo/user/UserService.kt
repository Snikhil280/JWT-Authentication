package com.example.demo.user

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder
import org.springframework.stereotype.Service

@Service
class UserService constructor(
    val userRepository: UserRepository
) {

    fun saveUser(user: User): User {
        if (userRepository.existsByUsername(user.username)) {
            throw IllegalArgumentException("Username already exists")
        }
        if (userRepository.existsByEmail(user.email)) {
            throw IllegalArgumentException("Email already exists")
        }
        // Encrypt the password before saving
        val passwordEncoder = BCryptPasswordEncoder(10)
        val encryptedPassword = passwordEncoder.encode(user.password)
        return userRepository.save(user.copy(password = encryptedPassword))
    }
}