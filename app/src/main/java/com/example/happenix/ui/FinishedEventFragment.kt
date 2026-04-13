package com.example.happenix.ui

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.lifecycle.ViewModelProvider
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.happenix.adapter.EventAdapter
import com.example.happenix.viewmodel.EventViewModel
import com.example.happenix.viewmodel.ViewModelFactory
import com.example.happenix.data.remote.repository.Result
import com.example.happenix.databinding.FragmentFinishedEventBinding
import com.example.happenix.di.EventInjection

class FinishedEventFragment : Fragment() {

    private var _binding: FragmentFinishedEventBinding? = null
    private val binding get() = _binding!!

    private lateinit var viewModel: EventViewModel
    private lateinit var adapter: EventAdapter

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentFinishedEventBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {

        val factory = ViewModelFactory.getInstance(requireContext())

        viewModel = ViewModelProvider(this, factory)[EventViewModel::class.java]

        adapter = EventAdapter {
            val action = FinishedEventFragmentDirections
                .actionFinishingEventFragmentToDetailEventFragment(it.id)
            findNavController().navigate(action)
        }

        binding.rvEventFinished.layoutManager = LinearLayoutManager(requireContext())
        binding.rvEventFinished.adapter = adapter

        viewModel.getFinishedEvents().observe(viewLifecycleOwner) { result ->
            when (result) {
                is Result.Loading -> {
                    binding.progressBar.visibility = View.VISIBLE
                }
                is Result.Error -> {
                    binding.progressBar.visibility = View.GONE
                    Toast.makeText(context, result.error, Toast.LENGTH_SHORT).show()
                }
                is Result.Success -> {
                    binding.progressBar.visibility = View.GONE
                    adapter.submitList(result.data)
                }
            }
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}