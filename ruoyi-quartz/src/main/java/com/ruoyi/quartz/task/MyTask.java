package com.ruoyi.quartz.task;

import org.springframework.stereotype.Component;

import java.util.Date;

@Component
public class MyTask {
    public void showTime(){
        System.out.println("显示当前时间："+ new Date());
    }
}
