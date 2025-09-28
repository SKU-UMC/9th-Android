package com.example.mission02

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import com.example.mission02.databinding.FragmentAlbumBinding

class AlbumFragment : Fragment() {
    private var _binding: FragmentAlbumBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        _binding = FragmentAlbumBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        val title = arguments?.getString("albumTitle").orEmpty()
        val artist = arguments?.getString("albumArtist").orEmpty()
        val coverRes = arguments?.getInt("albumCoverRes") ?: R.mipmap.ic_launcher_round

        binding.tvAlbumTitle.text = title
        binding.tvAlbumArtist.text = artist
        binding.imgAlbum.setImageResource(coverRes)
    }

    override fun onDestroyView() {
        _binding = null
        super.onDestroyView()
    }
}
