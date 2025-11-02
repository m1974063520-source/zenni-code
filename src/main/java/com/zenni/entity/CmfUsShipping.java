package com.zenni.entity;

import lombok.Data;
import lombok.Getter;
import lombok.Setter;
import org.springframework.stereotype.Component;

import java.sql.Timestamp;


@Component
public class CmfUsShipping {
  private String idn;
  private String date1;
  private String date2;
  private long ostate;
  private String cUser;
  private java.sql.Timestamp cTime;
  private String userid;

  public String getIdn() {
    return idn;
  }

  public void setIdn(String idn) {
    this.idn = idn;
  }

  public String getDate1() {
    return date1;
  }

  public void setDate1(String date1) {
    this.date1 = date1;
  }

  public String getDate2() {
    return date2;
  }

  public void setDate2(String date2) {
    this.date2 = date2;
  }

  public long getOstate() {
    return ostate;
  }

  public void setOstate(long ostate) {
    this.ostate = ostate;
  }

  public String getcUser() {
    return cUser;
  }

  public void setcUser(String cUser) {
    this.cUser = cUser;
  }

  public Timestamp getcTime() {
    return cTime;
  }

  public void setcTime(Timestamp cTime) {
    this.cTime = cTime;
  }

  public String getUserid() {
    return userid;
  }

  public void setUserid(String userid) {
    this.userid = userid;
  }
}
