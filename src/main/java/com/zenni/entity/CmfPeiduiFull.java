package com.zenni.entity;

import lombok.Data;
import lombok.Getter;
import lombok.Setter;
import org.springframework.stereotype.Component;


@Component
public class CmfPeiduiFull {
  private long id;
  private String boxid;
  private String invoice;
  private String cusinv;
  private long istype;
  private long userid;

  public long getId() {
    return id;
  }

  public void setId(long id) {
    this.id = id;
  }

  public String getBoxid() {
    return boxid;
  }

  public void setBoxid(String boxid) {
    this.boxid = boxid;
  }

  public String getInvoice() {
    return invoice;
  }

  public void setInvoice(String invoice) {
    this.invoice = invoice;
  }

  public String getCusinv() {
    return cusinv;
  }

  public void setCusinv(String cusinv) {
    this.cusinv = cusinv;
  }

  public long getIstype() {
    return istype;
  }

  public void setIstype(long istype) {
    this.istype = istype;
  }

  public long getUserid() {
    return userid;
  }

  public void setUserid(long userid) {
    this.userid = userid;
  }
}
