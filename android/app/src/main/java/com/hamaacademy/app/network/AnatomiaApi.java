package com.hamaacademy.app.network;

import com.hamaacademy.app.models.Course;
import java.util.List;
import retrofit2.Call;
import retrofit2.http.GET;
import retrofit2.http.Query;

public interface AnatomiaApi {
    @GET("api/auth/courses") Call<CourseListResponse> getCourses(@Query("limit") int limit);
    class CourseListResponse { public List<Course> courses; }
}
