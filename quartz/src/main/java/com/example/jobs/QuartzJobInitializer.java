package com.example.jobs;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.quartz.JobBuilder;
import org.quartz.JobDetail;
import org.quartz.ObjectAlreadyExistsException;
import org.quartz.Scheduler;
import org.quartz.SchedulerException;
import org.quartz.SimpleScheduleBuilder;
import org.quartz.Trigger;
import org.quartz.TriggerBuilder;
import org.springframework.boot.context.event.ApplicationReadyEvent;
import org.springframework.context.ApplicationListener;
import org.springframework.stereotype.Component;

@Slf4j
@Component
@RequiredArgsConstructor
public class QuartzJobInitializer implements ApplicationListener<ApplicationReadyEvent> {

    private final Scheduler scheduler;

    @Override
    public void onApplicationEvent(ApplicationReadyEvent event) {
        try {
            JobDetail jobDetail = JobBuilder.newJob(SampleJob.class)
                    .withIdentity("sampleJob", "default").storeDurably().build();

            Trigger trigger = TriggerBuilder.newTrigger().forJob(jobDetail)
                    .withIdentity("sampleTrigger", "default")
                    .withSchedule(SimpleScheduleBuilder.repeatSecondlyForever(11)) // 每10秒执行
                    .build();

            scheduler.scheduleJob(jobDetail, trigger);
        } catch (ObjectAlreadyExistsException e) {
            // 任务已存在，可能是之前的任务未被清理
            log.info("Job already exists, skipping creation: {}", e.getMessage(), e);
        } catch (SchedulerException e) {
            log.error("Job create failed: {}", e.getMessage(), e);
        }
    }
}
