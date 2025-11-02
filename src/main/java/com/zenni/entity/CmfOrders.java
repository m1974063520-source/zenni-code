
package com.zenni.entity;

import lombok.Data;
import lombok.Getter;
import lombok.Setter;
import org.springframework.stereotype.Component;

import java.sql.Timestamp;


@Component
public class CmfOrders {

  private long id;
  private long mark1;
  private long mark1Type;
  private String note1;
  private String note2;
  private String note3;
  private String note4;
  private String type1;
  private java.sql.Timestamp orderDate;
  private java.sql.Timestamp csOrderdate;
  private java.sql.Timestamp changeDate;
  private String orderV;
  private long invoiceId;
  private String invoice;
  private long invoiceNub;
  private String frame;
  private String frameColor;
  private String frameM;
  private String frameShape;
  private String frameMark;
  private String framePd;
  private String lensType;
  private long lensAr;
  private long lensTint;
  private String rSph;
  private String rCyl;
  private String rAis;
  private String rAdd;
  private String lSph;
  private String lCyl;
  private String lAis;
  private String lAdd;
  private String country;
  private String frameType;
  private String outCheck;
  private java.sql.Timestamp outDate;
  private long ispair;
  private String pairpos;
  private String sendCo;
  private java.sql.Timestamp sendDate;
  private long state;
  private String note5;
  private long note6;
  private String note7;
  private long ifPrint;
  private String personalized;
  private String imgCode;
  private String imgColor;
  private String it;
  private String itColor;
  private String ot;
  private String otColor;
  private String fontId;
  private long linenumber;
  private long qty;
  private long temp;
  private long gradientGreen;
  private long gradientGray;
  private long gradientAmber;
  private long lms;
  private String ccode;
  private String ccodetype;
  private long isarchived;
  private String prrv;
  private String prrd;
  private String prlv;
  private String prld;
  private String prrv1;
  private String prrd1;
  private String prlv1;
  private String prld1;
  private String propose;
  private String noteposition;
  private String sadd1;
  private String sadd2;
  private String comname;
  private String sstate;
  private String stel;
  private double totalprice;
  private String bcountry;
  private String szip;
  private String scity;
  private String email;
  private String sname;
  private String bagCode;
  private String packageCode;
  private String connetinv;
  private double totalnum;
  private String sfname;
  private String slname;
  private String cusinvoice;
  private long material;
  private long hightech;
  private String jianjin;
  private java.sql.Timestamp svTime;
  private long svRen;
  private double realprice;
  private double originalprice;
  private double avgOriginalprice;
  private String shipprice;
  private String coupon;
  private long classify;
  private String rCrib;
  private String lCrib;
  private String pinfo1;
  private String pinfo2;
  private String pinfo3;
  private String pinfo4;
  private String pinfo5;
  private String pinfo6;
  private String pinfo7;
  private String pinfo8;
  private String pinfo9;
  private String pinfo10;
  private String pinfo11;
  private String pinfo12;
  private String pinfo13;
  private String pinfo14;
  private String pinfo15;
  private String peidui;
  private java.sql.Timestamp remindTime;
  private String shippingType;

  public long getId() {
    return id;
  }

  public void setId(long id) {
    this.id = id;
  }

  public long getMark1() {
    return mark1;
  }

  public void setMark1(long mark1) {
    this.mark1 = mark1;
  }

  public long getMark1Type() {
    return mark1Type;
  }

  public void setMark1Type(long mark1Type) {
    this.mark1Type = mark1Type;
  }

  public String getNote1() {
    return note1;
  }

  public void setNote1(String note1) {
    this.note1 = note1;
  }

  public String getNote2() {
    return note2;
  }

  public void setNote2(String note2) {
    this.note2 = note2;
  }

  public String getNote3() {
    return note3;
  }

  public void setNote3(String note3) {
    this.note3 = note3;
  }

  public String getNote4() {
    return note4;
  }

  public void setNote4(String note4) {
    this.note4 = note4;
  }

  public String getType1() {
    return type1;
  }

  public void setType1(String type1) {
    this.type1 = type1;
  }

  public Timestamp getOrderDate() {
    return orderDate;
  }

  public void setOrderDate(Timestamp orderDate) {
    this.orderDate = orderDate;
  }

  public Timestamp getCsOrderdate() {
    return csOrderdate;
  }

  public void setCsOrderdate(Timestamp csOrderdate) {
    this.csOrderdate = csOrderdate;
  }

  public Timestamp getChangeDate() {
    return changeDate;
  }

  public void setChangeDate(Timestamp changeDate) {
    this.changeDate = changeDate;
  }

  public String getOrderV() {
    return orderV;
  }

  public void setOrderV(String orderV) {
    this.orderV = orderV;
  }

  public long getInvoiceId() {
    return invoiceId;
  }

  public void setInvoiceId(long invoiceId) {
    this.invoiceId = invoiceId;
  }

  public String getInvoice() {
    return invoice;
  }

  public void setInvoice(String invoice) {
    this.invoice = invoice;
  }

  public long getInvoiceNub() {
    return invoiceNub;
  }

  public void setInvoiceNub(long invoiceNub) {
    this.invoiceNub = invoiceNub;
  }

  public String getFrame() {
    return frame;
  }

  public void setFrame(String frame) {
    this.frame = frame;
  }

  public String getFrameColor() {
    return frameColor;
  }

  public void setFrameColor(String frameColor) {
    this.frameColor = frameColor;
  }

  public String getFrameM() {
    return frameM;
  }

  public void setFrameM(String frameM) {
    this.frameM = frameM;
  }

  public String getFrameShape() {
    return frameShape;
  }

  public void setFrameShape(String frameShape) {
    this.frameShape = frameShape;
  }

  public String getFrameMark() {
    return frameMark;
  }

  public void setFrameMark(String frameMark) {
    this.frameMark = frameMark;
  }

  public String getFramePd() {
    return framePd;
  }

  public void setFramePd(String framePd) {
    this.framePd = framePd;
  }

  public String getLensType() {
    return lensType;
  }

  public void setLensType(String lensType) {
    this.lensType = lensType;
  }

  public long getLensAr() {
    return lensAr;
  }

  public void setLensAr(long lensAr) {
    this.lensAr = lensAr;
  }

  public long getLensTint() {
    return lensTint;
  }

  public void setLensTint(long lensTint) {
    this.lensTint = lensTint;
  }

  public String getrSph() {
    return rSph;
  }

  public void setrSph(String rSph) {
    this.rSph = rSph;
  }

  public String getrCyl() {
    return rCyl;
  }

  public void setrCyl(String rCyl) {
    this.rCyl = rCyl;
  }

  public String getrAis() {
    return rAis;
  }

  public void setrAis(String rAis) {
    this.rAis = rAis;
  }

  public String getrAdd() {
    return rAdd;
  }

  public void setrAdd(String rAdd) {
    this.rAdd = rAdd;
  }

  public String getlSph() {
    return lSph;
  }

  public void setlSph(String lSph) {
    this.lSph = lSph;
  }

  public String getlCyl() {
    return lCyl;
  }

  public void setlCyl(String lCyl) {
    this.lCyl = lCyl;
  }

  public String getlAis() {
    return lAis;
  }

  public void setlAis(String lAis) {
    this.lAis = lAis;
  }

  public String getlAdd() {
    return lAdd;
  }

  public void setlAdd(String lAdd) {
    this.lAdd = lAdd;
  }

  public String getCountry() {
    return country;
  }

  public void setCountry(String country) {
    this.country = country;
  }

  public String getFrameType() {
    return frameType;
  }

  public void setFrameType(String frameType) {
    this.frameType = frameType;
  }

  public String getOutCheck() {
    return outCheck;
  }

  public void setOutCheck(String outCheck) {
    this.outCheck = outCheck;
  }

  public Timestamp getOutDate() {
    return outDate;
  }

  public void setOutDate(Timestamp outDate) {
    this.outDate = outDate;
  }

  public long getIspair() {
    return ispair;
  }

  public void setIspair(long ispair) {
    this.ispair = ispair;
  }

  public String getPairpos() {
    return pairpos;
  }

  public void setPairpos(String pairpos) {
    this.pairpos = pairpos;
  }

  public String getSendCo() {
    return sendCo;
  }

  public void setSendCo(String sendCo) {
    this.sendCo = sendCo;
  }

  public Timestamp getSendDate() {
    return sendDate;
  }

  public void setSendDate(Timestamp sendDate) {
    this.sendDate = sendDate;
  }

  public long getState() {
    return state;
  }

  public void setState(long state) {
    this.state = state;
  }

  public String getNote5() {
    return note5;
  }

  public void setNote5(String note5) {
    this.note5 = note5;
  }

  public long getNote6() {
    return note6;
  }

  public void setNote6(long note6) {
    this.note6 = note6;
  }

  public String getNote7() {
    return note7;
  }

  public void setNote7(String note7) {
    this.note7 = note7;
  }

  public long getIfPrint() {
    return ifPrint;
  }

  public void setIfPrint(long ifPrint) {
    this.ifPrint = ifPrint;
  }

  public String getPersonalized() {
    return personalized;
  }

  public void setPersonalized(String personalized) {
    this.personalized = personalized;
  }

  public String getImgCode() {
    return imgCode;
  }

  public void setImgCode(String imgCode) {
    this.imgCode = imgCode;
  }

  public String getImgColor() {
    return imgColor;
  }

  public void setImgColor(String imgColor) {
    this.imgColor = imgColor;
  }

  public String getIt() {
    return it;
  }

  public void setIt(String it) {
    this.it = it;
  }

  public String getItColor() {
    return itColor;
  }

  public void setItColor(String itColor) {
    this.itColor = itColor;
  }

  public String getOt() {
    return ot;
  }

  public void setOt(String ot) {
    this.ot = ot;
  }

  public String getOtColor() {
    return otColor;
  }

  public void setOtColor(String otColor) {
    this.otColor = otColor;
  }

  public String getFontId() {
    return fontId;
  }

  public void setFontId(String fontId) {
    this.fontId = fontId;
  }

  public long getLinenumber() {
    return linenumber;
  }

  public void setLinenumber(long linenumber) {
    this.linenumber = linenumber;
  }

  public long getQty() {
    return qty;
  }

  public void setQty(long qty) {
    this.qty = qty;
  }

  public long getTemp() {
    return temp;
  }

  public void setTemp(long temp) {
    this.temp = temp;
  }

  public long getGradientGreen() {
    return gradientGreen;
  }

  public void setGradientGreen(long gradientGreen) {
    this.gradientGreen = gradientGreen;
  }

  public long getGradientGray() {
    return gradientGray;
  }

  public void setGradientGray(long gradientGray) {
    this.gradientGray = gradientGray;
  }

  public long getGradientAmber() {
    return gradientAmber;
  }

  public void setGradientAmber(long gradientAmber) {
    this.gradientAmber = gradientAmber;
  }

  public long getLms() {
    return lms;
  }

  public void setLms(long lms) {
    this.lms = lms;
  }

  public String getCcode() {
    return ccode;
  }

  public void setCcode(String ccode) {
    this.ccode = ccode;
  }

  public String getCcodetype() {
    return ccodetype;
  }

  public void setCcodetype(String ccodetype) {
    this.ccodetype = ccodetype;
  }

  public long getIsarchived() {
    return isarchived;
  }

  public void setIsarchived(long isarchived) {
    this.isarchived = isarchived;
  }

  public String getPrrv() {
    return prrv;
  }

  public void setPrrv(String prrv) {
    this.prrv = prrv;
  }

  public String getPrrd() {
    return prrd;
  }

  public void setPrrd(String prrd) {
    this.prrd = prrd;
  }

  public String getPrlv() {
    return prlv;
  }

  public void setPrlv(String prlv) {
    this.prlv = prlv;
  }

  public String getPrld() {
    return prld;
  }

  public void setPrld(String prld) {
    this.prld = prld;
  }

  public String getPrrv1() {
    return prrv1;
  }

  public void setPrrv1(String prrv1) {
    this.prrv1 = prrv1;
  }

  public String getPrrd1() {
    return prrd1;
  }

  public void setPrrd1(String prrd1) {
    this.prrd1 = prrd1;
  }

  public String getPrlv1() {
    return prlv1;
  }

  public void setPrlv1(String prlv1) {
    this.prlv1 = prlv1;
  }

  public String getPrld1() {
    return prld1;
  }

  public void setPrld1(String prld1) {
    this.prld1 = prld1;
  }

  public String getPropose() {
    return propose;
  }

  public void setPropose(String propose) {
    this.propose = propose;
  }

  public String getNoteposition() {
    return noteposition;
  }

  public void setNoteposition(String noteposition) {
    this.noteposition = noteposition;
  }

  public String getSadd1() {
    return sadd1;
  }

  public void setSadd1(String sadd1) {
    this.sadd1 = sadd1;
  }

  public String getSadd2() {
    return sadd2;
  }

  public void setSadd2(String sadd2) {
    this.sadd2 = sadd2;
  }

  public String getComname() {
    return comname;
  }

  public void setComname(String comname) {
    this.comname = comname;
  }

  public String getSstate() {
    return sstate;
  }

  public void setSstate(String sstate) {
    this.sstate = sstate;
  }

  public String getStel() {
    return stel;
  }

  public void setStel(String stel) {
    this.stel = stel;
  }

  public double getTotalprice() {
    return totalprice;
  }

  public void setTotalprice(double totalprice) {
    this.totalprice = totalprice;
  }

  public String getBcountry() {
    return bcountry;
  }

  public void setBcountry(String bcountry) {
    this.bcountry = bcountry;
  }

  public String getSzip() {
    return szip;
  }

  public void setSzip(String szip) {
    this.szip = szip;
  }

  public String getScity() {
    return scity;
  }

  public void setScity(String scity) {
    this.scity = scity;
  }

  public String getEmail() {
    return email;
  }

  public void setEmail(String email) {
    this.email = email;
  }

  public String getSname() {
    return sname;
  }

  public void setSname(String sname) {
    this.sname = sname;
  }

  public String getBagCode() {
    return bagCode;
  }

  public void setBagCode(String bagCode) {
    this.bagCode = bagCode;
  }

  public String getPackageCode() {
    return packageCode;
  }

  public void setPackageCode(String packageCode) {
    this.packageCode = packageCode;
  }

  public String getConnetinv() {
    return connetinv;
  }

  public void setConnetinv(String connetinv) {
    this.connetinv = connetinv;
  }

  public double getTotalnum() {
    return totalnum;
  }

  public void setTotalnum(double totalnum) {
    this.totalnum = totalnum;
  }

  public String getSfname() {
    return sfname;
  }

  public void setSfname(String sfname) {
    this.sfname = sfname;
  }

  public String getSlname() {
    return slname;
  }

  public void setSlname(String slname) {
    this.slname = slname;
  }

  public String getCusinvoice() {
    return cusinvoice;
  }

  public void setCusinvoice(String cusinvoice) {
    this.cusinvoice = cusinvoice;
  }

  public long getMaterial() {
    return material;
  }

  public void setMaterial(long material) {
    this.material = material;
  }

  public long getHightech() {
    return hightech;
  }

  public void setHightech(long hightech) {
    this.hightech = hightech;
  }

  public String getJianjin() {
    return jianjin;
  }

  public void setJianjin(String jianjin) {
    this.jianjin = jianjin;
  }

  public Timestamp getSvTime() {
    return svTime;
  }

  public void setSvTime(Timestamp svTime) {
    this.svTime = svTime;
  }

  public long getSvRen() {
    return svRen;
  }

  public void setSvRen(long svRen) {
    this.svRen = svRen;
  }

  public double getRealprice() {
    return realprice;
  }

  public void setRealprice(double realprice) {
    this.realprice = realprice;
  }

  public double getOriginalprice() {
    return originalprice;
  }

  public void setOriginalprice(double originalprice) {
    this.originalprice = originalprice;
  }

  public double getAvgOriginalprice() {
    return avgOriginalprice;
  }

  public void setAvgOriginalprice(double avgOriginalprice) {
    this.avgOriginalprice = avgOriginalprice;
  }

  public String getShipprice() {
    return shipprice;
  }

  public void setShipprice(String shipprice) {
    this.shipprice = shipprice;
  }

  public String getCoupon() {
    return coupon;
  }

  public void setCoupon(String coupon) {
    this.coupon = coupon;
  }

  public long getClassify() {
    return classify;
  }

  public void setClassify(long classify) {
    this.classify = classify;
  }

  public String getrCrib() {
    return rCrib;
  }

  public void setrCrib(String rCrib) {
    this.rCrib = rCrib;
  }

  public String getlCrib() {
    return lCrib;
  }

  public void setlCrib(String lCrib) {
    this.lCrib = lCrib;
  }

  public String getPinfo1() {
    return pinfo1;
  }

  public void setPinfo1(String pinfo1) {
    this.pinfo1 = pinfo1;
  }

  public String getPinfo2() {
    return pinfo2;
  }

  public void setPinfo2(String pinfo2) {
    this.pinfo2 = pinfo2;
  }

  public String getPinfo3() {
    return pinfo3;
  }

  public void setPinfo3(String pinfo3) {
    this.pinfo3 = pinfo3;
  }

  public String getPinfo4() {
    return pinfo4;
  }

  public void setPinfo4(String pinfo4) {
    this.pinfo4 = pinfo4;
  }

  public String getPinfo5() {
    return pinfo5;
  }

  public void setPinfo5(String pinfo5) {
    this.pinfo5 = pinfo5;
  }

  public String getPinfo6() {
    return pinfo6;
  }

  public void setPinfo6(String pinfo6) {
    this.pinfo6 = pinfo6;
  }

  public String getPinfo7() {
    return pinfo7;
  }

  public void setPinfo7(String pinfo7) {
    this.pinfo7 = pinfo7;
  }

  public String getPinfo8() {
    return pinfo8;
  }

  public void setPinfo8(String pinfo8) {
    this.pinfo8 = pinfo8;
  }

  public String getPinfo9() {
    return pinfo9;
  }

  public void setPinfo9(String pinfo9) {
    this.pinfo9 = pinfo9;
  }

  public String getPinfo10() {
    return pinfo10;
  }

  public void setPinfo10(String pinfo10) {
    this.pinfo10 = pinfo10;
  }

  public String getPinfo11() {
    return pinfo11;
  }

  public void setPinfo11(String pinfo11) {
    this.pinfo11 = pinfo11;
  }

  public String getPinfo12() {
    return pinfo12;
  }

  public void setPinfo12(String pinfo12) {
    this.pinfo12 = pinfo12;
  }

  public String getPinfo13() {
    return pinfo13;
  }

  public void setPinfo13(String pinfo13) {
    this.pinfo13 = pinfo13;
  }

  public String getPinfo14() {
    return pinfo14;
  }

  public void setPinfo14(String pinfo14) {
    this.pinfo14 = pinfo14;
  }

  public String getPinfo15() {
    return pinfo15;
  }

  public void setPinfo15(String pinfo15) {
    this.pinfo15 = pinfo15;
  }

  public String getPeidui() {
    return peidui;
  }

  public void setPeidui(String peidui) {
    this.peidui = peidui;
  }

  public Timestamp getRemindTime() {
    return remindTime;
  }

  public void setRemindTime(Timestamp remindTime) {
    this.remindTime = remindTime;
  }

  public String getShippingType() {
    return shippingType;
  }

  public void setShippingType(String shippingType) {
    this.shippingType = shippingType;
  }
}
