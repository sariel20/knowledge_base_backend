package com.knowledgebase.controller

import com.knowledgebase.model.*
import com.knowledgebase.service.NoteService
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.*

@RestController
@RequestMapping("/api")
@CrossOrigin(origins = ["*"])
class NoteController(private val noteService: NoteService) {
    
    @GetMapping("/notes")
    fun getNotes(
        @RequestParam(required = false) category: String?,
        @RequestParam(required = false) keyword: String?,
        @RequestParam(defaultValue = "0") page: Int,
        @RequestParam(defaultValue = "10") size: Int
    ): ResponseEntity<PageResult<NoteDTO>> {
        val request = NotesRequest(category, keyword, page, size)
        val result = noteService.getNotes(request)
        return ResponseEntity.ok(result)
    }
    
    @GetMapping("/notes/{id}")
    fun getNoteById(@PathVariable id: Int): ResponseEntity<NoteDTO> {
        val note = noteService.getNoteById(id)
        return if (note != null) {
            ResponseEntity.ok(note)
        } else {
            ResponseEntity.notFound().build()
        }
    }
    
    @GetMapping("/categories")
    fun getCategories(): ResponseEntity<List<CategoryDTO>> {
        val categories = noteService.getCategories()
        return ResponseEntity.ok(categories)
    }
}