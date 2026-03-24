package com.knowledgebase.model

import jakarta.persistence.*
import java.time.LocalDateTime

@Entity
@Table(name = "notes")
data class Note(
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    val id: Int = 0,
    
    @Column(name = "category", length = 50)
    val category: String? = null,
    
    @Column(name = "title", length = 255)
    val title: String? = null,
    
    @Column(name = "content", columnDefinition = "TEXT")
    val content: String? = null,
    
    @Column(name = "tags", length = 255)
    val tags: String? = null,
    
    @Column(name = "source", length = 50)
    val source: String? = null,
    
    @Column(name = "created_at")
    val createdAt: LocalDateTime? = null,
    
    @Column(name = "updated_at")
    val updatedAt: LocalDateTime? = null
)