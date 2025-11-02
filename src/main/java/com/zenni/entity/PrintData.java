package com.zenni.entity;

import org.springframework.stereotype.Component;

@Component
public class PrintData {
    private String orderId;
    private String printerIp ;

    public String getOrderId() {
        return orderId;
    }

    public void setOrderId(String orderId) {
        this.orderId = orderId;
    }

    public String getPrinterIp() {
        return printerIp;
    }

    public void setPrinterIp(String printerIp) {
        this.printerIp = printerIp;
    }
}
