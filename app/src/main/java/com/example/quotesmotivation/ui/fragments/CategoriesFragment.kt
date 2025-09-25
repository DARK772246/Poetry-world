package com.example.quotesmotivation.ui.fragments

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import com.example.quotesmotivation.R
import com.example.quotesmotivation.databinding.FragmentCategoriesBinding
import com.example.quotesmotivation.ui.adapter.CategoryAdapter

class CategoriesFragment : Fragment() {

    private var _binding: FragmentCategoriesBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentCategoriesBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        
        val categories = listOf(
            Pair(getString(R.string.inspirational), R.drawable.ic_inspirational),
            Pair(getString(R.string.love), R.drawable.ic_love),
            Pair(getString(R.string.life), R.drawable.ic_life),
            Pair(getString(R.string.funny), R.drawable.ic_funny)
        )
        
        val adapter = CategoryAdapter(categories) { category ->
            // Navigate to category quotes
            parentFragmentManager.beginTransaction()
                .replace(R.id.fragmentContainer, CategoryQuotesFragment.newInstance(category))
                .addToBackStack(null)
                .commit()
        }
        
        binding.categoriesRecyclerView.adapter = adapter
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}