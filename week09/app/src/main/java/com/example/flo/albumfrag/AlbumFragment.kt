package com.example.flo.albumfrag

import android.content.Context.MODE_PRIVATE
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import com.example.flo.R
import com.example.flo.activities.MainActivity
import com.example.flo.databinding.FragmentAlbumBinding
import com.example.flo.data.album.Album
import com.example.flo.data.db.SongDatabase
import com.example.flo.data.like.Like
import com.example.flo.home.HomeFragment
import com.google.android.material.tabs.TabLayoutMediator
import com.google.gson.Gson

class AlbumFragment : Fragment() {
    lateinit var binding: FragmentAlbumBinding
    private var gson: Gson = Gson()

    private val information = arrayListOf("수록곡", "상세정보", "영상")
    private var isLiked: Boolean = false

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        binding = FragmentAlbumBinding.inflate(inflater, container, false)

        //Home에서 넘어온 데이터 받아오기
        val albumData = arguments?.getString("album")
        val album = gson.fromJson(albumData, Album::class.java)

        //Home에서 넘어온 데이터 반영
        isLiked = isLikedAlbum(album.id)
        setInit(album) //앨범 정보 뷰바인딩
        setOnClickListeners(album)

        //홈프래그먼트로의 화면전환
        binding.albumBackIv.setOnClickListener {
            (context as MainActivity).supportFragmentManager.beginTransaction()
                .replace(R.id.main_frm, HomeFragment())
                .commitAllowingStateLoss()
        }

        //뷰페이저 어댑터 객체 생성시 앨범 id를 넘겨줌  -> 송프래그먼트(수록곡) 정보를 넘겨줌
        val albumAdapter = AlbumVPAdapter(this, album.id)
        binding.albumContentVp.adapter = albumAdapter

        //탭레이아웃과 연결
        TabLayoutMediator(binding.albumContentTb, binding.albumContentVp) { tap, position ->
            tap.text = information[position]
        }.attach()

        return binding.root

    }

    //리팩토링 중. 일단 사용 x
    private fun getAlbumDatas(): Album {
        // 1. arguments로 전달받은 albumId 꺼내기
        val albumId = arguments?.getInt("albumId", 0) ?: 0
        // 2. DB에서 앨범 조회
        val songDB = SongDatabase.getInstance(requireContext())!!
        val album = songDB.albumDao().getAlbum(albumId)
        return album
    }

    //앨범 정보 뷰바인딩
    private fun setInit(album: Album) {
        binding.albumAlbumIv.setImageResource(album.coverImg!!)
        binding.albumMusicTitleTv.text = album.title.toString()
        binding.albumSingerNameTv.text = album.singer.toString()
        if (isLiked) {
            binding.albumLikeIv.setImageResource(R.drawable.ic_my_like_on)
        } else {
            binding.albumLikeIv.setImageResource(R.drawable.ic_my_like_off)
        }
    }

    //SharedPreferences에서 JWT를 가져오는 메서드
    private fun getJwt(): Int {
        val spf = activity?.getSharedPreferences("auth", MODE_PRIVATE) //activity?->프래그먼트에서의 작성방법
        return spf!!.getInt("jwt", 0)
    }

    private fun likeAlbum(userId:Int, albumId:Int) {
        val songDB = SongDatabase.getInstance(requireContext())!!
        val like = Like(userId, albumId)

        songDB.albumDao().likeAlbum(like)
    }

    private fun isLikedAlbum(albumId: Int): Boolean {
        val songDB = SongDatabase.getInstance(requireContext())!!
        val userId = getJwt()

        val likeId: Int? = songDB.albumDao().isLikedAlbum(userId, albumId)
        return likeId != null //유저가 좋아요를 했으면 null이 아님
    }

    private fun disLikedAlbum(userId: Int, albumId: Int) {
        val songDB = SongDatabase.getInstance(requireContext())!!
        songDB.albumDao().disLikedAlbum(userId, albumId)
    }

    private fun setOnClickListeners(album: Album) {
        val userId = getJwt()
        binding.albumLikeIv.setOnClickListener {
            if (isLiked) {
                binding.albumLikeIv.setImageResource(R.drawable.ic_my_like_off)
                disLikedAlbum(userId, album.id)
            }else {
                binding.albumLikeIv.setImageResource(R.drawable.ic_my_like_on)
                likeAlbum(userId, album.id)
            }
        }
    }

}