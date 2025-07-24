//package com.example.refresh;
//
//import com.alibaba.cloud.nacos.annotation.NacosConfigListener;
//import com.example.jobs.SampleJob;
//import com.example.utils.QuartzManager;
//import lombok.RequiredArgsConstructor;
//import lombok.extern.slf4j.Slf4j;
//import org.springframework.stereotype.Component;
//
//@Slf4j
//@Component
//@RequiredArgsConstructor
//public class NacosRefreshService {
//
//    private final QuartzManager quartzManager;
//    private final SampleJob sampleJob;
//
//    @NacosConfigListener(dataId = "application.yaml", group = "nacos", key = "task.cleanTask.enable")
//    public void onChange(Boolean enable) {
//        if (enable) {
//            quartzManager.addJob(sampleJob.getClass(), sampleJob.getClass().getSimpleName(),
//                    "default", "0/5 * * * * ?");
//        } else {
//            quartzManager.deleteJob(sampleJob.getClass().getSimpleName(), "default");
//        }
//    }
//
//    @NacosConfigListener(dataId = "application.yaml", group = "nacos", key = "task.cleanTask.cron")
//    public void onChange(String cron) {
//        quartzManager.updateJob(sampleJob.getClass().getSimpleName(), "default", cron);
//    }
//}
