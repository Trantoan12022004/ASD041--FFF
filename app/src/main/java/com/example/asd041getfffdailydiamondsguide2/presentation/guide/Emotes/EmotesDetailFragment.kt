package com.example.asd041getfffdailydiamondsguide2.presentation.guide.Emotes

import android.os.Bundle
import android.view.View
import androidx.fragment.app.activityViewModels
import androidx.fragment.app.viewModels
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import androidx.navigation.fragment.findNavController
import androidx.navigation.fragment.navArgs
import com.example.asd041getfffdailydiamondsguide2.R
import com.example.asd041getfffdailydiamondsguide2.databinding.FragmentEmotesDetailBinding
import com.example.asd041getfffdailydiamondsguide2.presentation.cammon.BaseFragment
import com.example.asd041getfffdailydiamondsguide2.presentation.cammon.Helper.showCongratulationToast
import kotlinx.coroutines.launch

// 1. Thêm FragmentEmotesDetailBinding::inflate vào constructor
class EmotesDetailFragment : BaseFragment<FragmentEmotesDetailBinding>(FragmentEmotesDetailBinding::inflate) {

    private val viewModel: EmotesViewModel by activityViewModels()

    // 2. Sửa lại tên class Args đúng với ID trong nav_graph
    private val args: EmotesDetailFragmentArgs by navArgs()
    private lateinit var emoteTitle: String
    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        displayEmoteDetails()
        setupToolbar()
        observeViewModel()
    }

    private fun setupToolbar() {
        binding.toolbar.tvTitle.text = emoteTitle
        binding.toolbar.ivBack.setOnClickListener {
            findNavController().popBackStack()
        }
    }

    private fun observeViewModel() {
        // Lắng nghe dữ liệu từ ViewModel
        viewLifecycleOwner.lifecycleScope.launch {
            viewLifecycleOwner.repeatOnLifecycle(Lifecycle.State.STARTED) {
                viewModel.isClaimed.collect { claimed ->
                    if (claimed) {
                        binding.btnClaim.text = "Apply Now"
                    } else {
                        binding.btnClaim.text = "Claim Now"
                    }
                }
            }
        }
    }

    private fun displayEmoteDetails() {
        val emoteId = args.emoteId
        val emote = viewModel.getEmoteById(emoteId)

        emoteTitle = emote?.title ?: ""

        emote?.let {
            // Hiển thị ảnh vào khung card (đã include item_emote)
            binding.layoutEmoteCard.ivIcon.setImageResource(it.iconRes)

            // Hiển thị mô tả
            binding.tvDescription.text = it.description

            // Xử lý nút Claim Now
            binding.btnClaim.setOnClickListener {
                if (binding.btnClaim.text == "Claim Now") {
                    findNavController().navigate(R.id.action_emotesDetail_to_emotes1)
                } else {
                    // Xử lý khi nhấn Apply Now
                    showCongratulationToast(requireContext())
                }
            }
        }
    }


}