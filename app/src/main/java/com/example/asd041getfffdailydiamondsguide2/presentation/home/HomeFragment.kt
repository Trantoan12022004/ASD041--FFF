package com.example.asd041getfffdailydiamondsguide2.presentation.home

import android.os.Bundle
import android.view.View
import androidx.fragment.app.viewModels
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import androidx.navigation.fragment.findNavController
import com.example.asd041getfffdailydiamondsguide2.R
import com.example.asd041getfffdailydiamondsguide2.databinding.FragmentHomeBinding
import com.example.asd041getfffdailydiamondsguide2.domain.model.GuideCategory
import com.example.asd041getfffdailydiamondsguide2.presentation.cammon.BaseFragment
import kotlinx.coroutines.launch

class HomeFragment : BaseFragment<FragmentHomeBinding>(FragmentHomeBinding::inflate) {

    private val viewModel: HomeViewModel by viewModels()
    private lateinit var adapter: CategoryAdapter

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        setupRecyclerView()
        observeViewModel()
    }

    private fun setupRecyclerView() {
        adapter = CategoryAdapter { category ->
            handleCategoryClick(category)
        }
        binding.rvCategories.adapter = adapter
    }

    private fun observeViewModel() {
        viewLifecycleOwner.lifecycleScope.launch {
            viewLifecycleOwner.repeatOnLifecycle(Lifecycle.State.STARTED) {
                viewModel.categories.collect { categories ->
                    adapter.submitList(categories)
                }
            }
        }
    }

    private fun handleCategoryClick(category: GuideCategory) {
        if (category.id == "emotes") {
            findNavController().navigate(R.id.action_home_to_emotes)
        }

        if (category.id == "tips") {
            findNavController().navigate(R.id.action_home_to_tips)
        }
        if (category.id == "calculator") {
            findNavController().navigate(R.id.action_home_to_calculator)
        }

    }
}