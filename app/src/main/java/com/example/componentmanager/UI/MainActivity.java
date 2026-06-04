package com.example.componentmanager.UI;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;

import androidx.appcompat.app.AppCompatActivity;

import com.example.componentmanager.R;
import com.example.componentmanager.database.Repository;
import com.example.componentmanager.entities.Category;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        setTitle("Component Manager");

        // Pre-populate categories if database is empty
        Repository repository = new Repository(getApplication());
        if (repository.getCategoryCount() == 0) {
            repository.insertCategory(new Category("Voltage Regulator"));
            repository.insertCategory(new Category("MOSFET"));
            repository.insertCategory(new Category("Capacitor"));
            repository.insertCategory(new Category("Diode"));
            repository.insertCategory(new Category("IC"));
            repository.insertCategory(new Category("Transistor"));
            repository.insertCategory(new Category("Resistor"));
            repository.insertCategory(new Category("Inductor"));
        }
    }

    public void enterProjects(View view) {
        Intent intent = new Intent(MainActivity.this, ProjectList.class);
        startActivity(intent);
    }
}