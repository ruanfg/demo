package com.example.refresh;

import com.alibaba.cloud.nacos.annotation.NacosConfigListener;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

@Slf4j
@Component
public class NacosRefreshService {

    @NacosConfigListener(dataId = "application.yaml", group = "nacos", key = "task.cleanTask.cron")
    public void onChange(String cron) {
        System.out.println("receiveRateConfig2:" + cron);
    }
}
