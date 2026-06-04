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
import com.example.componentmanager.entities.Component;

import java.util.List;

public class ComponentAdapter extends RecyclerView.Adapter<ComponentAdapter.ComponentViewHolder> {

    private List<Component> mComponents;
    private final Context context;
    private final LayoutInflater mInflater;

    public ComponentAdapter(Context context) {
        mInflater = LayoutInflater.from(context);
        this.context = context;
    }

    public class ComponentViewHolder extends RecyclerView.ViewHolder {
        private final TextView componentItemView;

        public ComponentViewHolder(@NonNull View itemView) {
            super(itemView);
            componentItemView = itemView.findViewById(R.id.textView3);
            itemView.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    int position = getAdapterPosition();
                    final Component current = mComponents.get(position);
                    Intent intent = new Intent(context, ComponentDetails.class);
                    intent.putExtra("componentID", current.getComponentID());
                    intent.putExtra("projectID", current.getProjectID());
                    context.startActivity(intent);
                }
            });
        }
    }

    @NonNull
    @Override
    public ComponentAdapter.ComponentViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View itemView = mInflater.inflate(R.layout.component_list_item, parent, false);
        return new ComponentViewHolder(itemView);
    }

    @Override
    public void onBindViewHolder(@NonNull ComponentAdapter.ComponentViewHolder holder, int position) {
        if (mComponents != null) {
            Component current = mComponents.get(position);
            String name = current.getComponentName();
            holder.componentItemView.setText(name);
        } else {
            holder.componentItemView.setText("No components");
        }
    }

    @Override
    public int getItemCount() {
        if (mComponents != null) {
            return mComponents.size();
        } else return 0;
    }

    public void setComponents(List<Component> components) {
        mComponents = components;
        notifyDataSetChanged();
    }
}