package com.example.quotesmotivation.data

import androidx.lifecycle.LiveData
import androidx.room.*

@Dao
interface QuoteDao {
    @Query("SELECT * FROM quotes ORDER BY id ASC")
    fun getAllQuotes(): LiveData<List<Quote>>
    
    @Query("SELECT * FROM quotes WHERE category = :category")
    fun getQuotesByCategory(category: String): LiveData<List<Quote>>
    
    @Query("SELECT * FROM quotes WHERE isFavorite = 1")
    fun getFavoriteQuotes(): LiveData<List<Quote>>
    
    @Query("SELECT * FROM quotes WHERE text LIKE '%' || :searchQuery || '%'")
    fun searchQuotes(searchQuery: String): LiveData<List<Quote>>
    
    @Query("SELECT * FROM quotes ORDER BY RANDOM() LIMIT 1")
    suspend fun getRandomQuote(): Quote
    
    @Update
    suspend fun updateQuote(quote: Quote)
    
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAll(quotes: List<Quote>)
}