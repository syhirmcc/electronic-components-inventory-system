package com.example.componentmanager.UI;

import android.widget.SearchView;
import android.content.Intent;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.componentmanager.R;
import com.example.componentmanager.database.Repository;
import com.example.componentmanager.entities.Component;
import com.example.componentmanager.entities.Project;
import com.google.android.material.floatingactionbutton.FloatingActionButton;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Locale;

public class ProjectDetails extends AppCompatActivity {
    private Repository repository;
    private EditText editProjectName;
    private EditText editProjectType;
    private EditText editDescription;
    private EditText editDateCreated;
    private int projectID;
    private Project currentProject;
    private SearchView searchView;
    private List<Component> allComponents;
    private ComponentAdapter componentAdapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_project_details);
        setTitle("Project Details");

        editProjectName = findViewById(R.id.editProjectName);
        editProjectType = findViewById(R.id.editProjectType);
        editDescription = findViewById(R.id.editDescription);
        editDateCreated = findViewById(R.id.editDateCreated);

        repository = new Repository(getApplication());

        projectID = getIntent().getIntExtra("projectID", -1);
        if (projectID != -1) {
            // Edit existing project
            List<Project> allProjects = repository.getAllProjects();
            for (Project p : allProjects) {
                if (p.getProjectID() == projectID) {
                    currentProject = p;
                    editProjectName.setText(p.getProjectName());
                    editProjectType.setText(p.getProjectType());
                    editDescription.setText(p.getDescription());
                    editDateCreated.setText(p.getDateCreated());
                }
            }
        }

        FloatingActionButton fab = findViewById(R.id.floatingActionButton2);
        fab.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(ProjectDetails.this, ComponentDetails.class);
                intent.putExtra("projectID", projectID);
                startActivity(intent);
            }
        });

        // Setup RecyclerView
        RecyclerView recyclerView = findViewById(R.id.componentRecyclerView);
        List<Component> filteredComponents = projectID != -1 ? repository.getComponentsByProject(projectID) : new ArrayList<>();
        allComponents = filteredComponents;
        componentAdapter = new ComponentAdapter(this);
        recyclerView.setAdapter(componentAdapter);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        componentAdapter.setComponents(filteredComponents);

        // Setup SearchView
        searchView = findViewById(R.id.searchView);
        searchView.setOnQueryTextListener(new SearchView.OnQueryTextListener() {
            @Override
            public boolean onQueryTextSubmit(String query) {
                return false;
            }

            @Override
            public boolean onQueryTextChange(String newText) {
                filterComponents(newText);
                return true;
            }
        });
    }

    private void filterComponents(String query) {
        if (allComponents == null) return;

        List<Component> filtered = new ArrayList<>();

        if (query.isEmpty()) {
            filtered = allComponents;
        } else {
            for (Component component : allComponents) {
                String name = component.getComponentName() != null ? component.getComponentName().toLowerCase() : "";
                String category = component.getCategory() != null ? component.getCategory().toLowerCase() : "";
                String voltage = component.getInputVoltageRange() != null ? component.getInputVoltageRange().toLowerCase() : "";

                if (name.contains(query.toLowerCase()) ||
                        category.contains(query.toLowerCase()) ||
                        voltage.contains(query.toLowerCase())) {
                    filtered.add(component);
                }
            }
        }

        componentAdapter.setComponents(filtered);
    }

    private void generateComponentReport() {
        SimpleDateFormat dateFormat = new SimpleDateFormat("MM/dd/yyyy HH:mm:ss", Locale.getDefault());
        String currentDateTime = dateFormat.format(new Date());

        StringBuilder report = new StringBuilder();
        report.append("===== COMPONENT INVENTORY REPORT =====\n\n");
        report.append("Project: ").append(editProjectName.getText().toString()).append("\n");
        report.append("Generated: ").append(currentDateTime).append("\n\n");
        report.append("--------------------------------------------------\n");
        report.append(String.format("%-20s %-15s %-15s\n", "Component", "Category", "Voltage"));
        report.append("--------------------------------------------------\n");

        if (allComponents != null && !allComponents.isEmpty()) {
            for (Component component : allComponents) {
                report.append(String.format("%-20s %-15s %-15s\n",
                        truncate(component.getComponentName(), 20),
                        truncate(component.getCategory(), 15),
                        truncate(component.getInputVoltageRange(), 15)));
            }
        } else {
            report.append("No components found.\n");
        }

        report.append("--------------------------------------------------\n");
        report.append("Total Components: ").append(allComponents != null ? allComponents.size() : 0).append("\n");

        Intent shareIntent = new Intent(Intent.ACTION_SEND);
        shareIntent.setType("text/plain");
        shareIntent.putExtra(Intent.EXTRA_SUBJECT, "Component Report - " + editProjectName.getText().toString());
        shareIntent.putExtra(Intent.EXTRA_TEXT, report.toString());
        startActivity(Intent.createChooser(shareIntent, "Share Report"));

        Toast.makeText(this, "Report generated!", Toast.LENGTH_SHORT).show();
    }

    private String truncate(String text, int length) {
        if (text == null) return "";
        return text.length() > length ? text.substring(0, length) : text;
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.menu_project_details, menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        if (item.getItemId() == R.id.projectsave) {
            // Validate inputs
            String name = editProjectName.getText().toString().trim();
            String type = editProjectType.getText().toString().trim();
            String desc = editDescription.getText().toString().trim();
            String date = editDateCreated.getText().toString().trim();

            // Check for empty required fields
            if (name.isEmpty()) {
                Toast.makeText(this, "Project name is required", Toast.LENGTH_SHORT).show();
                return true;
            }

            if (type.isEmpty()) {
                Toast.makeText(this, "Project type is required", Toast.LENGTH_SHORT).show();
                return true;
            }

            if (date.isEmpty()) {
                Toast.makeText(this, "Date is required", Toast.LENGTH_SHORT).show();
                return true;
            }

            // Validate date format (simple check for MM/DD/YYYY)
            if (!date.matches("\\d{2}/\\d{2}/\\d{4}")) {
                Toast.makeText(this, "Date must be in MM/DD/YYYY format", Toast.LENGTH_SHORT).show();
                return true;
            }

            // Save project
            Project project;
            if (projectID == -1) {
                project = new Project(0, name, type, desc, date);
                repository.insert(project);
            } else {
                project = new Project(projectID, name, type, desc, date);
                repository.update(project);
            }
            Toast.makeText(this, "Project saved", Toast.LENGTH_SHORT).show();
            finish();
            return true;
        }
        if (item.getItemId() == R.id.projectdelete) {
            if (currentProject != null) {
                repository.delete(currentProject);
                Toast.makeText(this, "Project deleted", Toast.LENGTH_SHORT).show();
                finish();
            }
            return true;
        }
        if (item.getItemId() == R.id.generatereport) {
            generateComponentReport();
            return true;
        }
        if (item.getItemId() == android.R.id.home) {
            this.finish();
            return true;
        }
        return super.onOptionsItemSelected(item);
    }

    @Override
    protected void onResume() {
        super.onResume();
        RecyclerView recyclerView = findViewById(R.id.componentRecyclerView);
        List<Component> filteredComponents = projectID != -1 ? repository.getComponentsByProject(projectID) : new ArrayList<>();
        allComponents = filteredComponents;
        ComponentAdapter newAdapter = new ComponentAdapter(this);
        recyclerView.setAdapter(newAdapter);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        newAdapter.setComponents(filteredComponents);
        componentAdapter = newAdapter;
    }
}