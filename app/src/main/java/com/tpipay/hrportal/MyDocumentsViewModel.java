package com.tpipay.hrportal;


import androidx.lifecycle.LiveData;
import androidx.lifecycle.ViewModel;



public class MyDocumentsViewModel extends ViewModel {

    private final DocumentsRepository repository;

    public MyDocumentsViewModel(DocumentsRepository repository) {
        this.repository = repository;
    }

    public LiveData<MyDocumentsResponse> fetchDocuments(String token) {
        return repository.getDocuments(token);
    }
}

