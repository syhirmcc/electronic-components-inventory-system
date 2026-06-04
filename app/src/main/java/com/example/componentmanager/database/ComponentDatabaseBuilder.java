package com.example.componentmanager.database;

import android.content.Context;

import androidx.room.Database;
import androidx.room.Room;
import androidx.room.RoomDatabase;

import com.example.componentmanager.dao.CategoryDAO;
import com.example.componentmanager.dao.ComponentDAO;
import com.example.componentmanager.dao.ProjectDAO;
import com.example.componentmanager.entities.Category;
import com.example.componentmanager.entities.Component;
import com.example.componentmanager.entities.Project;

@Database(entities = {Project.class, Component.class, Category.class}, version = 4, exportSchema = false)
public abstract class ComponentDatabaseBuilder extends RoomDatabase {

    public abstract ProjectDAO projectDAO();
    public abstract ComponentDAO componentDAO();
    public abstract CategoryDAO categoryDAO();

    private static volatile ComponentDatabaseBuilder INSTANCE;

    static ComponentDatabaseBuilder getDatabase(final Context context) {
        if (INSTANCE == null) {
            synchronized (ComponentDatabaseBuilder.class) {
                if (INSTANCE == null) {
                    INSTANCE = Room.databaseBuilder(context.getApplicationContext(),
                                    ComponentDatabaseBuilder.class, "ComponentDatabase.db")
                            .fallbackToDestructiveMigration()
                            .build();
                }
            }
        }
        return INSTANCE;
    }
}