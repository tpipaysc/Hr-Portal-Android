package com.tpipay.hrportal;


import androidx.lifecycle.LiveData;
import androidx.lifecycle.ViewModel;

public class HolidayViewModel extends ViewModel {

    private final HolidayRepository repository = new HolidayRepository();

//    public LiveData<HolidayResponse> getHolidays(
//            String token,
//            String year,
//            String type
//    ) {
//        return repository.getHolidays(token, year, type);
//    }
public LiveData<HolidayResponse> getHolidays(
        String token,
        String year,
        String type
) {
    return repository.getHolidays(token, year, type);
}

}

