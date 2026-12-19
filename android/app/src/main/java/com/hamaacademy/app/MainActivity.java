package com.hamaacademy.app;

import android.os.Bundle;
import android.view.MenuItem;
import android.widget.FrameLayout;
import androidx.appcompat.app.ActionBarDrawerToggle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.core.view.GravityCompat;
import androidx.drawerlayout.widget.DrawerLayout;
import com.google.android.material.navigation.NavigationView;

public class MainActivity extends AppCompatActivity {

    private DrawerLayout drawerLayout;
    private NavigationView navigationView;
    private FrameLayout contentFrame;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_base);

        // Set up toolbar
        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);

        // Set up drawer layout
        drawerLayout = findViewById(R.id.drawer_layout);
        navigationView = findViewById(R.id.nav_view);
        contentFrame = findViewById(R.id.content_frame);

        // Set up navigation toggle
        ActionBarDrawerToggle toggle = new ActionBarDrawerToggle(
                this, drawerLayout, toolbar,
                R.string.navigation_drawer_open,
                R.string.navigation_drawer_close);
        drawerLayout.addDrawerListener(toggle);
        toggle.syncState();

        // Set up navigation item selections
        navigationView.setNavigationItemSelectedListener(item -> {
            int id = item.getItemId();
            selectDrawerItem(item);
            return true;
        });

        // Select default screen based on saved instance state or role
        if (savedInstanceState == null) {
            // Default to student dashboard
            navigationView.setCheckedItem(R.id.nav_student_dashboard);
            selectDrawerItem(navigationView.getMenu().getItem(0));
        }
    }

    private void selectDrawerItem(MenuItem menuItem) {
        // Create fragment based on item ID
        androidx.fragment.app.FragmentManager fragmentManager = getSupportFragmentManager();
        androidx.fragment.app.FragmentTransaction fragmentTransaction = fragmentManager.beginTransaction();

        int id = menuItem.getItemId();

        // Handle different navigation items
        if (id == R.id.nav_student_dashboard) {
            fragmentTransaction.replace(R.id.content_frame, new StudentDashboardFragment()).commit();
        } else if (id == R.id.nav_student_courses) {
            fragmentTransaction.replace(R.id.content_frame, new CoursesFragment()).commit();
        } else if (id == R.id.nav_student_assignments) {
            fragmentTransaction.replace(R.id.content_frame, new AssignmentsFragment()).commit();
        } else if (id == R.id.nav_student_assessments) {
            fragmentTransaction.replace(R.id.content_frame, new AssessmentsFragment()).commit();
        } else if (id == R.id.nav_student_calendar) {
            fragmentTransaction.replace(R.id.content_frame, new CalendarFragment()).commit();
        } else if (id == R.id.nav_student_messages) {
            fragmentTransaction.replace(R.id.content_frame, new MessagesFragment()).commit();
        } else if (id == R.id.nav_student_community) {
            fragmentTransaction.replace(R.id.content_frame, new CommunityFragment()).commit();
        } else if (id == R.id.nav_student_profile) {
            fragmentTransaction.replace(R.id.content_frame, new ProfileFragment()).commit();
        } else if (id == R.id.nav_student_settings) {
            fragmentTransaction.replace(R.id.content_frame, new SettingsFragment()).commit();
        } else if (id == R.id.nav_instructor_dashboard) {
            fragmentTransaction.replace(R.id.content_frame, new InstructorDashboardFragment()).commit();
        } else if (id == R.id.nav_instructor_courses) {
            fragmentTransaction.replace(R.id.content_frame, new InstructorCoursesFragment()).commit();
        } else if (id == R.id.nav_instructor_create_course) {
            fragmentTransaction.replace(R.id.content_frame, new CreateCourseFragment()).commit();
        } else if (id == R.id.nav_instructor_students) {
            fragmentTransaction.replace(R.id.content_frame, new InstructorStudentsFragment()).commit();
        } else if (id == R.id.nav_instructor_analytics) {
            fragmentTransaction.replace(R.id.content_frame, new InstructorAnalyticsFragment()).commit();
        } else if (id == R.id.nav_instructor_earnings) {
            fragmentTransaction.replace(R.id.content_frame, new InstructorEarningsFragment()).commit();
        } else if (id == R.id.nav_instructor_messages) {
            fragmentTransaction.replace(R.id.content_frame, new MessagesFragment()).commit();
        } else if (id == R.id.nav_admin_dashboard) {
            fragmentTransaction.replace(R.id.content_frame, new AdminDashboardFragment()).commit();
        } else if (id == R.id.nav_admin_users) {
            fragmentTransaction.replace(R.id.content_frame, new AdminUsersFragment()).commit();
        } else if (id == R.id.nav_admin_courses) {
            fragmentTransaction.replace(R.id.content_frame, new AdminCoursesFragment()).commit();
        } else if (id == R.id.nav_admin_categories) {
            fragmentTransaction.replace(R.id.content_frame, new AdminCategoriesFragment()).commit();
        } else if (id == R.id.nav_admin_modules) {
            fragmentTransaction.replace(R.id.content_frame, new AdminModulesFragment()).commit();
        } else if (id == R.id.nav_admin_lessons) {
            fragmentTransaction.replace(R.id.content_frame, new AdminLessonsFragment()).commit();
        } else if (id == R.id.nav_admin_flashcards) {
            fragmentTransaction.replace(R.id.content_frame, new AdminFlashcardsFragment()).commit();
        } else if (id == R.id.nav_admin_question_bank) {
            fragmentTransaction.replace(R.id.content_frame, new AdminQuestionBankFragment()).commit();
        } else if (id == R.id.nav_admin_enrollments) {
            fragmentTransaction.replace(R.id.content_frame, new AdminEnrollmentsFragment()).commit();
        } else if (id == R.id.nav_admin_certificates) {
            fragmentTransaction.replace(R.id.content_frame, new AdminCertificatesFragment()).commit();
        } else if (id == R.id.nav_admin_orders) {
            fragmentTransaction.replace(R.id.content_frame, new AdminOrdersFragment()).commit();
        } else if (id == R.id.nav_admin_payments) {
            fragmentTransaction.replace(R.id.content_frame, new AdminPaymentsFragment()).commit();
        } else if (id == R.id.nav_admin_products) {
            fragmentTransaction.replace(R.id.content_frame, new AdminProductsFragment()).commit();
        } else if (id == R.id.nav_admin_coupons) {
            fragmentTransaction.replace(R.id.content_frame, new AdminCouponsFragment()).commit();
        } else if (id == R.id.nav_admin_team) {
            fragmentTransaction.replace(R.id.content_frame, new AdminTeamFragment()).commit();
        } else if (id == R.id.nav_admin_departments) {
            fragmentTransaction.replace(R.id.content_frame, new AdminDepartmentsFragment()).commit();
        } else if (id == R.id.nav_admin_partners) {
            fragmentTransaction.replace(R.id.content_frame, new AdminPartnersFragment()).commit();
        } else if (id == R.id.nav_admin_careers) {
            fragmentTransaction.replace(R.id.content_frame, new AdminCareersFragment()).commit();
        } else if (id == R.id.nav_admin_applications) {
            fragmentTransaction.replace(R.id.content_frame, new AdminApplicationsFragment()).commit();
        } else {
            // Default - close drawer
            drawerLayout.closeDrawer(GravityCompat.START);
            return;
        }

        // Close the navigation drawer
        drawerLayout.closeDrawer(GravityCompat.START);
    }

    @Override
    public void onBackPressed() {
        if (drawerLayout.isDrawerOpen(GravityCompat.START)) {
            drawerLayout.closeDrawer(GravityCompat.START);
        } else {
            super.onBackPressed();
        }
    }
}