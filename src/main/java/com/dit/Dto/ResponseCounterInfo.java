package com.dit.Dto;

public class ResponseCounterInfo {
    private int delay;
    private Long count;

    public ResponseCounterInfo(int delay, Long count) {
        this.delay = delay;
        this.count = count;
    }

    public int getDelay() {
        return delay;
    }

    public void setDelay(int delay) {
        this.delay = delay;
    }

    public Long getCount() {
        return count;
    }

    public void setCount(Long count) {
        this.count = count;
    }
}
