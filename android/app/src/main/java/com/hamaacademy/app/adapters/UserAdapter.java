package com.hamaacademy.app.adapters;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.hamaacademy.app.R;
import java.util.List;

public class UserAdapter extends RecyclerView.Adapter<UserAdapter.UserViewHolder> {

    private List<String> userNames;
    private OnUserClickListener clickListener;

    public interface OnUserClickListener {
        void onUserClick(String userName);
    }

    public UserAdapter(List<String> userNames, OnUserClickListener listener) {
        this.userNames = userNames;
        this.clickListener = listener;
    }

    @Override
    public UserViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(android.R.layout.simple_list_item_1, parent, false);
        return new UserViewHolder(view);
    }

    @Override
    public void onBindViewHolder(UserViewHolder holder, int position) {
        String userName = userNames.get(position);
        holder.textView.setText(userName);
        holder.itemView.setOnClickListener v -> clickListener.onUserClick(userName);
    }

    @Override
    public int getItemCount() {
        return userNames.size();
    }

    public static class UserViewHolder extends RecyclerView.ViewHolder {
        public TextView textView;

        public UserViewHolder(View view) {
            super(view);
            textView = view.findViewById(android.R.id.text1);
        }
    }
}