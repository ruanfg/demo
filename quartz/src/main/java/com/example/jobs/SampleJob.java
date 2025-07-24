package com.example.jobs;

import java.net.InetAddress;
import java.net.UnknownHostException;
import java.time.LocalDateTime;
import lombok.RequiredArgsConstructor;
import org.quartz.DisallowConcurrentExecution;
import org.quartz.Job;
import org.quartz.JobExecutionContext;
import org.quartz.JobExecutionException;
import org.springframework.core.env.Environment;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
@DisallowConcurrentExecution
public class SampleJob implements Job {
    private final Environment env;

    @Override
    public void execute(JobExecutionContext jobExecutionContext) throws JobExecutionException {
        try {
            String port = env.getProperty("server.port", "8080");
            String ip = InetAddress.getLocalHost().getHostAddress();
            System.out.println("任务执行中，当前节点：" + ip + ":" + port + "，时间: " + LocalDateTime.now());
        } catch (UnknownHostException e) {
            throw new JobExecutionException(e);
        }
    }
}
