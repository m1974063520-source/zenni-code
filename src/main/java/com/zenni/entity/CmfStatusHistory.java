package com.zenni.entity;

import lombok.Data;
import lombok.Getter;
import lombok.Setter;
import org.springframework.stereotype.Component;

import java.sql.Timestamp;

@Component
public class CmfStatusHistory {
  private long historyid;
  private long orderid;
  private long statuscode;
  private java.sql.Timestamp statusdate;
  private long usercode;
  private long lmsstatus;
  private java.sql.Timestamp instime;

  public long getHistoryid() {
    return historyid;
  }

  public void setHistoryid(long historyid) {
    this.historyid = historyid;
  }

  public long getOrderid() {
    return orderid;
  }

  public void setOrderid(long orderid) {
    this.orderid = orderid;
  }

  public long getStatuscode() {
    return statuscode;
  }

  public void setStatuscode(long statuscode) {
    this.statuscode = statuscode;
  }

  public Timestamp getStatusdate() {
    return statusdate;
  }

  public void setStatusdate(Timestamp statusdate) {
    this.statusdate = statusdate;
  }

  public long getUsercode() {
    return usercode;
  }

  public void setUsercode(long usercode) {
    this.usercode = usercode;
  }

  public long getLmsstatus() {
    return lmsstatus;
  }

  public void setLmsstatus(long lmsstatus) {
    this.lmsstatus = lmsstatus;
  }

  public Timestamp getInstime() {
    return instime;
  }

  public void setInstime(Timestamp instime) {
    this.instime = instime;
  }
}
