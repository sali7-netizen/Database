package com.example.roomtwotablesexample;

import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;

import java.util.List;

@Dao
public interface StudentDao {

    @Insert
    void insert(StudentEntity student);

    @Query("SELECT * FROM students")
    List<StudentEntity> getAllStudents();
}
