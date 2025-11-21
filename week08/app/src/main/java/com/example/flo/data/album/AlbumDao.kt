package com.example.flo.data.album

import androidx.room.*
import com.example.flo.data.like.Like

@Dao
interface AlbumDao {
    @Insert
    fun insert(album: Album)

    @Update
    fun update(album: Album)

    @Delete
    fun delete(album: Album)

    @Query("SELECT * FROM AlbumTable") // 테이블의 모든 값을 가져와라
    fun getAlbums(): List<Album>

    //WHERE을 조건문처럼 사용, id값으로 해당하는 앨범을 받아옴
    @Query("SELECT*FROM AlbumTable WHERE id=:id")
    fun getAlbum(id: Int): Album

    //LikeTable 사용

    @Insert
    fun likeAlbum(like: Like)

    //좋아요 했는지 안했는지 확인
    @Query("SELECT id FROM LikeTable WHERE userId = :userId AND albumId =:albumId")
    fun isLikedAlbum(userId:Int, albumId:Int): Int?

    //앨범 좋아요 취소
    @Query("DELETE FROM LikeTable WHERE userId = :userId AND albumId =:albumId")
    fun disLikedAlbum(userId:Int, albumId:Int): Int?

    //LikeTable, AlbumTable을 각각 LT, AT로 대신 사용하겠다
    //LEFT JOIN on : 왼쪽에 있는 LT를 기준으로 조인을 시켜주겠다. 즉 테이블을 붙임 -> LT.albumID=AT.id가 되도록!
    //현재 사용자와 LT에 있는 userId가 같은 것들의 정보만 모두 가져와라
    @Query("SELECT AT.* FROM LikeTable as LT LEFT JOIN AlbumTable as AT on LT.albumId = AT.id WHERE LT.userId = :userId")
    fun getLikedAlbums(userId:Int) : List<Album>

}