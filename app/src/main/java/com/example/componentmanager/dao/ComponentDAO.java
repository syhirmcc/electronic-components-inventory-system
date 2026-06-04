package com.example.componentmanager.dao;

import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.OnConflictStrategy;
import androidx.room.Query;
import androidx.room.Update;

import com.example.componentmanager.entities.Component;

import java.util.List;

@Dao
public interface ComponentDAO {

    @Insert(onConflict = OnConflictStrategy.IGNORE)
    void insert(Component component);

    @Update
    void update(Component component);

    @Delete
    void delete(Component component);

    @Query("SELECT * FROM components WHERE projectID = :projectID ORDER BY componentID ASC")
    List<Component> getComponentsByProject(int projectID);

    @Query("SELECT * FROM components ORDER BY componentID ASC")
    List<Component> getAllComponents();

    @Query("SELECT * FROM components WHERE componentID = :componentID")
    Component getComponentById(int componentID);
}