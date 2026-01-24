package com.tpipay.hrportal;

import android.app.DownloadManager;

import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.Field;
import retrofit2.http.FormUrlEncoded;
import retrofit2.http.GET;
import retrofit2.http.Header;
import retrofit2.http.POST;
import retrofit2.http.PUT;
import retrofit2.http.Path;
import retrofit2.http.Query;

public interface ApiService {

    @FormUrlEncoded
    @POST("login")
    Call<LoginResponse> login(
            @Field("email") String email,
            @Field("password") String password
    );

    @GET("staff/my-attendance")
    Call<AttendanceResponse> getMyAttendance(
            @Header("Authorization") String token,
            @Query("month") int month,
            @Query("year") int year
    );

    @GET("staff/profile")
    Call<ProfileResponse> getProfile(
            @Header("Authorization") String token
    );
    @FormUrlEncoded
    @POST("staff/update-profile")
    Call<UpdateProfileResponse> updateProfile(
            @Header("Authorization") String token,

            @Field("email") String email,
            @Field("mobile") String mobile,
            @Field("name") String name,
            @Field("designation") String designation,
            @Field("dob") String dob,
            @Field("paddress") String paddress,
            @Field("caddress") String caddress,
            @Field("current_password") String currentPassword,
            @Field("new_password") String newPassword,
            @Field("confirm_password") String confirmPassword
    );

    @GET("my-reports")
    Call<MyWorkReportResponse> getMyReports(
            @Header("Authorization") String token
    );

    @GET("my-assigned-work")
    Call<AssignedWorkResponse> getMyAssignedWork(
            @Header("Authorization") String token
    );

    @PUT("assigned-work/{id}")
    @FormUrlEncoded
    Call<UpdateWorkResponse> updateAssignedWork(
            @Header("Authorization") String token,
            @Path("id") int workId,
            @Field("status") String status,
            @Field("notes") String notes
    );

    @FormUrlEncoded
    @POST("work-reports")
    Call<WorkReportResponse> submitWorkReport(
            @Header("Authorization") String token,
            @Field("project_name") String projectName,
            @Field("tasks_done") String tasksDone,
            @Field("issues") String issues,
            @Field("next_plan") String nextPlan
    );

    @POST("leave-requests")
    Call<LeaveResponse> submitLeave(
            @Header("Authorization") String token,
            @Header("Accept") String accept,
            @Body LeaveRequestBody body
    );

    @GET("get-leave-requests")
    Call<LeaveListResponse> getLeaveRequests(
            @Header("Authorization") String token,
            @Query("from_date") String fromDate,
            @Query("to_date") String toDate
    );

    @GET("staff/holidays")
    Call<HolidayResponse> getHolidays(
            @Header("Authorization") String token,
            @Query("year") String year,
            @Query("type") String type
    );

    @GET("birthdays/current-month")
    Call<BirthdayResponse> getCurrentMonthBirthdays(
            @Header("Authorization") String token
    );

    @POST("change-password")
    Call<CommonResponse> changePassword(
            @Header("Authorization") String token,
            @Body ChangePasswordRequest request
    );
}

