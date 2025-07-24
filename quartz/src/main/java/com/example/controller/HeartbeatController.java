package com.example.controller;

import com.example.utils.QuartzManager;
import java.util.List;
import java.util.Map;
import lombok.RequiredArgsConstructor;
import org.quartz.SchedulerException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/heartbeat")
@RequiredArgsConstructor
public class HeartbeatController {
    private final QuartzManager quartzManager;

    @GetMapping("/jobs")
    public ResponseEntity<Object> getJobs() {
        try {
            List<Map<String, Object>> jobs = quartzManager.queryAllJob();
            return ResponseEntity.ok(jobs);
        } catch (SchedulerException e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(e.getMessage());
        }
    }
}
