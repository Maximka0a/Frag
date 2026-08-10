package com.example.frag.data.local

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import com.example.frag.data.local.dao.MatchDao
import com.example.frag.data.local.entity.MatchEntity


object RoomInstance{
    @Volatile private  var instance: AppDatabase?  = null

    fun get(context: Context):  AppDatabase=
        instance?: synchronized(this){
            instance  ?: Room.databaseBuilder(
                context.applicationContext,
                klass = AppDatabase::class.java,
                "match.db"
            ).fallbackToDestructiveMigration().build().also { instance = it }// че аписал  =уй пойму везде
        }
}

@Database(entities = [MatchEntity::class], version = 1)
abstract class AppDatabase : RoomDatabase() {
    abstract fun matchDao(): MatchDao
}