package com.knowledgebase.service

import com.knowledgebase.model.*
import com.knowledgebase.repository.NoteRepository
import com.knowledgebase.repository.CategoryRepository
import org.springframework.data.domain.Page
import org.springframework.data.domain.PageRequest
import org.springframework.stereotype.Service
import java.time.format.DateTimeFormatter

@Service
class NoteService(
    private val noteRepository: NoteRepository,
    private val categoryRepository: CategoryRepository
) {
    private val dateFormatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss")
    
    fun getNotes(request: NotesRequest): PageResult<NoteDTO> {
        val pageRequest = PageRequest.of(request.page, request.size)
        val page: Page<Note> = noteRepository.findByConditions(
            request.category,
            request.keyword,
            pageRequest
        )
        
        val content = page.content.map { it.toDTO() }
        
        return PageResult(
            content = content,
            total = page.totalElements,
            page = page.number,
            size = page.size,
            totalPages = page.totalPages
        )
    }
    
    fun getCategories(): List<CategoryDTO> {
        return categoryRepository.findAll().map { it.toDTO() }
    }
    
    fun getNoteById(id: Int): NoteDTO? {
        return noteRepository.findById(id).orElse(null)?.toDTO()
    }
    
    private fun Note.toDTO(): NoteDTO {
        return NoteDTO(
            id = this.id,
            category = this.category,
            title = this.title,
            content = this.content,
            tags = this.tags,
            source = this.source,
            createdAt = this.createdAt?.format(dateFormatter),
            updatedAt = this.updatedAt?.format(dateFormatter)
        )
    }
    
    private fun Category.toDTO(): CategoryDTO {
        return CategoryDTO(
            id = this.id,
            name = this.name,
            description = this.description
        )
    }
}