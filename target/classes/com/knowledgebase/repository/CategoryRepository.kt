package com.knowledgebase.repository

import com.knowledgebase.model.Category
import org.springframework.data.jpa.repository.JpaRepository

interface CategoryRepository : JpaRepository<Category, Int> {
    fun findByName(name: String): Category?
}