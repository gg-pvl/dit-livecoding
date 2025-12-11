package com.dit.Dto;

import java.util.Map;

public class ResponseDto {
    private String username;
    private Map<String, ResponseCounterInfo> requestMap;


    public ResponseDto() {
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public Map<String, ResponseCounterInfo> getRequestMap() {
        return requestMap;
    }

    public void setRequestMap(Map<String, ResponseCounterInfo> requestMap) {
        this.requestMap = requestMap;
    }

}
