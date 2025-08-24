package com.example.dailynotes.database;

import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.OnConflictStrategy;

import com.example.dailynotes.model.Note;

@Dao
 interface NoteDao {

 //   @Insert(onConflict = OnConflictStrategy.REPLACE)
    //suspend fun insertNote(note:Note)
}