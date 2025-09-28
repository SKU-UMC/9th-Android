package com.example.mission02

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.core.os.bundleOf
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import com.example.mission02.databinding.FragmentHomeBinding

class HomeFragment : Fragment() {
    private var _binding: FragmentHomeBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(i: LayoutInflater, c: ViewGroup?, s: Bundle?): View {
        _binding = FragmentHomeBinding.inflate(i, c, false)
        return binding.root
    }

    override fun onViewCreated(v: View, s: Bundle?) {
        // 더미 데이터
        val coverRes = R.mipmap.ic_launcher_round
        binding.imgRelease.setImageResource(coverRes)
        binding.tvReleaseTitle.text = "오늘의 신곡"
        binding.tvReleaseArtist.text = "아티스트"

        binding.todayReleaseItem.setOnClickListener {
            val args = bundleOf(
                ARG_ALBUM_TITLE to binding.tvReleaseTitle.text.toString(),
                ARG_ALBUM_ARTIST to binding.tvReleaseArtist.text.toString(),
                ARG_ALBUM_COVER to coverRes
            )
            findNavController().navigate(R.id.albumFragment, args)
        }
    }

    override fun onDestroyView() {
        _binding = null
        super.onDestroyView()
    }

    companion object {
        const val ARG_ALBUM_TITLE = "albumTitle"
        const val ARG_ALBUM_ARTIST = "albumArtist"
        const val ARG_ALBUM_COVER = "albumCover"
    }
}
