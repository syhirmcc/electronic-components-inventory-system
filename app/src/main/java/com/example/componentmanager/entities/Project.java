package com.example.componentmanager.entities;

import androidx.room.Entity;
import androidx.room.Ignore;
import androidx.room.PrimaryKey;

@Entity(tableName = "projects")
public class Project extends BaseEntity {
    @PrimaryKey(autoGenerate = true)
    private int projectID;
    private String projectName;
    private String projectType;
    private String description;
    private String dateCreated;

    @Ignore
    public Project(int projectID) {
        this.projectID = projectID;
    }

    public Project(int projectID, String projectName, String projectType, String description, String dateCreated) {
        this.projectID = projectID;
        this.projectName = projectName;
        this.projectType = projectType;
        this.description = description;
        this.dateCreated = dateCreated;
    }

    public int getProjectID() {
        return projectID;
    }

    public void setProjectID(int projectID) {
        this.projectID = projectID;
    }

    public String getProjectName() {
        return projectName;
    }

    public void setProjectName(String projectName) {
        this.projectName = projectName;
    }

    public String getProjectType() {
        return projectType;
    }

    public void setProjectType(String projectType) {
        this.projectType = projectType;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getDateCreated() {
        return dateCreated;
    }

    public void setDateCreated(String dateCreated) {
        this.dateCreated = dateCreated;
    }

    // Implementing BaseEntity abstract methods
    @Override
    public int getId() {
        return projectID;
    }

    @Override
    public String getDisplayName() {
        return projectName;
    }

    @Override
    public String getEntityType() {
        return "Project";
    }
}