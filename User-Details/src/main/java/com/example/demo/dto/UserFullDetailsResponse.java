package com.example.demo.dto;


public class UserFullDetailsResponse {

    private Object user;
    private Object aadhaar;
    private Object pan;
    private Object voter;

    public UserFullDetailsResponse() {
    }

    public UserFullDetailsResponse(
            Object user,
            Object aadhaar,
            Object pan,
            Object voter) {

        this.user = user;
        this.aadhaar = aadhaar;
        this.pan = pan;
        this.voter = voter;
    }

    public Object getUser() {
        return user;
    }

    public void setUser(Object user) {
        this.user = user;
    }

    public Object getAadhaar() {
        return aadhaar;
    }

    public void setAadhaar(Object aadhaar) {
        this.aadhaar = aadhaar;
    }

    public Object getPan() {
        return pan;
    }

    public void setPan(Object pan) {
        this.pan = pan;
    }

    public Object getVoter() {
        return voter;
    }

    public void setVoter(Object voter) {
        this.voter = voter;
    }
}
