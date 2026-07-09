package com.example.asd041getfffdailydiamondsguide2.presentation.guide.Tips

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
import com.example.asd041getfffdailydiamondsguide2.databinding.FragmentTipsDetailBinding
import com.example.asd041getfffdailydiamondsguide2.presentation.cammon.BaseFragment
import com.example.asd041getfffdailydiamondsguide2.presentation.cammon.Helper.showCongratulationToast
import com.example.asd041getfffdailydiamondsguide2.presentation.guide.Tips.TipsViewModel
import kotlinx.coroutines.launch

// 1. Thêm FragmentTipsDetailBinding::inflate vào constructor
class TipsDetailFragment : BaseFragment<FragmentTipsDetailBinding>(FragmentTipsDetailBinding::inflate) {

    private val viewModel: TipsViewModel by activityViewModels()

    private val args: TipsDetailFragmentArgs by navArgs()

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        setupToolbar()
        displayTipDetails()
//        observeViewModel()
    }


    private fun setupToolbar() {
        binding.toolbar.tvTitle.text = getString(R.string.cat_tips)
        binding.toolbar.ivBack.setOnClickListener {
            findNavController().popBackStack()
        }
    }

    private fun displayTipDetails() {
        val tipId = args.tipId
        val tip = viewModel.getTipById(tipId)

        tip?.let {
            // Hiển thị mô tả
            binding.tvDescription.text = it.description
        }
    }


}