package com.dit.Dto;

import java.util.List;

public class Request {
    private String username;
    private String text;
    private int delay;
    private Long timeout;
    private List<Request> requests;

    public Request() {
    }

    public Request(String username, String text, int delay, Long timeout) {
        this.username = username;
        this.text = text;
        this.delay = delay;
        this.timeout = timeout;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getText() {
        return text;
    }

    public void setText(String text) {
        this.text = text;
    }

    public int getDelay() {
        return delay;
    }

    public void setDelay(int delay) {
        this.delay = delay;
    }

    public Long getTimeout() {
        return timeout;
    }

    public void setTimeout(Long timeout) {
        this.timeout = timeout;
    }

    public List<Request> getRequests() {
        return requests;
    }

    public void setRequests(List<Request> requests) {
        this.requests = requests;
    }
}
