package com.knowledgebase.model

import jakarta.persistence.*
import java.time.LocalDateTime

@Entity
@Table(name = "categories")
data class Category(
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    val id: Int = 0,
    
    @Column(name = "name", length = 50, unique = true)
    val name: String? = null,
    
    @Column(name = "description", length = 255)
    val description: String? = null,
    
    @Column(name = "created_at")
    val createdAt: LocalDateTime? = null
)