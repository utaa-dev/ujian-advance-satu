package com.example.happenix.ui

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.lifecycleScope
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.happenix.adapter.FavoriteAdapter
import com.example.happenix.databinding.FragmentFavoriteEventBinding
import com.example.happenix.viewmodel.FavoriteViewModel
import com.example.happenix.viewmodel.ViewModelFactory
import kotlinx.coroutines.launch

class FavoriteEventFragment : Fragment() {

    private var _binding: FragmentFavoriteEventBinding? = null
    private val binding get() = _binding!!

    private lateinit var viewModel: FavoriteViewModel
    private lateinit var adapter: FavoriteAdapter

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentFavoriteEventBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)


        val factory = ViewModelFactory.getInstance(requireContext())

        viewModel = ViewModelProvider(this, factory)[FavoriteViewModel::class.java]

        adapter = FavoriteAdapter(
            onClick = { event ->
                val action = FavoriteEventFragmentDirections
                    .actionFavoriteEventFragmentToDetailEventFragment(event.id)
                findNavController().navigate(action)
            },

            onFavoriteClick = { event ->
                lifecycleScope.launch {
                    viewModel.setFavorite(event.id, false)
                }
            }
        )

        binding.rvEvent.layoutManager = LinearLayoutManager(requireContext())
        binding.rvEvent.adapter = adapter

        viewModel.getFavorites().observe(viewLifecycleOwner) {
            adapter.submitList(it)
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}