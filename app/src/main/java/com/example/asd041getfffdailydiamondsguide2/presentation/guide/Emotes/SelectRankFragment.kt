package com.example.asd041getfffdailydiamondsguide2.presentation.guide.Emotes

import android.os.Bundle
import android.view.View
import androidx.fragment.app.activityViewModels
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.GridLayoutManager
import com.example.asd041getfffdailydiamondsguide2.R
import com.example.asd041getfffdailydiamondsguide2.databinding.FragmentEmotes1Binding
import com.example.asd041getfffdailydiamondsguide2.presentation.cammon.BaseFragment
import com.example.asd041getfffdailydiamondsguide2.presentation.guide.Rank.RankAdapter
import kotlinx.coroutines.launch

class SelectRankFragment : BaseFragment<FragmentEmotes1Binding>(FragmentEmotes1Binding::inflate) {

    private val viewModel: EmotesViewModel by activityViewModels()
    private lateinit var adapter: RankAdapter

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        setupToolbar()
        setupRecyclerView()
        observeViewModel()
    }

    private fun setupToolbar() {
        // Gán tiêu đề và xử lý nút quay lại (back)
        binding.toolbar.tvTitle.text = "Select Rank"
        binding.toolbar.ivBack.setOnClickListener {
            findNavController().popBackStack()
        }
    }

    private fun setupRecyclerView() {
        adapter = RankAdapter { rank -> // Change EmoteAdapter to RankAdapter
            viewModel.setClaimed(true)
            findNavController().popBackStack()
        }

        binding.rvEmotes.apply {
            layoutManager = GridLayoutManager(requireContext(), 2)
            adapter = this@SelectRankFragment.adapter
        }
    }

    private fun observeViewModel() {
        viewLifecycleOwner.lifecycleScope.launch {
            viewLifecycleOwner.repeatOnLifecycle(Lifecycle.State.STARTED) {
                viewModel.rank.collect { list ->
                    adapter.submitList(list) // Now the types match: List<Rank>
                }
            }
        }
    }
}