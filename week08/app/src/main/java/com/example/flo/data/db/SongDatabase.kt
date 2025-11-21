package com.example.flo.data.db

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import com.example.flo.data.album.Album
import com.example.flo.data.album.AlbumDao
import com.example.flo.data.like.Like
import com.example.flo.data.song.Song
import com.example.flo.data.song.SongDao
import com.example.flo.data.user.User
import com.example.flo.data.user.UserDao

@Database(entities = [Song::class, Album::class, User::class, Like::class], version = 4)
abstract class SongDatabase: RoomDatabase() {
    abstract fun songDao(): SongDao
    abstract fun albumDao(): AlbumDao
    abstract fun userDao(): UserDao

    companion object {
        private var instance: SongDatabase? =  null

        @Synchronized
        fun getInstance(context: Context): SongDatabase? {
            if (instance==null) {
                synchronized(SongDatabase::class){
                    instance = Room.databaseBuilder(
                        context.applicationContext,
                        SongDatabase::class.java,
                        name = "song-database" //다른 데이터 베이스랑 이름 겹치면 꼬임
                    ).fallbackToDestructiveMigration().allowMainThreadQueries().build() //원래는 메인 스레드로 하는 게 아님
                }
            }
            return instance
        }
    }

}