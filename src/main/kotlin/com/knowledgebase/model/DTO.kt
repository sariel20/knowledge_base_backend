package com.knowledgebase.model

data class NoteDTO(
    val id: Int,
    val category: String?,
    val title: String?,
    val content: String?,
    val tags: String?,
    val source: String?,
    val createdAt: String?,
    val updatedAt: String?
)

data class CategoryDTO(
    val id: Int,
    val name: String?,
    val description: String?
)

data class PageResult<T>(
    val content: List<T>,
    val total: Long,
    val page: Int,
    val size: Int,
    val totalPages: Int
)

data class NotesRequest(
    val category: String? = null,
    val keyword: String? = null,
    val page: Int = 0,
    val size: Int = 10
)