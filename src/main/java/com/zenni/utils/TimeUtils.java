package com.zenni.utils;

import org.springframework.stereotype.Component;

import java.sql.Timestamp;
import java.text.SimpleDateFormat;
import java.time.*;
import java.time.format.DateTimeFormatter;
import java.util.Calendar;
import java.util.TimeZone;

@Component
public class TimeUtils {

    // 方法1: 使用现代API生成美东时间
    public static String getNewYorkTimeAsString() {
        ZonedDateTime nyTime = ZonedDateTime.now(ZoneId.of("America/New_York"));
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
        return nyTime.format(formatter);
    }

    // 方法2: 使用Calendar（兼容旧代码）
    public static String getNewYorkTimeLegacy() {
        Calendar calendar = Calendar.getInstance(TimeZone.getTimeZone("America/New_York"));
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        sdf.setTimeZone(TimeZone.getTimeZone("America/New_York"));
        return sdf.format(calendar.getTime());
    }

    // 方法3: 直接生成带时区信息的时间戳
    public static Timestamp getNewYorkTimestamp() {
        ZonedDateTime nyTime = ZonedDateTime.now(ZoneId.of("America/New_York"));
        return Timestamp.valueOf(nyTime.toLocalDateTime());
    }
}