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
import com.hamaacademy.app.adapters.CourseAdapter;
import com.hamaacademy.app.network.AnatomiaApi;
import com.hamaacademy.app.models.Course;
import com.hamaacademy.app.network.NetworkClient;
import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class CoursesFragment extends Fragment {

    private RecyclerView coursesRecyclerView;
    private CourseAdapter courseAdapter;
    private List<Course> courseList;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.student_dashboard, container, false);

        // Set up RecyclerView
        coursesRecyclerView = view.findViewById(R.id.courses_recycler_view);
        coursesRecyclerView.setLayoutManager(new LinearLayoutManager(getActivity()));

        // Fetch courses from API
        fetchCourses();

        return view;
    }

    private void fetchCourses() {
        AnatomiaApi api = NetworkClient.getApi();
        Call<AnatomiaApi.CourseListResponse> call = api.getCourses(50);

        call.enqueue(new Callback<AnatomiaApi.CourseListResponse>() {
            @Override
            public void onResponse(Call<AnatomiaApi.CourseListResponse> call, Response<AnatomiaApi.CourseListResponse> response) {
                if (response.isSuccessful() && response.body() != null) {
                    courseList = response.body().courses;

                    // Set up adapter
                    courseAdapter = new CourseAdapter(courseList, course -> {
                        if (course.getId() > 0) requireActivity().getSupportFragmentManager().beginTransaction().replace(R.id.content_frame, CourseDetailsFragment.newInstance(course.getId())).addToBackStack(null).commit();
                    });
                    coursesRecyclerView.setAdapter(courseAdapter);
                } else {
                    // Show error
                } else if (isAdded()) {
                    android.widget.Toast.makeText(requireContext(), "Courses are unavailable right now.", android.widget.Toast.LENGTH_LONG).show();
                }
            }

            @Override
            public void onFailure(Call<AnatomiaApi.CourseListResponse> call, Throwable t) {
                if (isAdded()) android.widget.Toast.makeText(requireContext(), "Could not load courses. Check your connection and try again.", android.widget.Toast.LENGTH_LONG).show();
            }
        });
    }

}