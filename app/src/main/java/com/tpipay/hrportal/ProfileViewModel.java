package com.tpipay.hrportal;


import androidx.lifecycle.LiveData;
import androidx.lifecycle.ViewModel;

public class ProfileViewModel extends ViewModel {

    private ProfileRepository repository;

    public ProfileViewModel() {
        repository = new ProfileRepository();
    }

    public LiveData<ProfileResponse> fetchProfile(String token) {
        return repository.getProfile(token);

    }
    public LiveData<UpdateProfileResponse> updateProfile(
            String token,
            String email,
            String mobile,
            String name,
            String designation,
            String dob,
            String paddress,
            String caddress,
            String currentPassword,
            String newPassword,
            String confirmPassword
    ) {
        return repository.updateProfile(
                token,
                email,
                mobile,
                name,
                designation,
                dob,
                paddress,
                caddress,
                currentPassword,
                newPassword,
                confirmPassword
        );
    }


}

