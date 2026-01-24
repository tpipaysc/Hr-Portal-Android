package com.tpipay.hrportal;

import android.util.Log;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;

import java.util.ArrayList;
import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;
public class DashboardAttendanceRepository {

    private final ApiService apiService;

    private final MutableLiveData<List<AttendanceDayModel>> listLiveData =
            new MutableLiveData<>();

    private final MutableLiveData<Summary> summaryLiveData =
            new MutableLiveData<>();

    public DashboardAttendanceRepository() {
        apiService = RetrofitClient.getApiService();
    }

    public LiveData<List<AttendanceDayModel>> getAttendanceList() {
        return listLiveData;
    }

    public LiveData<Summary> getSummary() {
        return summaryLiveData;
    }

    public void fetchLast7Days(String token) {

        apiService.getMyAttendance(
                "Bearer " + token, 1, 2026
        ).enqueue(new Callback<AttendanceResponse>() {

            @Override
            public void onResponse(Call<AttendanceResponse> call,
                                   Response<AttendanceResponse> response) {

                if (response.isSuccessful() && response.body() != null) {

                    // ✅ CORRECT TYPE
                    summaryLiveData.setValue(response.body().getSummary());

                    List<AttendanceDayModel> list = new ArrayList<>();

                    for (AttendanceItem item : response.body().getData()) {
                        list.add(new AttendanceDayModel(
                                item.getAttendance_date(),
                                item.getStatus(),
                                item.getIn_time(),
                                item.getOut_time()
                        ));
                    }

                    listLiveData.setValue(list);
                }
            }

            @Override
            public void onFailure(Call<AttendanceResponse> call, Throwable t) {
                listLiveData.setValue(new ArrayList<>());
            }
        });
    }



}


//public class DashboardAttendanceRepository {
//
//    private ApiService apiService;
//    private static final String TAG = "DashboardAttendanceRepository";
//
//
//    private final MutableLiveData<List<AttendanceDayModel>> liveData =
//            new MutableLiveData<>();
//
//    public DashboardAttendanceRepository() {
//        apiService = RetrofitClient.getApiService();
//    }
//
//    public LiveData<List<AttendanceDayModel>> fetchLast7Days(String token) {
//
//        apiService.getMyAttendance(
//                "Bearer " + token, 1, 2026
//        ).enqueue(new Callback<AttendanceResponse>() {
//
//            @Override
//            public void onResponse(Call<AttendanceResponse> call,
//                                   Response<AttendanceResponse> response) {
//
//                if (response.isSuccessful() && response.body() != null) {
//
//                    List<AttendanceDayModel> list = new ArrayList<>();
//
//                    for (AttendanceItem item : response.body().getData()) {
//
//                        list.add(new AttendanceDayModel(
//                                item.getAttendance_date(),
//                                item.getStatus(),
//                                item.getIn_time(),
//                                item.getOut_time()
//                        ));
//                        Log.d(TAG, "Response Code: " + response.code());
//
//                    }
//
//                    liveData.setValue(list);
//                } else {
//                    liveData.setValue(new ArrayList<>());
//                }
//            }
//
//            @Override
//            public void onFailure(Call<AttendanceResponse> call, Throwable t) {
//                liveData.setValue(new ArrayList<>());
//            }
//        });
//
//        return liveData;
//    }
//}
