package com.unimus.apitodoo;

import com.google.gson.annotations.SerializedName;
import java.util.List;

public class TodoResponse {

    @SerializedName("status")
    private boolean status;

    @SerializedName("data")
    private List<Todo> data;

    // Method ini PENTING agar bisa dipanggil dengan .isStatus() di MainActivity
    public boolean isStatus() {
        return status;
    }

    public List<Todo> getData() {
        return data;
    }
}
