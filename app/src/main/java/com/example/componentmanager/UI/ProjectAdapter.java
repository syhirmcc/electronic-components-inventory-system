package com.example.componentmanager.UI;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.componentmanager.R;
import com.example.componentmanager.entities.Project;

import java.util.List;

public class ProjectAdapter extends RecyclerView.Adapter<ProjectAdapter.ProjectViewHolder> {

    private List<Project> mProjects;
    private final Context context;
    private final LayoutInflater mInflater;

    public ProjectAdapter(Context context) {
        mInflater = LayoutInflater.from(context);
        this.context = context;
    }

    public class ProjectViewHolder extends RecyclerView.ViewHolder {
        private final TextView projectItemView;

        public ProjectViewHolder(@NonNull View itemView) {
            super(itemView);
            projectItemView = itemView.findViewById(R.id.textView2);
            itemView.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    int position = getAdapterPosition();
                    final Project current = mProjects.get(position);
                    Intent intent = new Intent(context, ProjectDetails.class);
                    intent.putExtra("projectID", current.getProjectID());
                    context.startActivity(intent);
                }
            });
        }
    }

    @NonNull
    @Override
    public ProjectAdapter.ProjectViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View itemView = mInflater.inflate(R.layout.project_list_item, parent, false);
        return new ProjectViewHolder(itemView);
    }

    @Override
    public void onBindViewHolder(@NonNull ProjectAdapter.ProjectViewHolder holder, int position) {
        if (mProjects != null) {
            Project current = mProjects.get(position);
            String name = current.getProjectName();
            holder.projectItemView.setText(name);
        } else {
            holder.projectItemView.setText("No projects");
        }
    }

    @Override
    public int getItemCount() {
        if (mProjects != null) {
            return mProjects.size();
        } else return 0;
    }

    public void setProjects(List<Project> projects) {
        mProjects = projects;
        notifyDataSetChanged();
    }
}