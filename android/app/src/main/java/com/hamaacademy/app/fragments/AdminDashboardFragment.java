package com.hamaacademy.app.fragments;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.hamaacademy.app.R;
import com.hamaacademy.app.adapters.AdminStatAdapter;
import java.util.ArrayList;
import java.util.List;

public class AdminDashboardFragment extends Fragment {

    private RecyclerView dashRecyclerView;
    private AdminStatAdapter dashAdapter;
    private List<AdminStatAdapter.Item> dashList;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.admin_dashboard, container, false);

        // Set up RecyclerView
        dashRecyclerView = view.findViewById(R.id.admin_dashboard_recycler_view);
        dashRecyclerView.setLayoutManager(new LinearLayoutManager(getActivity()));

        // Build dashboard items
        dashList = new ArrayList<>();
        dashList.add(new AdminStatAdapter.Item("Users", "1,234", "Manage users"));
        dashList.add(new AdminStatAdapter.Item("Courses", "247", "Manage courses"));
        dashList.add(new AdminStatAdapter.Item("Enrollments", "3,456", "View enrollments"));
        dashList.add(new AdminStatAdapter.Item("Revenue", "$45,230", "Financial reports"));

        // Set up adapter
        dashAdapter = new AdminStatAdapter(dashList);
        dashRecyclerView.setAdapter(dashAdapter);

        return view;
    }

}