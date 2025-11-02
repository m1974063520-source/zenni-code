package com.zenni.entity;


import org.springframework.stereotype.Component;

@Component
public class FocoUser {
    private int id;
    private String foco_ip;
    private String printer_ip;
    private String lms_userid;
    private String user_name;
    private String oms_userid;

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getFoco_ip() {
        return foco_ip;
    }

    public void setFoco_ip(String foco_ip) {
        this.foco_ip = foco_ip;
    }

    public String getPrinter_ip() {
        return printer_ip;
    }

    public void setPrinter_ip(String printer_ip) {
        this.printer_ip = printer_ip;
    }

    public String getLms_userid() {
        return lms_userid;
    }

    public void setLms_userid(String lms_userid) {
        this.lms_userid = lms_userid;
    }

    public String getUser_name() {
        return user_name;
    }

    public void setUser_name(String user_name) {
        this.user_name = user_name;
    }

    public String getOms_userid() {
        return oms_userid;
    }

    public void setOms_userid(String oms_userid) {
        this.oms_userid = oms_userid;
    }
}
