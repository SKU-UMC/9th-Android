package com.example.flo.albumfrag

import android.os.Bundle
import androidx.fragment.app.Fragment
import androidx.viewpager2.adapter.FragmentStateAdapter

class AlbumVPAdapter(fragment: Fragment, private val albumId: Int) : FragmentStateAdapter(fragment){

    override fun getItemCount(): Int = 3

    override fun createFragment(position: Int): Fragment {
        val bundle = Bundle().apply {
            putInt("albumId", albumId+1) //이 방식이 맞나...
        }

        return when (position) {
            0 -> SongFragment().apply { arguments = bundle }
            1 -> DetailFragment().apply { arguments = bundle }
            else -> VideoFragment().apply { arguments = bundle }
        }

    }

}