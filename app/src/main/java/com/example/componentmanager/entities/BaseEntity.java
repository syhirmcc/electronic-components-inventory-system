package com.example.componentmanager.entities;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

public abstract class BaseEntity {

    // Common method all entities can use
    public String getCurrentDateTime() {
        SimpleDateFormat dateFormat = new SimpleDateFormat("MM/dd/yyyy HH:mm:ss", Locale.getDefault());
        return dateFormat.format(new Date());
    }

    // Abstract method - forces subclasses to implement
    public abstract int getId();

    // Abstract method - forces subclasses to implement
    public abstract String getDisplayName();

    // Polymorphic method - can be overridden
    public String getEntityType() {
        return "Entity";
    }

    // Common validation
    public boolean isValidString(String value) {
        return value != null && !value.trim().isEmpty();
    }
}