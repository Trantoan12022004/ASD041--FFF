package com.example.asd041getfffdailydiamondsguide2.presentation.guide.Calculator

import android.os.Bundle
import android.view.View
import androidx.fragment.app.viewModels
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import androidx.navigation.fragment.findNavController
import com.example.asd041getfffdailydiamondsguide2.R
import com.example.asd041getfffdailydiamondsguide2.databinding.FragmentCalculatorBinding
import com.example.asd041getfffdailydiamondsguide2.presentation.cammon.BaseFragment
import kotlinx.coroutines.launch

class CalculatorFragment : BaseFragment<FragmentCalculatorBinding>(FragmentCalculatorBinding::inflate) {

    private val viewModel: CalculatorViewModel by viewModels()

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        setupToolbar()
        setupListeners()
        observeViewModel()
    }

    private fun setupToolbar() {
        binding.toolbar.tvTitle.text = getString(R.string.cat_calculator)
        binding.toolbar.ivBack.setOnClickListener {
            findNavController().popBackStack()
        }
    }

    private fun setupListeners() {
        binding.btnExchange.setOnClickListener {
            val input = binding.etDiamondAmount.text.toString()
            if (input.isNotEmpty()) {
                viewModel.calculate(input)
            }
        }
    }

    private fun observeViewModel() {
        viewLifecycleOwner.lifecycleScope.launch {
            viewLifecycleOwner.repeatOnLifecycle(Lifecycle.State.STARTED) {
                viewModel.result.collect { cost ->
                    binding.tvResult.text = cost
                }
            }
        }
    }
}