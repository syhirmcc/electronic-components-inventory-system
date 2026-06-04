package com.example.componentmanager.entities;

import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "components")
public class Component extends BaseEntity {
    @PrimaryKey(autoGenerate = true)
    private int componentID;
    private int projectID; // Foreign key to Project
    private String componentName;
    private String category; // e.g., "Voltage Regulator", "MOSFET", "Gate Driver"
    private String inputVoltageRange;
    private String outputVoltage;
    private String maxCurrent;
    private String packageType; // e.g., "TO-220", "SOT-23"
    private String notes;

    public Component(int componentID, int projectID, String componentName, String category,
                     String inputVoltageRange, String outputVoltage, String maxCurrent,
                     String packageType, String notes) {
        this.componentID = componentID;
        this.projectID = projectID;
        this.componentName = componentName;
        this.category = category;
        this.inputVoltageRange = inputVoltageRange;
        this.outputVoltage = outputVoltage;
        this.maxCurrent = maxCurrent;
        this.packageType = packageType;
        this.notes = notes;
    }

    // Getters and Setters
    public int getComponentID() {
        return componentID;
    }

    public void setComponentID(int componentID) {
        this.componentID = componentID;
    }

    public int getProjectID() {
        return projectID;
    }

    public void setProjectID(int projectID) {
        this.projectID = projectID;
    }

    public String getComponentName() {
        return componentName;
    }

    public void setComponentName(String componentName) {
        this.componentName = componentName;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public String getInputVoltageRange() {
        return inputVoltageRange;
    }

    public void setInputVoltageRange(String inputVoltageRange) {
        this.inputVoltageRange = inputVoltageRange;
    }

    public String getOutputVoltage() {
        return outputVoltage;
    }

    public void setOutputVoltage(String outputVoltage) {
        this.outputVoltage = outputVoltage;
    }

    public String getMaxCurrent() {
        return maxCurrent;
    }

    public void setMaxCurrent(String maxCurrent) {
        this.maxCurrent = maxCurrent;
    }

    public String getPackageType() {
        return packageType;
    }

    public void setPackageType(String packageType) {
        this.packageType = packageType;
    }

    public String getNotes() {
        return notes;
    }

    public void setNotes(String notes) {
        this.notes = notes;
    }

    // Implementing BaseEntity abstract methods
    @Override
    public int getId() {
        return componentID;
    }

    @Override
    public String getDisplayName() {
        return componentName;
    }

    @Override
    public String getEntityType() {
        return "Component";
    }
}

