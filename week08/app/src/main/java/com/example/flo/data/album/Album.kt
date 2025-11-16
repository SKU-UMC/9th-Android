package com.example.flo.data.album

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "AlbumTable")
data class Album (
    @PrimaryKey(autoGenerate = false) var id: Int = 0, //이렇게 하는 의도가 정확히 뭘까..?
    var title: String = "",
    var singer: String = "",
    var isLike: Boolean = false,
    var coverImg: Int? = null,
)