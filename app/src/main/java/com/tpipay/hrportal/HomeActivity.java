package com.tpipay.hrportal;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.PopupMenu;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.drawerlayout.widget.DrawerLayout;
import androidx.fragment.app.Fragment;

import com.google.android.material.bottomnavigation.BottomNavigationView;

public class HomeActivity extends AppCompatActivity {

    DrawerLayout drawerLayout;
    BottomNavigationView bottomNavigationView;

    TextView username, txtrole;
    ImageView imgProfile, imgNotification, holidayCalender, taskOverview;
    View topHeader;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_home);

        drawerLayout = findViewById(R.id.drawerLayout);
        bottomNavigationView = findViewById(R.id.bottom_navigation);

        username = findViewById(R.id.username);
        txtrole = findViewById(R.id.txtrole);
        imgProfile = findViewById(R.id.imgProfile);
        imgNotification = findViewById(R.id.img_notification);
        holidayCalender = findViewById(R.id.holiday_calender);
        taskOverview = findViewById(R.id.txttaskoverview);
        topHeader = findViewById(R.id.topHeader);

        imgProfile.setOnClickListener(this::showProfileMenu);

        // USER DATA
        SharedPreferences prefs = getSharedPreferences("APP_PREF", MODE_PRIVATE);
        username.setText("Welcome, " + prefs.getString("name", "User"));
        txtrole.setText(prefs.getString("role", "STAFF"));

        // DEFAULT FRAGMENT
        if (savedInstanceState == null) {
            loadFragment(new DashboardFragment());
            bottomNavigationView.setSelectedItemId(R.id.nav_home);
        }

        // BOTTOM NAVIGATION
        bottomNavigationView.setOnItemSelectedListener(item -> {

            int id = item.getItemId();
            Fragment fragment = null;

            if (id == R.id.nav_home) {
                fragment = new DashboardFragment();

            } else if (id == R.id.nav_attendance) {
                fragment = new MyAttendanceFragment();

            } else if (id == R.id.nav_leave) {
                fragment = new MyLeaveFragment();

            } else if (id == R.id.nav_reports) {
                fragment = new MyWorkReportFragment();

            } else if (id == R.id.nav_assigned) {
                fragment = new MyAssignedWorkFragment();
            }

            if (fragment != null) {
                loadFragment(fragment);
                return true;
            }
            return false;
        });


        // HEADER ICONS
        imgNotification.setOnClickListener(v ->
                loadFragment(new NotificationFragment()));

        holidayCalender.setOnClickListener(v ->
                loadFragment(new HoildayCalenderFragment()));

        taskOverview.setOnClickListener(v ->
                loadFragment(new TaskOverviewFragment()));
    }

    private void showProfileMenu(View view) {
        PopupMenu popupMenu = new PopupMenu(this, view);
        popupMenu.getMenuInflater().inflate(R.menu.profile_menu, popupMenu.getMenu());

        popupMenu.setOnMenuItemClickListener(item -> {

//            if (item.getItemId() == R.id.menu_edit_profile) {
//                startActivity(new Intent(this, EditProfileActivity.class));
//                return true;
//            }

            if (item.getItemId() == R.id.menu_edit_profile) {
                startActivity(new Intent(this, MyProfilePageActivity.class));
                return true;
            }
            if (item.getItemId() == R.id.menu_checkin_history) {
                loadFragment(new CheckInOutHistoryFragment());
                return true;
            }
            if (item.getItemId() == R.id.menu_logout) {
                logout();
                return true;
            }

            return false;
        });

        popupMenu.show();
    }

    private void logout() {
        // ✅ Clear session
        getSharedPreferences("APP_PREF", MODE_PRIVATE)
                .edit()
                .clear()
                .apply();

        Intent intent = new Intent(HomeActivity.this, MainActivity.class);
        intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
        startActivity(intent);
        finish();
    }

    private void loadFragment(Fragment fragment) {

        SharedPreferences prefs = getSharedPreferences("APP_PREF", MODE_PRIVATE);
        Bundle bundle = new Bundle();
        bundle.putString("token", prefs.getString("token", ""));
        fragment.setArguments(bundle);

        if (fragment instanceof DashboardFragment) {
            topHeader.setVisibility(View.VISIBLE);
        } else {
            topHeader.setVisibility(View.GONE);
        }

        getSupportFragmentManager()
                .beginTransaction()
                .replace(R.id.fragment_container, fragment)
                .addToBackStack(null)
                .commit();
    }
}


//package com.tpipay.hrportal;
//
//import android.app.Notification;
//import android.content.Intent;
//import android.content.SharedPreferences;
//import android.os.Bundle;
//import android.view.View;
//import android.widget.ImageView;
//import android.widget.LinearLayout;
//import android.widget.PopupMenu;
//import android.widget.TextView;
//
//import androidx.appcompat.app.AppCompatActivity;
//import androidx.drawerlayout.widget.DrawerLayout;
//import androidx.fragment.app.Fragment;
//
//public class HomeActivity extends AppCompatActivity {
//
//    DrawerLayout drawerLayout;
//    LinearLayout menuDashboard, menuAttendance, menuAssignedWork;
//    TextView username,txtrole;
//    ImageView imgProfile;
//    LinearLayout myWorkReport;
//    LinearLayout navHome, navAttendance, navLeave, navReports, navAssigned;
//    LinearLayout topHeader;
//    @Override
//    protected void onCreate(Bundle savedInstanceState) {
//        super.onCreate(savedInstanceState);
//        setContentView(R.layout.activity_home);
//
//        drawerLayout = findViewById(R.id.drawerLayout);
//
//        username = findViewById(R.id.username);
//        txtrole = findViewById(R.id.txtrole);
//        imgProfile = findViewById(R.id.imgProfile);
//
//        navHome = findViewById(R.id.navHome);
//        navAttendance = findViewById(R.id.navAttendance);
//        navLeave = findViewById(R.id.navLeave);
//        navReports = findViewById(R.id.navReports);
//        navAssigned = findViewById(R.id.navAssigned);
//        topHeader = findViewById(R.id.topHeader);
//        ImageView txttaskoverview = findViewById(R.id.txttaskoverview);
//        ImageView img_notification = findViewById(R.id.img_notification);
//        ImageView holiday_calender = findViewById(R.id.holiday_calender);
//
//        txttaskoverview.setOnClickListener(v -> {
//            loadFragment(new TaskOverviewFragment());
//        });
//        img_notification.setOnClickListener(v -> {
//            loadFragment(new NotificationFragment());
//        });
//        holiday_calender.setOnClickListener(v -> {
//            loadFragment(new HoildayCalenderFragment());
//        });
//
//
//
//        // ✅ User data
//        SharedPreferences prefs = getSharedPreferences("APP_PREF", MODE_PRIVATE);
//        String name = prefs.getString("name", "User");
//        String role = prefs.getString("role", "");
//
//        username.setText("Welcome, " + name);
//        txtrole.setText(role.toUpperCase());
//
//        // ✅ Load DEFAULT fragment (ONLY ONCE)
//        loadFragment(new DashboardFragment());
//        setActiveTab(navHome);
//
//        // ✅ Bottom Nav Clicks
//        navHome.setOnClickListener(v -> {
//            loadFragment(new DashboardFragment());
//            setActiveTab(navHome);
//        });
//
//        navAttendance.setOnClickListener(v -> {
//            loadFragment(new MyAttendanceFragment());
//            setActiveTab(navAttendance);
//        });
//
//        navLeave.setOnClickListener(v -> {
//            loadFragment(new MyLeaveFragment()); // if exists
//            setActiveTab(navLeave);
//        });
//
//        navReports.setOnClickListener(v -> {
//            loadFragment(new MyWorkReportFragment());
//            setActiveTab(navReports);
//        });
//
//        navAssigned.setOnClickListener(v -> {
//            loadFragment(new MyAssignedWorkFragment());
//            setActiveTab(navAssigned);
//        });
//
//        imgProfile.setOnClickListener(this::showProfileMenu);
//    }
//
//
//    private void setActiveTab(LinearLayout activeTab) {
//
//        navHome.setBackground(null);
//        navAttendance.setBackground(null);
//        navLeave.setBackground(null);
//        navReports.setBackground(null);
//        navAssigned.setBackground(null);
//
////        activeTab.setBackgroundResource(R.drawable.bg_bottom_nav_selected);
//    }
//
//
//
//    private void openMyWorkReportFragment() {
//
//        SharedPreferences prefs =
//                getSharedPreferences("APP_PREF", MODE_PRIVATE);
//
//        String token = prefs.getString("token", "");
//
//        Bundle bundle = new Bundle();
//        bundle.putString("token", token);
//
//        MyWorkReportFragment fragment = new MyWorkReportFragment();
//        fragment.setArguments(bundle);
//
//        getSupportFragmentManager()
//                .beginTransaction()
//                .replace(R.id.fragment_container, fragment)
//                .addToBackStack(null)
//                .commit();
//    }
//
//
//    private void showProfileMenu(View view) {
//        PopupMenu popupMenu = new PopupMenu(this, view);
//        popupMenu.getMenuInflater().inflate(R.menu.profile_menu, popupMenu.getMenu());
//
//        popupMenu.setOnMenuItemClickListener(item -> {
//
////            if (item.getItemId() == R.id.menu_edit_profile) {
////                startActivity(new Intent(this, EditProfileActivity.class));
////                return true;
////            }
//
//            if (item.getItemId() == R.id.menu_edit_profile) {
//                startActivity(new Intent(this, MyProfilePageActivity.class));
//                return true;
//            }
//
//            if (item.getItemId() == R.id.menu_logout) {
//                logout();
//                return true;
//            }
//
//            return false;
//        });
//
//        popupMenu.show();
//    }
//
//    private void logout() {
//        // ✅ Clear session
//        getSharedPreferences("APP_PREF", MODE_PRIVATE)
//                .edit()
//                .clear()
//                .apply();
//
//        Intent intent = new Intent(HomeActivity.this, MainActivity.class);
//        intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
//        startActivity(intent);
//        finish();
//    }
//    private void loadFragment(Fragment fragment) {
//
//    SharedPreferences prefs = getSharedPreferences("APP_PREF", MODE_PRIVATE);
//    String token = prefs.getString("token", "");
//
//    Bundle bundle = new Bundle();
//    bundle.putString("token", token);
//    fragment.setArguments(bundle);
//
//    // ✅ Show header ONLY for Dashboard
//    if (fragment instanceof DashboardFragment) {
//        topHeader.setVisibility(View.VISIBLE);
//    } else {
//        topHeader.setVisibility(View.GONE);
//    }
//
//    getSupportFragmentManager()
//            .beginTransaction()
//            .replace(R.id.fragment_container, fragment)
//            .commit();
//}
//
//
//}
//
