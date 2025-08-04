package com.example.refresh;

import com.alibaba.nacos.api.config.annotation.NacosConfigListener;
import java.util.Properties;
import org.springframework.stereotype.Component;

@Component
public class NacosRefreshServiceV2 {
    @NacosConfigListener(dataId = "application.yaml")
    public void onChange(Properties properties) {
        System.out.println("receiveRateConfig2:" + properties);
    }
}
