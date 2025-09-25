package com.example.quotesmotivation.ui.fragments

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.lifecycle.ViewModelProvider
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.quotesmotivation.QuotesApp
import com.example.quotesmotivation.databinding.FragmentFavoritesBinding
import com.example.quotesmotivation.ui.adapter.QuoteAdapter
import com.example.quotesmotivation.ui.viewmodel.QuoteViewModel
import com.example.quotesmotivation.ui.viewmodel.QuoteViewModelFactory

class FavoritesFragment : Fragment() {

    private var _binding: FragmentFavoritesBinding? = null
    private val binding get() = _binding!!
    
    private lateinit var quoteViewModel: QuoteViewModel
    private lateinit var adapter: QuoteAdapter

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentFavoritesBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        
        val application = requireActivity().application as QuotesApp
        val quoteDao = application.database.quoteDao()
        val viewModelFactory = QuoteViewModelFactory(quoteDao)
        
        quoteViewModel = ViewModelProvider(this, viewModelFactory)[QuoteViewModel::class.java]
        
        setupRecyclerView()
        observeFavorites()
    }
    
    private fun setupRecyclerView() {
        adapter = QuoteAdapter(quoteViewModel)
        binding.recyclerView.adapter = adapter
        binding.recyclerView.layoutManager = LinearLayoutManager(requireContext())
    }
    
    private fun observeFavorites() {
        quoteViewModel.favoriteQuotes.observe(viewLifecycleOwner) { favorites ->
            adapter.submitList(favorites)
            if (favorites.isEmpty()) {
                binding.emptyView.visibility = View.VISIBLE
            } else {
                binding.emptyView.visibility = View.GONE
            }
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}