package com.example.componentmanager.dao;

import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;

import com.example.componentmanager.entities.Category;

import java.util.List;

@Dao
public interface CategoryDAO {

    @Insert
    void insert(Category category);

    @Query("SELECT * FROM categories ORDER BY categoryName ASC")
    List<Category> getAllCategories();

    @Query("SELECT COUNT(*) FROM categories")
    int getCategoryCount();
}