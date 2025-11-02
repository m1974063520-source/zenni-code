package com.zenni.dao;

import com.zenni.entity.AgainData;
import com.zenni.entity.CmfLabelPrint;
import com.zenni.entity.CmfOrders;
import com.zenni.entity.FocoUser;
import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import javax.annotation.Resource;
import java.time.LocalDateTime;
import java.util.ArrayList;

import static com.zenni.service.impl.CmfOrdersServiceImpl.logger;

@Repository
public class CmfOrdersDao {
    @Resource
    private JdbcTemplate jdbctemplate;
    public CmfOrders SelectInfo(String str){

        CmfOrders c = null;
        String sql="select id,invoice_id,peidui,shipping_type,invoice_nub,cusinvoice,frame,country,mark1,note4,note3,invoice,state,lens_type,lens_ar,sstate,lens_tint,R_SPH,R_CYL,R_AIS,L_SPH,L_CYL,L_AIS from cmf_orders where "+str+ " order by invoice_id ";
        logger.info("["+LocalDateTime.now()+"]--"+sql);
        System.out.println(sql);
        try{
        c=(CmfOrders) jdbctemplate.queryForObject(sql,new BeanPropertyRowMapper<>(CmfOrders.class));
        }catch(EmptyResultDataAccessException e){
            c=null;
            logger.info("未找到对应的 CmfOrders 记录");
        }
        return c;

    }
    public int GetNum(String cusinvoice,String shippingtype){
        Integer i = null;
        String sql="select count(*) as num FROM  cmf_orders where cusinvoice='" + cusinvoice
                + "' and state!=4 and state!=2 and mark1!=110 and mark1!=120 and  shipping_type='"+ shippingtype + "'";
        System.out.println(sql);
        logger.info("["+LocalDateTime.now()+"]--"+sql);
        i = jdbctemplate.queryForObject(sql, Integer.class);
         return i;
    }
    public ArrayList<CmfLabelPrint> PrintInfo(String recStr){
        ArrayList<CmfLabelPrint> arr=null;
        String sql = "select * from cmf_label_print where scanins='" + recStr + "'";
        logger.info("["+LocalDateTime.now()+"]--"+sql);
        System.out.println(sql);
        arr= (ArrayList<CmfLabelPrint>) jdbctemplate.query(sql,new BeanPropertyRowMapper<>(CmfLabelPrint.class));
        return arr;
    }
    @Transactional(propagation = Propagation.MANDATORY)
    public void UpdateAllOrder(String date,String cusinvoice){
        String sql="update cmf_orders set mark1=100,change_date='" + date
                + "',ispair=1, where cusinvoice='" + cusinvoice
                + "' and state!=2 and state!=4";
        logger.info("["+LocalDateTime.now()+"]--"+sql);
        System.out.println(sql);
        jdbctemplate.update(sql);
    }
    @Transactional(propagation = Propagation.MANDATORY)
    public void UpdateCurrentOrder(String date,long ID){
        String sql = "update cmf_orders set mark1=100,change_date='" + date
                + "',ispair=1 where id='" + ID
                + "' and state!=2 and state!=4";
        logger.info("["+LocalDateTime.now()+"]--"+sql);
        jdbctemplate.update(sql);
    }
    @Transactional(propagation = Propagation.MANDATORY)
    public  void InsHistory(long ID,String format,String usercode){
     String sql="insert into cmf_status_history(orderid,statusdate,statuscode,usercode)values("
        + ID + ",'" + format + "',"+"100" +",'"+usercode+"')";
        logger.info("["+LocalDateTime.now()+"]--"+sql);
        System.out.println(sql);
        jdbctemplate.execute(sql);
    }
    @Transactional(propagation = Propagation.MANDATORY)
    public  void InsShipping(String recStr,String data1,String data2,String user,String format,String userid){
        String sql = "insert into cmf_us_shipping(idn,date1,date2,c_user,c_time,userid,lms_status_id)values('"
                + recStr + "','" + data1 + "','" + data2 + "','"+user+"','" + format+"','"+userid+"',8)";
        logger.info("["+LocalDateTime.now()+"]--"+sql);
        System.out.println(sql);
        jdbctemplate.execute(sql);
    }

    public  String slBoxid(String invoice){
        String sql_pd01 = "select boxid from cmf_peidui_box where invoice='" + invoice.trim()
                + "' UNION select boxid from cmf_peidui_full where invoice='" + invoice.trim() + "' limit 1";
        logger.info("["+LocalDateTime.now()+"]--"+sql_pd01);
        String s="";
        try{
         s = jdbctemplate.queryForObject(sql_pd01, String.class);
        }catch (EmptyResultDataAccessException e) {
            // 没有找到记录的处理
         s="";
        }
        return s;
    }

    public  String slsmBoxid(){
        String sql_pd01 = "select boxid from cmf_peidui_box where invoice='0' AND cusinv='0' and size='small' ORDER BY SUBSTRING(boxid,1,1) ASC,CAST(SUBSTRING(boxid,2)AS UNSIGNED) ASC  limit 1";
        logger.info("["+LocalDateTime.now()+"]--"+sql_pd01);
        String s="";
        try{
         s = jdbctemplate.queryForObject(sql_pd01, String.class);
        }catch (EmptyResultDataAccessException e) {
            // 没有找到记录的处理
            s="";
        }
        return s;
    }

    public  String slmeBoxid(){
        String sql_pd01 = "select boxid from cmf_peidui_box where invoice='0' AND cusinv='0' and size='medium' ORDER BY SUBSTRING(boxid,1,1) ASC,CAST(SUBSTRING(boxid,2)AS UNSIGNED) ASC limit 1";
        logger.info("["+LocalDateTime.now()+"]--"+sql_pd01);
        String s="";
        try{
        s = jdbctemplate.queryForObject(sql_pd01, String.class);
        }catch (EmptyResultDataAccessException e) {
            // 没有找到记录的处理
            s="";
        }
        return s;
    }

    public  String slLaBoxid(){
        String sql_pd01 = "select boxid from cmf_peidui_box where invoice='0' AND cusinv='0' and size='large' ORDER BY SUBSTRING(boxid,1,1) ASC,CAST(SUBSTRING(boxid,2)AS UNSIGNED) ASC limit 1";
        logger.info("["+LocalDateTime.now()+"]--"+sql_pd01);
        String s="";
        try{
        s = jdbctemplate.queryForObject(sql_pd01, String.class);
        }catch (EmptyResultDataAccessException e) {
            // 没有找到记录的处理
            s="";
        }
        return s;
    }
    @Transactional(propagation = Propagation.MANDATORY)
    public void Up4Pair(String invoice,String cusinvoice,String pos1_b){
        String sql_pd01 = "update cmf_peidui_box set invoice='" + invoice.trim() + "',cusinv='" + cusinvoice.trim() + "',istype=2 where boxid='" + pos1_b + "'";
        logger.info("["+LocalDateTime.now()+"]--"+sql_pd01);
        System.out.println(sql_pd01);
        jdbctemplate.update(sql_pd01);
    }
    @Transactional(propagation = Propagation.MANDATORY)
    public void Up5Pair(String invoice,String cusinvoice,String pos1_b){
        String sql_pd01 = "update cmf_peidui_box set invoice='" + invoice.trim() + "',cusinv='" + cusinvoice.trim() + "',istype=1 where boxid='" + pos1_b + "'";
        logger.info("["+LocalDateTime.now()+"]--"+sql_pd01);
        System.out.println(sql_pd01);
        jdbctemplate.update(sql_pd01);
    }


    @Transactional(propagation = Propagation.MANDATORY)
    public void Ins4Orders(String invoice,String cusinvoice,String pos1_b){
        String sql_pd01 = "insert into cmf_peidui_full(invoice,cusinv,istype,boxid)values('" +  invoice.trim() + "','" + cusinvoice.trim() + "',2,'" + pos1_b + "') ";
        logger.info("["+LocalDateTime.now()+"]--"+sql_pd01);
        System.out.println(sql_pd01);
        jdbctemplate.update(sql_pd01);
    }
    @Transactional(propagation = Propagation.MANDATORY)
    public void Ins5Orders(String invoice,String cusinvoice,String pos1_b){
        String sql_pd01 = "insert into cmf_peidui_full(invoice,cusinv,istype,boxid)values('" +  invoice.trim() + "','" + cusinvoice.trim() + "',1,'" + pos1_b + "') ";
        logger.info("["+LocalDateTime.now()+"]--"+sql_pd01);
        System.out.println(sql_pd01);
        jdbctemplate.update(sql_pd01);
    }
    @Transactional(propagation = Propagation.MANDATORY)
    public void Up4Ordes(String invoice,String ck_inv,String pos1_b){
        String sql_pd01 = "update cmf_orders set peidui='" + pos1_b + "',pairpos='"+pos1_b+"' where invoice='" + invoice.trim()+ "' and left(invoice,1)='" + ck_inv + "' and shipping_type=2 ";
        logger.info("["+LocalDateTime.now()+"]--"+sql_pd01);
        System.out.println(sql_pd01);
        jdbctemplate.update(sql_pd01);
    }
    @Transactional(propagation = Propagation.MANDATORY)
    public void Up5Ordes(String cusinvoice,String ck_inv,String pos1_b){
        String sql_pd01 = "update cmf_orders set peidui='" + pos1_b + "',pairpos='"+pos1_b+"' where cusinvoice='" + cusinvoice.trim() + "' and left(invoice,1)='" + ck_inv + "' and shipping_type=1";
        logger.info("["+LocalDateTime.now()+"]--"+sql_pd01);
        System.out.println(sql_pd01);
        jdbctemplate.update(sql_pd01);
    }


    public AgainData selectAgin(String content){
        AgainData c = null;
        String sql_pd01 = "SELECT TIMESTAMPDIFF(SECOND, change_date, NOW()) AS seconds_difference,pairpos FROM cmf_orders where "+ content + " order by invoice_id";
        logger.info("["+LocalDateTime.now()+"]--"+sql_pd01);
        System.out.println(sql_pd01);
        try{
        c=(AgainData) jdbctemplate.queryForObject(sql_pd01,new BeanPropertyRowMapper<>(AgainData.class));
        }catch(EmptyResultDataAccessException e){
         c=null;
         logger.info("未找到对应的 AgainData 记录，content: " + content);
        }
        return c;
    }

    public FocoUser GetFocoUser(String printerip){
        FocoUser c = null;
        String sql_pd01 = "select * from cmf_foco_user_config where printer_ip='"+printerip+"'";
        logger.info("["+LocalDateTime.now()+"]--"+sql_pd01);
        try{
        c=(FocoUser) jdbctemplate.queryForObject(sql_pd01,new BeanPropertyRowMapper<>(FocoUser.class));
        }catch(EmptyResultDataAccessException e){
            c=null;
            // 查询结果为空时，c 保持为 null
            logger.info("未找到对应的 FocoUser 记录，printerip: " + printerip);
        }
        return c;
    }


}
