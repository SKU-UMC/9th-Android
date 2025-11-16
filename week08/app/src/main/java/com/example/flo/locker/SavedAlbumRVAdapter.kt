package com.example.flo.locker

import android.annotation.SuppressLint
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.flo.databinding.ItemSavedalbumBinding
import com.example.flo.data.album.Album

class SavedAlbumRVAdapter():
    RecyclerView.Adapter<SavedAlbumRVAdapter.ViewHolder>() {

    private val albums = ArrayList<Album>()
    interface MyItemClickListener {
        //fun onItemClick(savedSong: SavedSong)
        fun onRemoveAlbum(albumId: Int)
    }

    private lateinit var myItemClickListener: SavedAlbumRVAdapter.MyItemClickListener

    fun setMyItemClickListener(itemClickListener: MyItemClickListener) {
        myItemClickListener = itemClickListener
    }

    override fun onCreateViewHolder(
        viewGroup: ViewGroup,
        viewType: Int
    ): SavedAlbumRVAdapter.ViewHolder {
        val binding = ItemSavedalbumBinding.inflate(
            LayoutInflater.from(viewGroup.context), viewGroup, false
        )

        return ViewHolder(binding)
    }

    override fun onBindViewHolder(holder: SavedAlbumRVAdapter.ViewHolder, position: Int) {
        holder.bind(albums[position])
        holder.binding.albumCrudIv.setOnClickListener {
            myItemClickListener.onRemoveAlbum(albums[position].id)
            removeAlbum(position)
        }
    }

    override fun getItemCount(): Int = albums.size

    @SuppressLint("NotifyDataSetChanged")
    fun addAlbums(albumList: ArrayList<Album>) {
        albums.clear()            // 기존 리스트 비우고
        albums.addAll(albumList)  // 새 리스트 추가
        notifyDataSetChanged()    // 리사이클러뷰 갱신
    }

    @SuppressLint("NotifyDataSetChanged")
    fun removeAlbum(position: Int) {
        albums.removeAt(position)
        notifyDataSetChanged()
    }
    inner class ViewHolder(var binding: ItemSavedalbumBinding): RecyclerView.ViewHolder(binding.root) {
        fun bind(album: Album) {
            binding.albumTitleTv.text = album.title
            binding.albumSingerNameTv.text = album.singer
            binding.itemAlbumCoverImgIv.setImageResource(album.coverImg!!)
            //binding.albumInformationTv.text = album.information
        }

    }

}