package com.example.quotesmotivation.ui.viewmodel

import androidx.lifecycle.*
import com.example.quotesmotivation.data.Quote
import com.example.quotesmotivation.data.QuoteDao
import kotlinx.coroutines.launch

class QuoteViewModel(private val quoteDao: QuoteDao) : ViewModel() {

    val allQuotes: LiveData<List<Quote>> = quoteDao.getAllQuotes()
    val favoriteQuotes: LiveData<List<Quote>> = quoteDao.getFavoriteQuotes()
    
    private val _searchResults = MutableLiveData<List<Quote>>()
    val searchResults: LiveData<List<Quote>> = _searchResults
    
    private val _categoryQuotes = MutableLiveData<List<Quote>>()
    val categoryQuotes: LiveData<List<Quote>> = _categoryQuotes
    
    fun toggleFavorite(quote: Quote) {
        viewModelScope.launch {
            quote.isFavorite = !quote.isFavorite
            quoteDao.updateQuote(quote)
        }
    }
    
    fun searchQuotes(query: String) {
        viewModelScope.launch {
            _searchResults.value = quoteDao.searchQuotes(query).value
        }
    }
    
    fun getQuotesByCategory(category: String) {
        viewModelScope.launch {
            _categoryQuotes.value = quoteDao.getQuotesByCategory(category).value
        }
    }
    
    fun getAllQuotes() {
        // Reset to show all quotes
        _searchResults.value = allQuotes.value
    }
    
    suspend fun getRandomQuote(): Quote {
        return quoteDao.getRandomQuote()
    }
}

class QuoteViewModelFactory(private val quoteDao: QuoteDao) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(QuoteViewModel::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return QuoteViewModel(quoteDao) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}