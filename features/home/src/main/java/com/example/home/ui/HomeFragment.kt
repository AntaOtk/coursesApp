package com.example.home.ui

import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import com.example.home.databinding.FragmentHomeBinding
import org.koin.androidx.viewmodel.ext.android.viewModel

class HomeFragment : Fragment() {
    private var _binding: FragmentHomeBinding? = null
    private val binding get() = _binding!!
    private val viewModel: HomeViewModel by viewModel()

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
                // Передаем введенный текст в ViewModel для фильтрации списка
                val query = s.toString().trim()
                viewModel.searchCourses(query)
            }

            override fun afterTextChanged(s: Editable?) {}
        })
    }

    private fun setupRecyclerView() {
        // Здесь инициализируйте ваш CourseAdapter и привяжите к rvCourses
        // binding.rvCourses.adapter = courseAdapter
    }

    private fun observeViewModel() {
        viewModel.courses.observe(viewLifecycleOwner) { list ->
            // Обновление адаптера данными
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null // Очищаем binding для предотвращения утечек памяти
    }
}