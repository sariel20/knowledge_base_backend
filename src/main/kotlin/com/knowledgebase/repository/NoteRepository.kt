package com.knowledgebase.repository

import com.knowledgebase.model.Note
import org.springframework.data.domain.Page
import org.springframework.data.domain.Pageable
import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.data.jpa.repository.Query
import org.springframework.data.repository.query.Param

interface NoteRepository : JpaRepository<Note, Int> {
    
    @Query("SELECT n FROM Note n WHERE " +
           "(:category IS NULL OR n.category = :category) AND " +
           "(:keyword IS NULL OR n.title LIKE %:keyword% OR n.content LIKE %:keyword%)")
    fun findByConditions(
        @Param("category") category: String?,
        @Param("keyword") keyword: String?,
        pageable: Pageable
    ): Page<Note>
    
    @Query("SELECT DISTINCT n.category FROM Note n WHERE n.category IS NOT NULL")
    fun findAllCategories(): List<String>
}