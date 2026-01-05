package com.example.roomtwotablesexample;

import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;

import java.util.List;

@Dao
public interface CourseDao {

    @Insert
    void insert(CourseEntity course);

    @Query("SELECT * FROM courses WHERE student_id = :studentId")
    List<CourseEntity> getCoursesForStudent(int studentId);
}
