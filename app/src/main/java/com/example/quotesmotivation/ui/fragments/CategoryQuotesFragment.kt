package com.example.quotesmotivation.ui.fragments

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.quotesmotivation.R
import com.example.quotesmotivation.ui.QuoteViewModel
import com.example.quotesmotivation.ui.adapter.QuoteAdapter

class CategoryQuotesFragment : Fragment() {

    private val viewModel: QuoteViewModel by viewModels()
    private lateinit var quoteAdapter: QuoteAdapter
    private lateinit var recyclerView: RecyclerView
    private var category: String? = null

    companion object {
        private const val ARG_CATEGORY = "category"

        fun newInstance(category: String): CategoryQuotesFragment {
            val fragment = CategoryQuotesFragment()
            val args = Bundle()
            args.putString(ARG_CATEGORY, category)
            fragment.arguments = args
            return fragment
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        arguments?.let {
            category = it.getString(ARG_CATEGORY)
        }
    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.fragment_category_quotes, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        
        recyclerView = view.findViewById(R.id.categoryQuotesRecyclerView)
        recyclerView.layoutManager = LinearLayoutManager(requireContext())
        
        quoteAdapter = QuoteAdapter(viewModel)
        recyclerView.adapter = quoteAdapter
        
        category?.let { categoryName ->
            viewModel.getQuotesByCategory(categoryName).observe(viewLifecycleOwner) { quotes ->
                quoteAdapter.submitList(quotes)
            }
        }
    }
}