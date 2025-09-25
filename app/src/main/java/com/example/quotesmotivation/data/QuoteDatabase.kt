package com.example.quotesmotivation.data

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.sqlite.db.SupportSQLiteDatabase
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

@Database(entities = [Quote::class], version = 1, exportSchema = false)
abstract class QuoteDatabase : RoomDatabase() {

    abstract fun quoteDao(): QuoteDao

    companion object {
        @Volatile
        private var INSTANCE: QuoteDatabase? = null

        fun getDatabase(context: Context): QuoteDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    QuoteDatabase::class.java,
                    "quotes_database"
                )
                .addCallback(QuoteDatabaseCallback())
                .build()
                INSTANCE = instance
                instance
            }
        }
    }

    private class QuoteDatabaseCallback : RoomDatabase.Callback() {
        override fun onCreate(db: SupportSQLiteDatabase) {
            super.onCreate(db)
            INSTANCE?.let { database ->
                CoroutineScope(Dispatchers.IO).launch {
                    populateDatabase(database.quoteDao())
                }
            }
        }

        suspend fun populateDatabase(quoteDao: QuoteDao) {
            // Preload quotes
            val quotes = listOf(
                // Inspirational Quotes
                Quote(1, "The only way to do great work is to love what you do.", "Inspirational"),
                Quote(2, "Don't watch the clock; do what it does. Keep going.", "Inspirational"),
                Quote(3, "Believe you can and you're halfway there.", "Inspirational"),
                Quote(4, "It does not matter how slowly you go as long as you do not stop.", "Inspirational"),
                Quote(5, "Everything you've ever wanted is on the other side of fear.", "Inspirational"),
                
                // Love Quotes
                Quote(6, "The best thing to hold onto in life is each other.", "Love"),
                Quote(7, "Love is composed of a single soul inhabiting two bodies.", "Love"),
                Quote(8, "Where there is love there is life.", "Love"),
                Quote(9, "The giving of love is an education in itself.", "Love"),
                Quote(10, "Love is when the other person's happiness is more important than your own.", "Love"),
                
                // Life Quotes
                Quote(11, "Life is what happens when you're busy making other plans.", "Life"),
                Quote(12, "The purpose of our lives is to be happy.", "Life"),
                Quote(13, "Life is really simple, but we insist on making it complicated.", "Life"),
                Quote(14, "Life is 10% what happens to us and 90% how we react to it.", "Life"),
                Quote(15, "In the end, it's not the years in your life that count. It's the life in your years.", "Life"),
                
                // Funny Quotes
                Quote(16, "I'm on a seafood diet. I see food and I eat it.", "Funny"),
                Quote(17, "I used to be indecisive. Now I'm not sure.", "Funny"),
                Quote(18, "I'm not lazy, I'm on energy-saving mode.", "Funny"),
                Quote(19, "I don't need a hairstylist, my pillow gives me a new hairstyle every morning.", "Funny"),
                Quote(20, "I'm not arguing, I'm just explaining why I'm right.", "Funny")
            )
            quoteDao.insertAll(quotes)
        }
    }
}