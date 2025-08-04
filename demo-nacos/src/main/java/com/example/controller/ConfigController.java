package com.example.controller;

import com.alibaba.cloud.nacos.annotation.NacosConfig;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.stream.Collectors;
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

    public static void main(String[] args) {
        Object a = "null";
        List<String> strings = Optional.ofNullable(a)
                .map(v -> Arrays.stream(Objects.toString(v).split(",")).filter(s -> !s.isEmpty())
                        .collect(Collectors.toList())).orElse(new ArrayList<>());
        System.out.println(strings);
        List<String> users = Arrays.stream(String.valueOf(a).split(","))
                .filter(s -> !s.isEmpty()).collect(Collectors.toList());
        System.out.println(users);
    }
}
