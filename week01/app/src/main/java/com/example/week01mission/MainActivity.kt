package com.example.week01mission
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.example.week01mission.ui.theme.Week01MissionTheme
import android.widget.ImageView
import android.widget.TextView
import kotlin.collections.mutableMapOf
import android.graphics.Color
import android.widget.Toast


class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.guideline) // guideline.xml 연결
        enableEdgeToEdge()
//        setContent {
//            Week01MissionTheme {
//                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
//                    Greeting(
//                        name = "Android",
//                        modifier = Modifier.padding(innerPadding)
//                    )
//                }
//            }
//        }

        // 이미지와 텍스트 매핑
        var imagetextMap = mutableMapOf<ImageView, TextView>()

        val idleImage = findViewById<ImageView>(R.id.idleImage)
        val happyImage = findViewById<ImageView>(R.id.happyImage)
        val sosoImage = findViewById<ImageView>(R.id.sosoImage)
        val sadImage = findViewById<ImageView>(R.id.sadImage)
        val angryImage = findViewById<ImageView>(R.id.angryImage)

        imagetextMap[idleImage] = findViewById<TextView>(R.id.idleText)
        imagetextMap[happyImage] = findViewById<TextView>(R.id.happyText)
        imagetextMap[sosoImage] = findViewById<TextView>(R.id.sosoText)
        imagetextMap[sadImage] = findViewById<TextView>(R.id.sadText)
        imagetextMap[angryImage] = findViewById<TextView>(R.id.angryText)

        //출력할 메세지를 저장할 문자열 배열
        var texts = arrayOf<String>(
            "기분좋은 일 있어?",
            "무슨일이길래 그리 들뜬걸까나?",
            "오늘은 그냥 수업만 들은 거야?",
            "그럴 땐 그냥 자는게 답이야. 자장가 불러 줄까?",
            "누가 너 화나게 했어? 내가 혼내줄게"
            )


        // 클릭 이벤트
        for ((imageView, textView) in imagetextMap) {
            imageView.setOnClickListener {
                // 모든 텍스트 색상 초기화
                imagetextMap.values.forEach { it.setTextColor(Color.BLACK) }

                when (imageView) { //switch-case
                    idleImage -> {textView.setTextColor(Color.YELLOW)
                        Toast.makeText(this, texts[0], Toast.LENGTH_SHORT).show()}
                    happyImage -> {textView.setTextColor(Color.CYAN)
                        Toast.makeText(this, texts[1], Toast.LENGTH_SHORT).show()}
                    sosoImage -> {textView.setTextColor(Color.BLUE)
                        Toast.makeText(this, texts[2], Toast.LENGTH_SHORT).show()}
                    sadImage -> {textView.setTextColor(Color.GREEN)
                        Toast.makeText(this, texts[3], Toast.LENGTH_SHORT).show()}
                    angryImage -> {textView.setTextColor(Color.RED)
                        Toast.makeText(this, texts[4], Toast.LENGTH_SHORT).show()}
                }

            }
        }


    }
}
