package com.example.componentmanager.UI;

import android.content.Intent;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.componentmanager.R;
import com.example.componentmanager.database.Repository;
import com.example.componentmanager.entities.Project;
import com.google.android.material.floatingactionbutton.FloatingActionButton;

import java.util.List;

public class ProjectList extends AppCompatActivity {
    private Repository repository;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_project_list);
        setTitle("Projects");

        FloatingActionButton fab = findViewById(R.id.floatingActionButton);
        fab.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(ProjectList.this, ProjectDetails.class);
                startActivity(intent);
            }
        });

        repository = new Repository(getApplication());
        RecyclerView recyclerView = findViewById(R.id.recyclerview);
        final ProjectAdapter adapter = new ProjectAdapter(this);
        recyclerView.setAdapter(adapter);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        List<Project> allProjects = repository.getAllProjects();
        adapter.setProjects(allProjects);
    }

    @Override
    protected void onResume() {
        super.onResume();
        List<Project> allProjects = repository.getAllProjects();
        RecyclerView recyclerView = findViewById(R.id.recyclerview);
        final ProjectAdapter adapter = new ProjectAdapter(this);
        recyclerView.setAdapter(adapter);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        adapter.setProjects(allProjects);
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.menu_project_list, menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        if (item.getItemId() == android.R.id.home) {
            this.finish();
            return true;
        }
        return super.onOptionsItemSelected(item);
    }
}