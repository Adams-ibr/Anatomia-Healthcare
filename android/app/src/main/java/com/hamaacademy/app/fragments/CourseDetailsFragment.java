package com.hamaacademy.app.fragments;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import com.hamaacademy.app.R;
import com.hamaacademy.app.models.Course;
import com.hamaacademy.app.network.NetworkClient;
import com.hamaacademy.app.network.AnatomiaApi;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class CourseDetailsFragment extends Fragment {

    private static final String ARG_COURSE_ID = "course_id";

    // Factory method - pass course ID when creating fragment
    public static CourseDetailsFragment newInstance(int courseId) {
        CourseDetailsFragment fragment = new CourseDetailsFragment();
        Bundle args = new Bundle();
        args.putInt(ARG_COURSE_ID, courseId);
        fragment.setArguments(args);
        return fragment;
    }

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_course_details, container, false);

        // Get course ID from arguments
        int courseId = 1;
        if (getArguments() != null) {
            courseId = getArguments().getInt(ARG_COURSE_ID);
        }

        // Fetch course details from API
        AnatomiaApi api = NetworkClient.getApi();
        Call<Course> call = api.getCourseById(courseId);

        call.enqueue(new Callback<Course>() {
            @Override
            public void onResponse(Call<Course> call, Response<Course> response) {
                if (response.isSuccessful() && response.body() != null) {
                    Course course = response.body();

                    // Populate UI with course data
                    // Course Image
                    // ImageView courseImage = view.findViewById(R.id.course_image);
                    // TODO: Set image using Glide/Picasso: Glide.with(context).load(course.getImageUrl()).into(courseImage);

                    // Course Title
                    // TextView courseTitle = view.findViewById(R.id.course_title);
                    // courseTitle.setText(course.getTitle());

                    // Instructor
                    // TextView courseInstructor = view.findViewById(R.id.course_instructor);
                    // courseInstructor.setText("by " + course.getInstructor());

                    // Description
                    // TextView courseDescription = view.findViewById(R.id.course_description);
                    // courseDescription.setText(course.getDescription());

                    // Rating
                    // RatingBar ratingBar = view.findViewById(R.id.rating_bar);
                    // ratingBar.setRating((float) course.getRating());

                    // Duration & Students
                    // TextView durationText = view.findViewById(R.id.duration_text);
                    // durationText.setText(course.getDuration() + " hours");
                    // TextView studentsText = view.findViewById(R.id.students_text);
                    // studentsText.setText(course.getStudentsEnrolled() + " students");
                } else {
                    // Show: course not found
                }
            }

            @Override
            public void onFailure(Call<Course> call, Throwable t) {
                // Show: network error message
            }
        });

        return view;
    }
}