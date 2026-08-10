package com.example.frag.data.local.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.example.frag.data.local.entity.MatchEntity
import kotlinx.coroutines.flow.Flow

//getAll(): Flow<List<MatchEntity>> — не suspend, Flow следит за таблицей
//insertAll(matches: List<MatchEntity>) — suspend, onConflict = REPLACE
//clear() — suspend, пригодится (см. ниже)

@Dao
interface MatchDao {

    @Query("SELECT * FROM matches")
    fun getAll(): Flow<List<MatchEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAll(matches: List<MatchEntity>)

    @Query("DELETE FROM matches")
    suspend fun clear()

    //   а разве поиск по матчу   и тд чтобы реализовывать экран подробностей
}