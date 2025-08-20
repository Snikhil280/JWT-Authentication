package com.example.demo.auth

import com.example.demo.user.UserRepository
import org.springframework.security.core.userdetails.User
import org.springframework.security.core.userdetails.UserDetails
import org.springframework.security.core.userdetails.UserDetailsService
import org.springframework.stereotype.Service

@Service
class UserDetailsServiceImpl (
    private val userRepository: UserRepository
) : UserDetailsService {

    override fun loadUserByUsername(username: String?): UserDetails? {
        if (username == null) {
            return null
        }
        return userRepository.findByUsername(username)?.let {
            return User.withUsername(it.username)
                .password(it.password)
                .username(it.username)
                .build()
        }
    }
}