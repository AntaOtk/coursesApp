package com.example.home.ui

import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.core.view.isVisible
import androidx.fragment.app.Fragment
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import com.example.common.model.Course
import com.example.common.ui.UiState
import com.example.home.databinding.FragmentHomeBinding
import com.example.home.ui.adapter.CourseAdapter
import com.google.android.material.dialog.MaterialAlertDialogBuilder
import kotlinx.coroutines.launch
import org.koin.androidx.viewmodel.ext.android.viewModel

class HomeFragment : Fragment() {
    private var _binding: FragmentHomeBinding? = null
    private val binding get() = _binding!!
    private val viewModel: HomeViewModel by viewModel()
    var coursesList = mutableListOf<Course>()
    val courseAdapter = CourseAdapter(
        onLikeClick = { course ->
            viewModel.setFavorite(course)
        },
        onDetailsClick = { course ->
            viewModel.navigateToDetails()
        }
    )

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentHomeBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        setupSearch()
        setupRecyclerView()
        observeViewModel()
    }

    private fun setupSearch() {
        binding.etSearch.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}

            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {
                val query = s.toString().trim()
                viewModel.searchCourses(query)
            }

            override fun afterTextChanged(s: Editable?) {}
        })
        binding.tvSort.setOnClickListener {
            viewModel.sortCoursesByDate()
        }
    }

    private fun setupRecyclerView() {
        courseAdapter.submitList(coursesList)
        binding.rvCourses.adapter = courseAdapter
    }

    private fun observeViewModel() {
        viewLifecycleOwner.lifecycleScope.launch {
            repeatOnLifecycle(Lifecycle.State.STARTED) {
                viewModel.state.collect { state ->
                    binding.progressBar.isVisible = state is UiState.Loading

                    when (state) {
                        is UiState.Success -> courseAdapter.submitList(state.data)
                        is UiState.Error -> showErrorDialog(state.message)
                        else -> Unit
                    }
                }
            }
        }
    }

    fun Fragment.showErrorDialog(message: String) {
        MaterialAlertDialogBuilder(requireContext())
            .setTitle("Ошибка")
            .setMessage(message)
            .setPositiveButton("OK") { dialog, _ -> dialog.dismiss() }
            .show()
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
