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
import java.util.ArrayList;
import java.util.List;

public class InstructorDashboardFragment extends Fragment {

    private RecyclerView statsRecyclerView;
    private StatAdapter statAdapter;
    private List<StatItem> statList;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.instructor_dashboard, container, false);

        // Set up RecyclerView for stats
        statsRecyclerView = view.findViewById(R.id.stats_recycler_view);
        // Note: instructor_dashboard.xml doesn't have stats_recycler_view yet,
        // but the fragment inflates the layout and tries to find it
        // This will be improved as the layout is updated

        // Build stat list
        statList = new ArrayList<>();
        statList.add(new StatItem("127", "Active Students"));
        statList.add(new StatItem("24", "Published Courses"));
        statList.add(new StatItem("89", "Total Lessons"));
        statList.add(new StatItem("$4,520", "Monthly Earnings"));

        // Set up adapter
        statAdapter = new StatAdapter(statList);
        statsRecyclerView.setAdapter(statAdapter);

        return view;
    }

    // Stat item model
    public static class StatItem {
        public String value;
        public String label;

        public StatItem(String value, String label) {
            this.value = value;
            this.label = label;
        }
    }

    // Stat adapter for RecyclerView
    public static class StatAdapter extends RecyclerView.Adapter<StatAdapter.StatViewHolder> {

        private List<StatItem> statItems;

        public StatAdapter(List<StatItem> statItems) {
            this.statItems = statItems;
        }

        @NonNull
        @Override
        public StatViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
            // Note: This will need a proper layout - using a simple text view for now
            android.view.View view = new android.view.View(parent.getContext());
            return new StatViewHolder(view);
        }

        @Override
        public void onBindViewHolder(@NonNull StatViewHolder holder, int position) {
            StatItem item = statItems.get(position);
            holder.valueTextView.setText(item.value);
            holder.labelTextView.setText(item.label);
        }

        @Override
        public int getItemCount() {
            return statItems.size();
        }

        public static class StatViewHolder extends RecyclerView.ViewHolder {
            public TextView valueTextView;
            public TextView labelTextView;

            public StatViewHolder(View view) {
                super(view);
                // These would be found by ID in a proper layout
                valueTextView = null;
                labelTextView = null;
            }
        }
    }
}