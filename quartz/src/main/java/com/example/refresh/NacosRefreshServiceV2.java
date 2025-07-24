//package com.example.refresh;
//
//import com.example.jobs.SampleJob;
//import com.example.utils.QuartzManager;
//import jakarta.annotation.PostConstruct;
//import java.util.Objects;
//import java.util.Optional;
//import lombok.RequiredArgsConstructor;
//import org.springframework.beans.factory.annotation.Value;
//import org.springframework.cloud.context.config.annotation.RefreshScope;
//import org.springframework.cloud.context.scope.refresh.RefreshScopeRefreshedEvent;
//import org.springframework.context.ApplicationListener;
//import org.springframework.lang.NonNull;
//import org.springframework.stereotype.Component;
//
//@Component
//@RefreshScope
//@RequiredArgsConstructor
//public class NacosRefreshServiceV2 implements ApplicationListener<RefreshScopeRefreshedEvent> {
//
//    @Value("${task.clean.cron:#{null}}")
//    private Optional<String> cronOptional;
//    private String oldCron;
//    private final QuartzManager quartzManager;
//
//    @PostConstruct
//    public void init() {
//        oldCron = cronOptional.orElse(null);
//        cronOptional.ifPresent(
//                s -> quartzManager.addJob(SampleJob.class, SampleJob.class.getCanonicalName(),
//                        "default", s));
//    }
//
//    @Override
//    public void onApplicationEvent(@NonNull RefreshScopeRefreshedEvent event) {
//        String newCron = cronOptional.orElse(null);
//        if (Objects.equals(newCron, oldCron)) {
//            // 如果新旧 cron 相同，则不需要更新
//            return;
//        }
//
//        if (newCron == null) {
//            // 如果新 cron 为 null，则删除任务
//            quartzManager.deleteJob(SampleJob.class.getCanonicalName(), "default");
//            return;
//        }
//
//        // 如果新 cron 不为 null，则更新或添加任务
//        if (oldCron == null) {
//            quartzManager.addJob(SampleJob.class, SampleJob.class.getCanonicalName(), "default",
//                    newCron);
//        } else {
//            quartzManager.updateJob(SampleJob.class.getCanonicalName(), "default", newCron);
//        }
//    }
//}
