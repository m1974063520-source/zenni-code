package com.zenni.service;


import com.zenni.common.ResBody;
import com.zenni.utils.printLabel;

import java.net.URISyntaxException;
import java.net.UnknownHostException;
import java.sql.SQLException;

/**
* @author Lenovo
* @description 针对表【cmf_orders(订单信息表)】的数据库操作Service
* @createDate 2025-05-27 16:26:10
*/

public interface CmfOrdersService {
     ResBody print(String order, String printername, printLabel pl, String ip) throws URISyntaxException, UnknownHostException, SQLException;

}
