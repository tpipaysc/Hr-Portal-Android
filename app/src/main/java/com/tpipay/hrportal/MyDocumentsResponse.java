package com.tpipay.hrportal;


import com.google.gson.annotations.SerializedName;
import java.util.List;

public class MyDocumentsResponse {

    @SerializedName("success")
    public boolean success;

    @SerializedName("documents")
    public List<DocumentItem> documents;
}

