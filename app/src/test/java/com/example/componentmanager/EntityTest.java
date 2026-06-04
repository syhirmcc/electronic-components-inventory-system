package com.example.componentmanager;

import com.example.componentmanager.entities.BaseEntity;
import com.example.componentmanager.entities.Project;
import com.example.componentmanager.entities.Component;

import org.junit.Test;
import static org.junit.Assert.*;

/**
 * Unit tests for Entity classes
 */
public class EntityTest {

    @Test
    public void testIsValidString_WithValidString() {
        // Create a concrete implementation of BaseEntity for testing
        Project project = new Project(1, "Test Project", "Buck Converter", "Test description", "01/14/2026");

        // Test valid string
        assertTrue("Valid string should return true", project.isValidString("Test"));
        assertTrue("Valid string with spaces should return true", project.isValidString("Test String"));
    }

    @Test
    public void testIsValidString_WithInvalidStrings() {
        Project project = new Project(1, "Test", "Type", "Desc", "01/14/2026");

        // Test invalid strings
        assertFalse("Null string should return false", project.isValidString(null));
        assertFalse("Empty string should return false", project.isValidString(""));
        assertFalse("Whitespace only should return false", project.isValidString("   "));
    }

    @Test
    public void testPolymorphism_ProjectEntityType() {
        Project project = new Project(1, "Solar Charger", "Buck Converter", "12V to 5V", "01/14/2026");

        // Test polymorphism - getEntityType returns correct type
        assertEquals("Project entity type should be 'Project'", "Project", project.getEntityType());
    }

    @Test
    public void testPolymorphism_ComponentEntityType() {
        Component component = new Component(1, 1, "LM7805", "Voltage Regulator",
                "7-35V", "5V", "1.5A", "TO-220", "Linear regulator");

        // Test polymorphism - getEntityType returns correct type
        assertEquals("Component entity type should be 'Component'", "Component", component.getEntityType());
    }

    @Test
    public void testProjectGetters() {
        Project project = new Project(1, "Test Project", "Buck Converter", "Test description", "01/14/2026");

        // Test getters
        assertEquals(1, project.getProjectID());
        assertEquals("Test Project", project.getProjectName());
        assertEquals("Buck Converter", project.getProjectType());
        assertEquals("Test description", project.getDescription());
        assertEquals("01/14/2026", project.getDateCreated());
    }

    @Test
    public void testComponentGetters() {
        Component component = new Component(1, 1, "LM7805", "Voltage Regulator",
                "7-35V", "5V", "1.5A", "TO-220", "Test notes");

        // Test getters
        assertEquals(1, component.getComponentID());
        assertEquals(1, component.getProjectID());
        assertEquals("LM7805", component.getComponentName());
        assertEquals("Voltage Regulator", component.getCategory());
        assertEquals("7-35V", component.getInputVoltageRange());
        assertEquals("5V", component.getOutputVoltage());
    }
}