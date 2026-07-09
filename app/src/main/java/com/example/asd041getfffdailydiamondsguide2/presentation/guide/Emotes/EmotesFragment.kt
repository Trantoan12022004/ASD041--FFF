package com.example.asd041getfffdailydiamondsguide2.presentation.guide.Emotes

import android.os.Bundle
import android.view.View
import androidx.fragment.app.activityViewModels
import androidx.fragment.app.viewModels
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.GridLayoutManager
import com.example.asd041getfffdailydiamondsguide2.R
import com.example.asd041getfffdailydiamondsguide2.databinding.FragmentEmotesBinding
import com.example.asd041getfffdailydiamondsguide2.presentation.cammon.BaseFragment
import kotlinx.coroutines.launch

class EmotesFragment : BaseFragment<FragmentEmotesBinding>(FragmentEmotesBinding::inflate) {

    private val viewModel: EmotesViewModel by activityViewModels()
    private lateinit var adapter: EmoteAdapter

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        setupToolbar()
        setupRecyclerView()
        observeViewModel()
    }

    private fun setupToolbar() {
        // Gán tiêu đề và xử lý nút quay lại (back)
        binding.toolbar.tvTitle.text = getString(R.string.cat_emotes)
        binding.toolbar.ivBack.setOnClickListener {
            findNavController().popBackStack()
        }
    }

    private fun setupRecyclerView() {
        adapter = EmoteAdapter { emote ->
            // Đảm bảo tên action khớp với ID trong nav_graph (action_emotes_to_emotesDetail)
            val action = EmotesFragmentDirections.actionEmotesToEmotesDetail(emote.id)
            findNavController().navigate(action)
        }

        binding.rvEmotes.apply {
            // Thiết lập Grid 2 cột như thiết kế
            layoutManager = GridLayoutManager(requireContext(), 2)
            adapter = this@EmotesFragment.adapter
        }
    }

    private fun observeViewModel() {
        // Lắng nghe dữ liệu từ ViewModel
        viewLifecycleOwner.lifecycleScope.launch {
            viewLifecycleOwner.repeatOnLifecycle(Lifecycle.State.STARTED) {
                viewModel.emotes.collect { list ->
                    adapter.submitList(list)
                }
            }
        }
    }
}