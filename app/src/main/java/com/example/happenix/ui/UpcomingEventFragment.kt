package com.example.happenix.ui

import android.os.Bundle
import android.view.*
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.lifecycle.ViewModelProvider
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.happenix.adapter.EventAdapter
import com.example.happenix.data.remote.repository.Result
import com.example.happenix.databinding.FragmentUpcomingEventBinding
import com.example.happenix.di.EventInjection
import com.example.happenix.viewmodel.EventViewModel
import com.example.happenix.viewmodel.ViewModelFactory

class UpcomingEventFragment : Fragment() {

    private var _binding: FragmentUpcomingEventBinding? = null
    private val binding get() = _binding!!

    private lateinit var viewModel: EventViewModel
    private lateinit var adapter: EventAdapter

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentUpcomingEventBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {


        val factory = ViewModelFactory.getInstance(requireContext())

        viewModel = ViewModelProvider(this, factory)[EventViewModel::class.java]

        adapter = EventAdapter { event ->
            val action = UpcomingEventFragmentDirections
                .actionUpcomingEventFragmentToDetailEventFragment(event.id)
            findNavController().navigate(action)
        }

        binding.rvEventUpcoming.layoutManager = LinearLayoutManager(requireContext())
        binding.rvEventUpcoming.adapter = adapter

        viewModel.getUpcomingEvents().observe(viewLifecycleOwner) { result ->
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