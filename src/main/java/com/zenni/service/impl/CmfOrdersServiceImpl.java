package com.zenni.service.impl;


import com.zenni.common.ResBody;
import com.zenni.dao.CmfOrdersDao;
import com.zenni.entity.AgainData;
import com.zenni.entity.CmfLabelPrint;
import com.zenni.entity.CmfOrders;
import com.zenni.entity.FocoUser;
import com.zenni.service.CmfOrdersService;
import com.zenni.utils.HttpClientUtil;
import com.zenni.utils.printLabel;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.transaction.interceptor.TransactionAspectSupport;


import java.net.URISyntaxException;
import java.sql.SQLException;
import java.text.SimpleDateFormat;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.TimeZone;

/**
 * @author Lenovo
 * @description 针对表【cmf_orders(订单信息表)】的数据库操作Service实现
 * @createDate 2025-05-27 16:26:10
 */
@Service
public class CmfOrdersServiceImpl implements CmfOrdersService {
    public static final Logger logger = LoggerFactory.getLogger(CmfOrdersServiceImpl.class);
    @Autowired
    private  CmfOrdersDao cmfOrdersDao;
    @Autowired
    private ResBody res;
    @Autowired
    private HttpClientUtil httpClientUtil;
    private String label="";

    //SimpleDateFormat df = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");

   // df.setTimeZone(TimeZone.getTimeZone("Asia/Shanghai"));
    //java.util.Date now = new java.util.Date();

    //String format = df.format(now);



    String str="";
    private static String pos1_b;
    @Override
    @Transactional(
            rollbackFor = {Exception.class, SQLException.class, RuntimeException.class},
            propagation = org.springframework.transaction.annotation.Propagation.REQUIRED,
            timeout = 30
    )
    public ResBody print(String recStr,String printername,printLabel pl,String printerip) throws URISyntaxException, SQLException {
        label="";
        // 获取当前时间
        Date now = new Date();

        // 创建日历实例并设置为当前时间
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(now);
        // 时间加30秒
        calendar.add(Calendar.SECOND, 30);
        Date newDate = calendar.getTime();

        // 第一个格式：MM,dd,yyyy,HH,mm,ss
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        sdf.setTimeZone(TimeZone.getTimeZone("America/New_York")); // 设置美东时区
        String format = sdf.format(newDate);

        // 第二个格式：MM,dd,yyyy,HH,mm,ss
        SimpleDateFormat sdf2 = new SimpleDateFormat("MM,dd,yyyy,HH,mm,ss");
        sdf2.setTimeZone(TimeZone.getTimeZone("America/New_York")); // 设置美东时区
        String formattedDate = sdf2.format(newDate);

        // 第三个格式：yyyyMMddHHmmss
        SimpleDateFormat sdf3 = new SimpleDateFormat("yyyyMMddHHmmss");
        sdf3.setTimeZone(TimeZone.getTimeZone("America/New_York")); // 设置美东时区
        String formattedDate2 = sdf3.format(newDate);

        int flag = 0;
        long state = 0;
        if (recStr.substring(0, 1).equals("4") && recStr.length() >= 8) {
            if (recStr.length() == 9) {
                str = "invoice='" + recStr + "'";
            } else {
                str = "invoice='" + recStr.substring(0, 9) + "' and invoice_id="
                        + recStr.substring(9, recStr.length()) + "";

            }
        } else if (recStr.substring(0, 1).equals("5") && recStr.length() >= 10) {
            str = "invoice='" + recStr + "'";

        } else if (recStr.substring(0, 1).equals("8") && recStr.length() >= 10) {
            if (recStr.length() == 10) {
                str = "invoice='" + recStr + "'";
            } else {
                str = "invoice='" + recStr.substring(0, 10) + "' and invoice_id="
                        + recStr.substring(10, recStr.length()) + "";
            }

        }
        try{
        if(!"".equals(str)) {
            CmfOrders cmfOrders = cmfOrdersDao.SelectInfo(str);
            FocoUser focoUser = cmfOrdersDao.GetFocoUser(printerip);
            String scanid="";
            String userid="";
            String usercode="";
            if(focoUser==null){
                label = "Please Login!!";
                res.setStatus(200);
                res.setMessage("fail");
            }else{
             scanid = focoUser.getUser_name();
             userid = focoUser.getLms_userid();
             usercode = focoUser.getOms_userid();
            }
            String cusinvoice="";
            String invoice="";
            String shippingtype="";
            long id=0;
            int i = 0;
            long mark1=0;
            if (cmfOrders == null) {
                flag = 1;
            }else{
                 state = cmfOrders.getState();
                 cusinvoice = cmfOrders.getCusinvoice();
                 invoice = cmfOrders.getInvoice();
                 shippingtype = cmfOrders.getShippingType();
                 id = cmfOrders.getId();
                 mark1 = cmfOrders.getMark1();
            }
            if (state == 2) {
                label = recStr + ":cancelled";
                res.setStatus(200);
                res.setMessage("fail");

                System.out.println(recStr + "Has been cancelled");
            } else if (state == 4) {
                label = recStr + ":attachment";
                res.setStatus(200);
                res.setMessage("fail");
                System.out.println(recStr + "Is a attachment");
            }

            if (mark1 == 110) {
                label = recStr + ":Completed!!";
                res.setStatus(200);
                res.setMessage("fail");
                System.out.println(recStr + "Pairing Completed!!");
            } else if (mark1 == 120) {
                label = recStr + ":Shipped!!";
                res.setStatus(200);
                res.setMessage("fail");
                System.out.println(recStr + "Has been Shipped!!");
            } else if(mark1 == 100) {
                logger.info("Again print");
                AgainData againData = cmfOrdersDao.selectAgin(str);
                if(againData!=null){
                String place = againData.getPairpos();
                if (Integer.valueOf(againData.getSeconds_difference()) > 120) {
                    int num = cmfOrdersDao.GetNum(cusinvoice, shippingtype);
                    //大于2min
                    ArrayList<CmfLabelPrint> cmfLabelPrints = cmfOrdersDao.PrintInfo(recStr);
                    int count1 = 0;
                    int count2 = 0;
                    for (CmfLabelPrint label : cmfLabelPrints) {
                        count1++;
                        String p1 = label.getP1();
                        String p2 = label.getP2();
                        String p3 = label.getP3();
                        String p4 = label.getP4();
                        String p5 = label.getP5();
                        String p6 = label.getP6();
                        int p8 = label.getP8();

                        boolean printflag;
                        if (place == null || place.equals("") || place.equals("null")) {
                            printflag = pl.printL(p1, p2, p3, p4, p5, p6, String.valueOf(p8), "1", printername, 1);
                        } else {
                            printflag = pl.printL(p1, p2, p3, p4, p5, p6, String.valueOf(p8), place + "-" + String.valueOf(num),
                                    printername, 1);
                        }
                        if (printflag) {
                            count2++;
                        }

                    }
                    if (count1 == count2) {
                        res.setStatus(200);
                        res.setMessage("success");
                    }

                }else{
                    label="try again in 2 minutes";
                    res.setStatus(200);
                    res.setMessage("Duplicate!!Please try again in 2 minutes");
                }
            }


            }

            if (state != 2 && state != 4 && mark1 != 110 && mark1 != 120 && flag == 0 && mark1 != 100 && label.equals("")) {
                ArrayList<CmfLabelPrint> cmfLabelPrints = cmfOrdersDao.PrintInfo(recStr);
                i = cmfOrdersDao.GetNum(cusinvoice, shippingtype);

                String allocation = "";
                pos1_b = "";
              /*  if (i == 1) {
                    if (invoice.substring(0, 1).equals("4")) {

                        String s = cmfOrdersDao.slBoxid(invoice);
                        if (!(s == null | "".equals(s))) {
                            allocation = s;
                        }

                    } else if (invoice.substring(0, 1).equals("5") | invoice.substring(0, 1).equals("8")
                            | invoice.substring(0, 1).equals("0")) {

                        String s = cmfOrdersDao.slBoxid(cusinvoice);
                        if (!(s == null | "".equals(s))) {
                            allocation = s;
                        }

                    }

                }
                */

                int count1 = 0;
                int count2 = 0;
                for (CmfLabelPrint label : cmfLabelPrints) {
                    count1++;
                    String p1 = label.getP1();
                    String p2 = label.getP2();
                    String p3 = label.getP3();
                    String p4 = label.getP4();
                    String p5 = label.getP5();
                    String p6 = label.getP6();
                    int p7 = label.getP7();
                    int p8 = label.getP8();

                    allocation=AllocationPairing( invoice, cusinvoice,cmfOrdersDao,p7);
                    //if (i > 1) {
                      //  allocation = Allocation(invoice, cusinvoice, i, cmfOrdersDao, p7);
                   // }
                    boolean printflag;
                    if (i == 1) {
                        printflag = pl.printL(p1, p2, p3, p4, p5, p6, String.valueOf(p8), "1", printername, 1);
                    } else {
                        printflag = pl.printL(p1, p2, p3, p4, p5, p6, String.valueOf(p8), allocation + "-" + String.valueOf(i),
                                printername, 1);
                    }
                    if (printflag) {
                        count2++;
                    }

                }
                if (cmfLabelPrints == null || cmfLabelPrints.isEmpty()) {
                    label = recStr + ":Lack data";
                    res.setStatus(200);
                    res.setMessage("fail");

                } else if (count1 == count2) {
                    cmfOrdersDao.UpdateCurrentOrder(format, id);
                    cmfOrdersDao.InsHistory(id, format, usercode);
                    cmfOrdersDao.InsShipping(recStr, formattedDate, formattedDate2,scanid, format, userid);
                    res.setStatus(200);
                    res.setMessage("success");
                } else {
                    label = recStr + ":Print Error!!";
                    res.setStatus(200);
                    res.setMessage("fail");
                    logger.info("打印失败，打印数量不匹配");
                    // 打印失败，抛出异常触发回滚
                    throw new RuntimeException("打印失败，打印数量不匹配");
                }
            }

    }else{
            label=recStr+":Scan Wrong";
            res.setStatus(200);
            res.setMessage("fail");
        }

        if(!"".equals(label)){
            pl.printlErrorMessage(label,printername);

        }

        }catch(Exception e){
            // 记录日志并抛出异常，触发回滚
            logger.error("打印过程中发生异常", e);
            // 手动设置回滚，确保事务回滚
            TransactionAspectSupport.currentTransactionStatus().setRollbackOnly();
            throw e;
        }

        return  res;
    }

    public  String AllocationPairing( String invoice, String cusinvoice,CmfOrdersDao cmfOrdersDao,int p7)
            throws SQLException {

        System.out.println("invoice----" + invoice + "---cusinvoice---" + cusinvoice);

        String pos1_b = "";

        // 4
        String ck_inv = invoice.substring(0, 1);
        // o
        String cus = cusinvoice.substring(0, 1);

        if (Integer.valueOf(ck_inv) == 4) {
            String s = cmfOrdersDao.slBoxid(invoice);
            if(!(s==null||"".equals(s))){
                pos1_b=s;
            }else{
                if(p7==0){
                    String s6=cmfOrdersDao.slLaBoxid();
                    if(!(s6==null||"".equals(s6))){
                        pos1_b=s6;
                    }
                }
                else if(p7==1||p7==2){
                    String s7=cmfOrdersDao.slsmBoxid();
                    if(!(s7==null||"".equals(s7))){
                        pos1_b=s7;
                    }
                }

                if (!("".equals(pos1_b))) {
                    cmfOrdersDao.Up4Pair(invoice,cusinvoice,pos1_b);
                    cmfOrdersDao.Up4Ordes(invoice,ck_inv,pos1_b);
                }
               /* else{
                    pos1_b = "BIG";
                    cmfOrdersDao.Ins4Orders(invoice,cusinvoice,pos1_b);
                    cmfOrdersDao.Up4Ordes(invoice,ck_inv,pos1_b);
                }*/

            }

        } else if (Integer.valueOf(ck_inv) == 5 || Integer.valueOf(ck_inv) == 8) {

            String s = cmfOrdersDao.slBoxid(cusinvoice);
            if(!(s==null||"".equals(s))){
                pos1_b=s;
            }else{
                if(p7==0){
                    String s6=cmfOrdersDao.slLaBoxid();
                    if(!(s6==null||"".equals(s6))){
                        pos1_b=s6;
                    }
                }
                else if(p7==1||p7==2){
                    String s7=cmfOrdersDao.slsmBoxid();
                    if(!(s7==null||"".equals(s7))){
                        pos1_b=s7;
                    }
                }

                if (!("".equals(pos1_b))) {
                    cmfOrdersDao.Up5Pair(cusinvoice,cusinvoice,pos1_b);
                    cmfOrdersDao.Up5Ordes(cusinvoice.trim(),ck_inv,pos1_b);
                }
                /*else{
                    pos1_b = "BIG";
                    cmfOrdersDao.Ins5Orders(cusinvoice,cusinvoice,pos1_b);
                    cmfOrdersDao.Up5Ordes(cusinvoice.trim(),ck_inv,pos1_b);
                }*/
            }
        }

        return pos1_b;

    }
    public  String Allocation( String invoice, String cusinvoice,  int num,CmfOrdersDao cmfOrdersDao,int p7)
            throws SQLException {
        String pos1_b = "";
        // 4
        String ck_inv = invoice.substring(0, 1);
        // o
        String cus = cusinvoice.substring(0, 1);
        if (Integer.valueOf(ck_inv) == 4) {
            String s = cmfOrdersDao.slBoxid(invoice.trim());
            if (!(s == null || "".equals(s))) {
                pos1_b = s;
            } else {
                if (num >= 2 && num <= 4) {
                    String s1 = cmfOrdersDao.slsmBoxid();
                    if (!(s1 == null || "".equals(s1))) {
                        pos1_b = s1;
                    } else {
                        String s2 = cmfOrdersDao.slmeBoxid();
                        if (!(s2 == null || "".equals(s2))) {
                            pos1_b = s2;
                        } else {
                            String s3 = cmfOrdersDao.slLaBoxid();
                            if (!(s3 == null || "".equals(s3))) {
                                pos1_b = s3;
                            }
                        }
                    }
                } else if (num >= 5 && num <= 8) {
                    String s4 = cmfOrdersDao.slmeBoxid();
                    if (!(s4 == null || "".equals(s4))) {
                        pos1_b = s4;
                    } else {
                        String s5 = cmfOrdersDao.slLaBoxid();
                        if (!(s5 == null || "".equals(s5))) {
                            pos1_b = s5;
                        }
                    }
                } else if (num >= 9) {
                    String s6 = cmfOrdersDao.slLaBoxid();
                    if (!(s6 == null || "".equals(s6))) {
                        pos1_b = s6;
                    }
                }


                if (!("".equals(pos1_b))) {
                    cmfOrdersDao.Up4Pair(invoice.trim(), cusinvoice.trim(), pos1_b);
                    cmfOrdersDao.Up4Ordes(invoice.trim(), ck_inv, pos1_b);

                } else {
                    pos1_b = "BIG";
                    cmfOrdersDao.Ins4Orders(invoice.trim(), cusinvoice.trim(), pos1_b);
                    cmfOrdersDao.Up4Ordes(invoice.trim(), ck_inv, pos1_b);

                }


            }
        } else if (Integer.valueOf(ck_inv) == 5 || Integer.valueOf(ck_inv) == 8) {
            String s = cmfOrdersDao.slBoxid(cusinvoice.trim());
            if (!(s == null || "".equals(s))) {
                pos1_b = s;
            }else{
                if(num >= 2 && num <= 4){
                    String s1 = cmfOrdersDao.slsmBoxid();
                    if (!(s1 == null || "".equals(s1))) {
                        pos1_b = s1;
                    } else {
                        String s2 = cmfOrdersDao.slmeBoxid();
                        if (!(s2 == null || "".equals(s2))) {
                            pos1_b = s2;
                        } else {
                            String s3 = cmfOrdersDao.slLaBoxid();
                            if (!(s3 == null || "".equals(s3))) {
                                pos1_b = s3;
                            }
                        }
                    }


                }else if(num >= 5 && num <= 8){
                    String s4 = cmfOrdersDao.slmeBoxid();
                    if (!(s4 == null || "".equals(s4))) {
                        pos1_b = s4;
                    } else {
                        String s5 = cmfOrdersDao.slLaBoxid();
                        if (!(s5 == null || "".equals(s5))) {
                            pos1_b = s5;
                        }
                    }
                }else if(num>=9){
                    String s6 = cmfOrdersDao.slLaBoxid();
                    if (!(s6 == null || "".equals(s6))) {
                        pos1_b = s6;
                    }
                }

                if (!("".equals(pos1_b))) {
                    cmfOrdersDao.Up5Pair(cusinvoice.trim(),cusinvoice.trim(),pos1_b);
                    cmfOrdersDao.Up5Ordes(cusinvoice.trim(),ck_inv,pos1_b);

                } else {
                    pos1_b = "BIG";
                    cmfOrdersDao.Ins5Orders(cusinvoice.trim(),cusinvoice.trim(),pos1_b);
                    cmfOrdersDao.Up5Ordes(cusinvoice.trim(),ck_inv,pos1_b);

                }
            }
        }
        return pos1_b;
    }


}




