package com.example.flo.locker

import android.os.Bundle
import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.appcompat.app.AppCompatActivity
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.flo.databinding.FragmentSavedalbumBinding
import com.example.flo.data.album.Album
import com.example.flo.data.db.SongDatabase

class SavedalbumFragment : Fragment() {

    //갱신
    lateinit var binding : FragmentSavedalbumBinding
    lateinit var albumDB: SongDatabase

    override fun onCreateView(

        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        binding = FragmentSavedalbumBinding.inflate(inflater, container, false)
        albumDB = SongDatabase.getInstance(requireContext())!!

        return binding.root
    }

    override fun onStart() {
        super.onStart()
        initRecyclerview()
    }

    private fun initRecyclerview(){
        binding.savedAlbumRv.layoutManager = LinearLayoutManager(context, LinearLayoutManager.VERTICAL, false)

        val savedAlbumRVAdapter = SavedAlbumRVAdapter()

        //이거 강사가 이상하게 한 것 같은데 내가 나중에 다시 해야겠다.
        savedAlbumRVAdapter.setMyItemClickListener(object : SavedAlbumRVAdapter.MyItemClickListener{
            override fun onRemoveAlbum(albumId: Int) {
                albumDB.albumDao().getLikedAlbums(getJwt())
            }
        })

        binding.savedAlbumRv.adapter = savedAlbumRVAdapter

        //리사이클러뷰에 좋아요한 앨범을 불러옴
        savedAlbumRVAdapter.addAlbums(albumDB.albumDao().getLikedAlbums(getJwt()) as ArrayList)
    }

    private fun getJwt() : Int {
        val spf = activity?.getSharedPreferences("auth" , AppCompatActivity.MODE_PRIVATE)
        val jwt = spf!!.getInt("jwt", 0)
        Log.d("MAIN_ACT/GET_JWT", "jwt_token: $jwt")

        return jwt
    }

}