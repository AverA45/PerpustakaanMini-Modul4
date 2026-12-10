package com.halu.tugas_a_jetpack_compose.data

import com.halu.tugas_a_jetpack_compose.model.Book

/** Repository sementara: data masih berasal dari memori, belum menggunakan DB Room maupun API. */
class BookRepository {
    fun getAllBooks(): List<Book> = sampleBooks
}