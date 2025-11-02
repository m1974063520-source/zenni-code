package com.zenni.entity;

import org.springframework.stereotype.Component;

@Component
public class AgainData {
    private String seconds_difference;
    private String pairpos;

    public String getSeconds_difference() {
        return seconds_difference;
    }

    public void setSeconds_difference(String seconds_difference) {
        this.seconds_difference = seconds_difference;
    }

    public String getPairpos() {
        return pairpos;
    }

    public void setPairpos(String pairpos) {
        this.pairpos = pairpos;
    }
}
