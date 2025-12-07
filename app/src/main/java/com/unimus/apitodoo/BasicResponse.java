package com.unimus.apitodoo;

import com.google.gson.annotations.SerializedName;

public class BasicResponse {

    // Gunakan @SerializedName jika nama di JSON berbeda, misal "status_code"
    // Tapi jika sama persis ("status" dan "message"), ini opsional.

    @SerializedName("status")
    private boolean status;

    @SerializedName("message")
    private String message;

    // --- Getter Methods ---

    // Gunakan ini untuk mengambil nilai status
    public boolean isStatus() {
        return status;
    }

    // PERBAIKAN: Tambahkan 'return' di sini
    public String getMessage() {
        return message;
    }

    // --- Setter Methods (Opsional, tapi bagus untuk dimiliki) ---

    public void setStatus(boolean status) {
        this.status = status;
    }

    public void setMessage(String message) {
        this.message = message;
    }
}
