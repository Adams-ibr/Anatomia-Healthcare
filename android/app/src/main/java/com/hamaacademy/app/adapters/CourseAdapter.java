package com.hamaacademy.app.adapters;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.hamaacademy.app.R;
import com.hamaacademy.app.models.Course;
import java.util.List;

public class CourseAdapter extends RecyclerView.Adapter<CourseAdapter.Holder> {
    public interface OnCourseClickListener { void onCourseClick(Course course); }
    private final List<Course> courses; private final OnCourseClickListener listener;
    public CourseAdapter(List<Course> courses, OnCourseClickListener listener) { this.courses = courses; this.listener = listener; }
    @NonNull @Override public Holder onCreateViewHolder(@NonNull ViewGroup parent, int type) {
        return new Holder(LayoutInflater.from(parent.getContext()).inflate(R.layout.course_list_item, parent, false));
    }
    @Override public void onBindViewHolder(@NonNull Holder holder, int position) {
        Course course = courses.get(position); holder.title.setText(course.getTitle() == null ? "Untitled course" : course.getTitle());
        holder.instructor.setText(course.getInstructor() == null ? "" : course.getInstructor());
        holder.itemView.setOnClickListener(v -> { if (listener != null) listener.onCourseClick(course); });
    }
    @Override public int getItemCount() { return courses == null ? 0 : courses.size(); }
    static class Holder extends RecyclerView.ViewHolder { final TextView title, instructor; Holder(View v) { super(v); title=v.findViewById(R.id.course_title); instructor=v.findViewById(R.id.course_instructor); } }
}
