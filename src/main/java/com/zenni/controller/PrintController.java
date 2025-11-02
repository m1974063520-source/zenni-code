package com.zenni.controller;

import com.zenni.common.ResBody;
import com.zenni.entity.PrintData;
import com.zenni.service.impl.CmfOrdersServiceImpl;
import com.zenni.service.impl.timeiMPL;
import com.zenni.utils.printLabel;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.Collections;
import java.util.LinkedList;
import java.util.List;

import static com.zenni.service.impl.CmfOrdersServiceImpl.logger;

@RestController
@RequestMapping("/pairing")
public class PrintController {
    @Autowired
    private CmfOrdersServiceImpl cmf;
    @Autowired
    private timeiMPL timeins;
    @Autowired
    private ResBody res;

    public printLabel pl = new printLabel();
    private static final int MAX_ITEMS = 20;
    private final List<String> recentStrings = Collections.synchronizedList(new LinkedList<>());
   // private final List<String> recentStrings = Collections.synchronizedList(new LinkedList<>());
    private final SimpMessagingTemplate messagingTemplate;
    @Autowired
    public PrintController(SimpMessagingTemplate messagingTemplate) {

        this.messagingTemplate = messagingTemplate;
    }

    @PostMapping ("/printlabel")
        public ResBody printlabel(@RequestBody PrintData data){

        logger.info("["+ LocalDateTime.now()+"]--ordernum=========="+data.getOrderId());
        String ordernum = data.getOrderId();
        String printername = data.getPrinterIp()+":9100";
        ResBody message=null;
        try{
             message = cmf.print(ordernum,printername,pl,data.getPrinterIp());
       // messagingTemplate.convertAndSend("/topic/strings", message);

        }catch (Exception e){
            res.setMessage("fail");
            res.setStatus(200);
            message=res;
            logger.info("["+ LocalDateTime.now()+"]--"+e.getMessage());
        }
        return message;
    }
    @GetMapping("/timetest")
    public void printlabeltest(){
        timeins.test();
    }

}
