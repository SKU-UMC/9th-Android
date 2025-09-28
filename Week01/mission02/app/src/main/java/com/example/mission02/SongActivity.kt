// SongActivity.kt
package com.example.mission02

import android.app.Activity
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.mission02.databinding.ActivitySongBinding

class SongActivity : AppCompatActivity() {
    private lateinit var binding: ActivitySongBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivitySongBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // MainActivity에서 전달받은 값 표시
        val title = intent.getStringExtra(EXTRA_TITLE).orEmpty()
        val artist = intent.getStringExtra(EXTRA_ARTIST).orEmpty()
        binding.tvSongTitle.text = title
        binding.tvSongArtist.text = artist

        // 완료 버튼 클릭 시 앨범 제목을 결과로 돌려주기
        binding.btnDone.setOnClickListener {
            intent.putExtra(RESULT_ALBUM_TITLE, "돌려보낼 앨범 제목")
            setResult(Activity.RESULT_OK, intent)
            finish()
        }
    }

    companion object {
        const val EXTRA_TITLE = "extra_title"
        const val EXTRA_ARTIST = "extra_artist"
        const val RESULT_ALBUM_TITLE = "result_album_title"
    }
}
