// MainActivity.kt
package com.example.mission02

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.Toast
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity
import androidx.navigation.fragment.NavHostFragment
import androidx.navigation.ui.setupWithNavController
import com.example.mission02.databinding.ActivityMainBinding
import com.example.mission02.databinding.ViewMiniPlayerBinding

class MainActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMainBinding
    private lateinit var miniBinding: ViewMiniPlayerBinding

    private val songLauncher = registerForActivityResult(
        ActivityResultContracts.StartActivityForResult()
    ) { result ->
        val albumTitle = result.data?.getStringExtra(SongActivity.RESULT_ALBUM_TITLE) ?: return@registerForActivityResult
        Toast.makeText(this, albumTitle, Toast.LENGTH_SHORT).show()
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // mini player binding
        val miniView: View = binding.root.findViewById(R.id.mini_player)
        miniBinding = ViewMiniPlayerBinding.bind(miniView)

        // 예시 데이터
        val title = "제목 예시"
        val artist = "가수 예시"
        miniBinding.tvTitle.text = title
        miniBinding.tvArtist.text = artist

        // 클릭 시 SongActivity 실행
        miniBinding.root.setOnClickListener {
            val intent = Intent(this, SongActivity::class.java)
                .putExtra(SongActivity.EXTRA_TITLE, title)
                .putExtra(SongActivity.EXTRA_ARTIST, artist)
            songLauncher.launch(intent)
        }

        // 네비게이션 연결
        val navHost = supportFragmentManager
            .findFragmentById(R.id.main_fragmentContainer) as NavHostFragment
        binding.mainBnv.setupWithNavController(navHost.navController)
    }
}
