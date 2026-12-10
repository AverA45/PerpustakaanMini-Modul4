package com.halu.tugas_a_jetpack_compose.viewmodel

import com.halu.tugas_a_jetpack_compose.model.Book

/** Satu representasi state yang diperlukan antarmuka. */
data class LibraryUiState(
    val books: List<Book> = emptyList(),
    val searchQuery: String = "",
    val favoriteIds: Set<String> = emptySet()
) {
    val visibleBooks: List<Book>
        get() = books.filter { book ->
            book.title.contains(searchQuery, ignoreCase = true) ||
                    book.author.contains(searchQuery, ignoreCase = true)
        }
    val favoriteBooks: List<Book>
        get() = books.filter { it.id in favoriteIds }
}