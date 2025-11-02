package com.zenni.service.impl;

import com.zenni.dao.CmfOrdersDao;
import com.zenni.service.timeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.sql.SQLException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.TimeZone;
import java.util.logging.Logger;

import static com.zenni.service.impl.CmfOrdersServiceImpl.logger;

@Service
public class timeiMPL implements timeService {
    @Autowired
    private CmfOrdersDao cmfOrdersDao;
    @Transactional(
            rollbackFor = {Exception.class, SQLException.class, RuntimeException.class},
            propagation = org.springframework.transaction.annotation.Propagation.REQUIRED,
            timeout = 30
    )
    public void  test(){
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


        cmfOrdersDao.InsShipping("5803195332",formattedDate,formattedDate2,"TEST",format,"11");


    }
}
