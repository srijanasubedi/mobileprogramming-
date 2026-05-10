package com.example.studentapp;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;

public class DonorAdapter extends RecyclerView.Adapter<DonorAdapter.ViewHolder> {
    ArrayList<Person> list;
    public DonorAdapter(ArrayList<Person> list) { this.list = list; }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_donor, parent, false);
        return new ViewHolder(v);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        Person p = list.get(position);
        holder.bloodIcon.setText(p.bloodGroup);
        holder.name.setText(p.name);
        holder.details.setText("Age: " + p.age + " | Address: " + p.address);
        holder.contact.setText("Contact: " + p.contact);
    }

    @Override
    public int getItemCount() { return list.size(); }

    static class ViewHolder extends RecyclerView.ViewHolder {
        TextView bloodIcon, name, details, contact;
        public ViewHolder(View itemView) {
            super(itemView);
            bloodIcon = itemView.findViewById(R.id.tvBloodGroupIcon);
            name = itemView.findViewById(R.id.tvName);
            details = itemView.findViewById(R.id.tvDetails);
            contact = itemView.findViewById(R.id.tvContact);
        }
    }
}