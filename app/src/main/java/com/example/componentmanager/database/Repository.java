package com.example.componentmanager.database;

import android.app.Application;

import com.example.componentmanager.dao.CategoryDAO;
import com.example.componentmanager.dao.ComponentDAO;
import com.example.componentmanager.dao.ProjectDAO;
import com.example.componentmanager.entities.Category;
import com.example.componentmanager.entities.Component;
import com.example.componentmanager.entities.Project;

import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class Repository {
    private ProjectDAO mProjectDAO;
    private ComponentDAO mComponentDAO;
    private CategoryDAO mCategoryDAO;
    private List<Project> mAllProjects;
    private List<Component> mAllComponents;
    private List<Category> mAllCategories;

    private static final int NUMBER_OF_THREADS = 4;
    static final ExecutorService databaseExecutor = Executors.newFixedThreadPool(NUMBER_OF_THREADS);

    public Repository(Application application) {
        ComponentDatabaseBuilder db = ComponentDatabaseBuilder.getDatabase(application);
        mProjectDAO = db.projectDAO();
        mComponentDAO = db.componentDAO();
        mCategoryDAO = db.categoryDAO();
    }

    // Project operations
    public List<Project> getAllProjects() {
        databaseExecutor.execute(() -> {
            mAllProjects = mProjectDAO.getAllProjects();
        });
        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        return mAllProjects;
    }

    public void insert(Project project) {
        databaseExecutor.execute(() -> {
            mProjectDAO.insert(project);
        });
        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }

    public void update(Project project) {
        databaseExecutor.execute(() -> {
            mProjectDAO.update(project);
        });
        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }

    public void delete(Project project) {
        databaseExecutor.execute(() -> {
            mProjectDAO.delete(project);
        });
        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }

    // Component operations
    public List<Component> getComponentsByProject(int projectID) {
        databaseExecutor.execute(() -> {
            mAllComponents = mComponentDAO.getComponentsByProject(projectID);
        });
        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        return mAllComponents;
    }

    public List<Component> getAllComponents() {
        databaseExecutor.execute(() -> {
            mAllComponents = mComponentDAO.getAllComponents();
        });
        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        return mAllComponents;
    }

    public void insert(Component component) {
        databaseExecutor.execute(() -> {
            mComponentDAO.insert(component);
        });
        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }

    public void update(Component component) {
        databaseExecutor.execute(() -> {
            mComponentDAO.update(component);
        });
        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }

    public void delete(Component component) {
        databaseExecutor.execute(() -> {
            mComponentDAO.delete(component);
        });
        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }

    // Category operations
    public List<Category> getAllCategories() {
        databaseExecutor.execute(() -> {
            mAllCategories = mCategoryDAO.getAllCategories();
        });
        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        return mAllCategories;
    }

    public void insertCategory(Category category) {
        databaseExecutor.execute(() -> {
            mCategoryDAO.insert(category);
        });
        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }

    public int getCategoryCount() {
        final int[] count = {0};
        databaseExecutor.execute(() -> {
            count[0] = mCategoryDAO.getCategoryCount();
        });
        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        return count[0];
    }
}