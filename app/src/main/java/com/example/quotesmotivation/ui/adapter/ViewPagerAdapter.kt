package com.example.quotesmotivation.ui.adapter

import androidx.fragment.app.Fragment
import androidx.fragment.app.FragmentActivity
import androidx.viewpager2.adapter.FragmentStateAdapter
import com.example.quotesmotivation.ui.fragments.AllQuotesFragment
import com.example.quotesmotivation.ui.fragments.CategoriesFragment
import com.example.quotesmotivation.ui.fragments.FavoritesFragment

class ViewPagerAdapter(fragmentActivity: FragmentActivity) : FragmentStateAdapter(fragmentActivity) {
    
    override fun getItemCount(): Int = 3
    
    override fun createFragment(position: Int): Fragment {
        return when (position) {
            0 -> AllQuotesFragment()
            1 -> FavoritesFragment()
            2 -> CategoriesFragment()
            else -> throw IllegalArgumentException("Invalid position: $position")
        }
    }
}