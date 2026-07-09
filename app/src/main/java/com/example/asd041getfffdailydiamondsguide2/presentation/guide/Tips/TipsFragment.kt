package com.example.asd041getfffdailydiamondsguide2.presentation.guide.Tips

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.activityViewModels
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import androidx.navigation.fragment.findNavController
import com.example.asd041getfffdailydiamondsguide2.R
import com.example.asd041getfffdailydiamondsguide2.databinding.FragmentTipsBinding
import com.example.asd041getfffdailydiamondsguide2.domain.model.GuideCategory
import com.example.asd041getfffdailydiamondsguide2.domain.model.Tips
import com.example.asd041getfffdailydiamondsguide2.presentation.cammon.BaseFragment
import com.example.asd041getfffdailydiamondsguide2.presentation.guide.Emotes.EmotesFragmentDirections
import com.example.asd041getfffdailydiamondsguide2.presentation.home.CategoryAdapter
import kotlinx.coroutines.launch


class TipsFragment : BaseFragment<FragmentTipsBinding>(FragmentTipsBinding::inflate) {

    private val viewModel: TipsViewModel by activityViewModels()

    private lateinit var adapter: TipsAdapter

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        setupRecyclerView()
        observeViewModel()
        setupToolbar()
    }
    private fun setupToolbar() {
        // Gán tiêu đề và xử lý nút quay lại (back)
        binding.toolbar.tvTitle.text = getString(R.string.cat_tips)
        binding.toolbar.ivBack.setOnClickListener {
            findNavController().popBackStack()
        }
    }
    private fun setupRecyclerView() {
        adapter = TipsAdapter { tip ->
            // SỬA TẠI ĐÂY: Thay EmotesFragmentDirections bằng TipsFragmentDirections
            // Và thay actionEmotesToEmotesDetail bằng actionTipsToTipsDetail
            val action = TipsFragmentDirections.actionTipsToTipsDetail(tip.id)
            findNavController().navigate(action)
        }
        binding.rvTips.adapter = adapter
    }

    private fun observeViewModel() {
        viewLifecycleOwner.lifecycleScope.launch {
            viewLifecycleOwner.repeatOnLifecycle(Lifecycle.State.STARTED) {
                viewModel.tips.collect { tips ->
                    adapter.submitList(tips)
                }
            }
        }
    }

//    private fun handleTipClick(tip: Tips) {
//        if (category.id == "emotes") {
//            findNavController().navigate(R.id.action_home_to_emotes)
//        }
//    }
}