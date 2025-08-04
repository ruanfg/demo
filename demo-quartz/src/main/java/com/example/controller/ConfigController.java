package com.example.controller;

import com.alibaba.cloud.nacos.annotation.NacosConfig;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.cloud.context.config.annotation.RefreshScope;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RefreshScope
@RestController
public class ConfigController {

    @Value("${task.clean.cron:#{null}")
    String cron;

    @NacosConfig(dataId = "application.yaml", group = "nacos", key = "task.cleanTask.enable")
    Boolean enable;

    @RequestMapping("/cron")
    public String test() {
        return cron;
    }

    @RequestMapping("/enable")
    public Boolean rate() {
        return enable;
    }
}
