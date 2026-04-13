package com.example.happenix.ui

import android.os.Bundle
import android.text.Html
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.lifecycleScope
import com.bumptech.glide.Glide
import com.example.happenix.R
import com.example.happenix.data.remote.repository.Result
import com.example.happenix.databinding.FragmentDetailEventBinding
import com.example.happenix.viewmodel.DetailViewModel
import com.example.happenix.viewmodel.ViewModelFactory
import kotlinx.coroutines.launch

class DetailEventFragment : Fragment() {

    private var _binding: FragmentDetailEventBinding? = null
    private val binding get() = _binding!!

    private lateinit var viewModel: DetailViewModel
    private var isFavorite = false
    private var currentEventId: Int = 0

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentDetailEventBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val args = DetailEventFragmentArgs.fromBundle(requireArguments())
        val id = args.eventId

        val factory = ViewModelFactory.getInstance(requireContext())

        viewModel = ViewModelProvider(this, factory)[DetailViewModel::class.java]

        viewModel.getDetailEvent(id).observe(viewLifecycleOwner) { result ->
            when (result) {
                is Result.Loading -> {
                }

                is Result.Success -> {
                    val event = result.data
                    currentEventId = event.id

                    binding.tvTitle.text = event.name
                    binding.tvBeginTime.text = event.beginTime
                    binding.tvEndTime.text = event.endTime
                    binding.tvLocation.text = event.cityName
                    binding.tvCategory.text = event.category
                    binding.tvOwner.text = event.ownerName
                    binding.tvQuota.text = "${event.registrants}/${event.quota}"
                    binding.tvSummary.text = event.summary
                    binding.tvDescription.text = Html.fromHtml(event.description, Html.FROM_HTML_MODE_COMPACT)



                    Glide.with(requireContext())
                        .load(event.mediaCover)
                        .into(binding.ivMediaCover)

                    checkFavorite(event.id)
                }

                is Result.Error -> {
                    Toast.makeText(context, result.error, Toast.LENGTH_SHORT).show()
                }
            }
        }

        binding.ivFavorite.setOnClickListener {
            isFavorite = !isFavorite
            viewModel.setFavorite(currentEventId, isFavorite)
            updateFavoriteIcon()
        }
        }

    private fun checkFavorite(id: Int) {
        lifecycleScope.launch {
            isFavorite = viewModel.isFavorite(id)
            updateFavoriteIcon()
        }
    }

    private fun updateFavoriteIcon() {
        if (isFavorite) {
            binding.ivFavorite.setImageResource(R.drawable.ic_favorite_red)
        } else {
            binding.ivFavorite.setImageResource(R.drawable.ic_favorite_gray)
        }
    }


    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}