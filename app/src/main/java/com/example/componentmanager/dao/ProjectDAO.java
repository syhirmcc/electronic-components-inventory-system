package com.example.componentmanager.dao;

import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;
import androidx.room.Delete;
import com.example.componentmanager.entities.Project;
import java.util.List;

@Dao // <--- Add this
public interface ProjectDAO {

    @Insert
    void insert(Project project);

    @Update
    void update(Project project);

    @Delete
    void delete(Project project);

    @Query("SELECT * FROM projects ORDER BY projectID ASC")
    List<Project> getAllProjects();
}