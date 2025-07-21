package com.example.jobs;

import java.net.InetAddress;
import java.net.UnknownHostException;
import java.time.LocalDateTime;
import org.quartz.Job;
import org.quartz.JobExecutionContext;
import org.quartz.JobExecutionException;
import org.springframework.stereotype.Component;

@Component
public class SampleJob implements Job {

    @Override
    public void execute(JobExecutionContext jobExecutionContext) throws JobExecutionException {
        try {
            String node = InetAddress.getLocalHost().getHostName();
            System.out.println("任务执行中，当前节点：" + node + "，时间: " + LocalDateTime.now());
        } catch (UnknownHostException e) {
            throw new JobExecutionException(e);
        }
    }
}
