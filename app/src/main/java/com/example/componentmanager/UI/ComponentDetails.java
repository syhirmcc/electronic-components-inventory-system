package com.example.componentmanager.UI;

import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.widget.ArrayAdapter;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.componentmanager.R;
import com.example.componentmanager.database.Repository;
import com.example.componentmanager.entities.Category;
import com.example.componentmanager.entities.Component;

import java.util.ArrayList;
import java.util.List;

public class ComponentDetails extends AppCompatActivity {
    private Repository repository;
    private EditText editComponentName;
    private Spinner spinnerCategory;
    private EditText editInputVoltage;
    private EditText editOutputVoltage;
    private EditText editMaxCurrent;
    private EditText editPackageType;
    private EditText editNotes;
    private int componentID;
    private int projectID;
    private Component currentComponent;
    private List<String> categoryNames;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_component_details);
        setTitle("Component Details");

        editComponentName = findViewById(R.id.editComponentName);
        spinnerCategory = findViewById(R.id.spinnerCategory);
        editInputVoltage = findViewById(R.id.editInputVoltage);
        editOutputVoltage = findViewById(R.id.editOutputVoltage);
        editMaxCurrent = findViewById(R.id.editMaxCurrent);
        editPackageType = findViewById(R.id.editPackageType);
        editNotes = findViewById(R.id.editNotes);

        repository = new Repository(getApplication());

        // Populate spinner with categories from database
        List<Category> categories = repository.getAllCategories();
        categoryNames = new ArrayList<>();
        for (Category category : categories) {
            categoryNames.add(category.getCategoryName());
        }

        ArrayAdapter<String> adapter = new ArrayAdapter<>(this,
                android.R.layout.simple_spinner_item, categoryNames);
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerCategory.setAdapter(adapter);

        componentID = getIntent().getIntExtra("componentID", -1);
        projectID = getIntent().getIntExtra("projectID", -1);

        if (componentID != -1) {
            List<Component> allComponents = repository.getAllComponents();
            for (Component c : allComponents) {
                if (c.getComponentID() == componentID) {
                    currentComponent = c;
                    editComponentName.setText(c.getComponentName());

                    // Set spinner to the correct category
                    int position = categoryNames.indexOf(c.getCategory());
                    if (position >= 0) {
                        spinnerCategory.setSelection(position);
                    }

                    editInputVoltage.setText(c.getInputVoltageRange());
                    editOutputVoltage.setText(c.getOutputVoltage());
                    editMaxCurrent.setText(c.getMaxCurrent());
                    editPackageType.setText(c.getPackageType());
                    editNotes.setText(c.getNotes());
                }
            }
        }
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.menu_component_details, menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        if (item.getItemId() == R.id.componentsave) {
            // Validate inputs
            String name = editComponentName.getText().toString().trim();
            String category = spinnerCategory.getSelectedItem().toString();
            String inputVoltage = editInputVoltage.getText().toString().trim();
            String outputVoltage = editOutputVoltage.getText().toString().trim();
            String maxCurrent = editMaxCurrent.getText().toString().trim();
            String packageType = editPackageType.getText().toString().trim();
            String notes = editNotes.getText().toString().trim();

            // Check for empty required fields
            if (name.isEmpty()) {
                Toast.makeText(this, "Component name is required", Toast.LENGTH_SHORT).show();
                return true;
            }

            if (category.isEmpty()) {
                Toast.makeText(this, "Category is required", Toast.LENGTH_SHORT).show();
                return true;
            }

            if (inputVoltage.isEmpty()) {
                Toast.makeText(this, "Input voltage is required", Toast.LENGTH_SHORT).show();
                return true;
            }

            // Save component
            Component component;
            if (componentID == -1) {
                component = new Component(0, projectID, name, category,
                        inputVoltage, outputVoltage, maxCurrent, packageType, notes);
                repository.insert(component);
            } else {
                component = new Component(componentID, projectID, name, category,
                        inputVoltage, outputVoltage, maxCurrent, packageType, notes);
                repository.update(component);
            }
            Toast.makeText(this, "Component saved", Toast.LENGTH_SHORT).show();
            finish();
            return true;
        }
        if (item.getItemId() == R.id.componentdelete) {
            if (currentComponent != null) {
                repository.delete(currentComponent);
                Toast.makeText(this, "Component deleted", Toast.LENGTH_SHORT).show();
                finish();
            }
            return true;
        }
        if (item.getItemId() == android.R.id.home) {
            this.finish();
            return true;
        }
        return super.onOptionsItemSelected(item);
    }
}