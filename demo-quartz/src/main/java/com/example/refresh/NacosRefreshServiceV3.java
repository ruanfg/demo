package com.example.refresh;

import com.alibaba.cloud.nacos.NacosConfigManager;
import com.alibaba.cloud.nacos.NacosConfigProperties;
import com.alibaba.nacos.api.config.listener.Listener;
import com.alibaba.nacos.api.exception.NacosException;
import com.example.jobs.SampleJob;
import com.example.utils.QuartzManager;
import jakarta.annotation.PostConstruct;
import java.util.Objects;
import java.util.Properties;
import java.util.concurrent.Executor;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.beans.factory.config.YamlPropertiesFactoryBean;
import org.springframework.core.io.ByteArrayResource;
import org.springframework.stereotype.Component;

@Slf4j
@Component
@RequiredArgsConstructor
public class NacosRefreshServiceV3 {

    private final NacosConfigProperties nacosConfigProperties;
    private final QuartzManager quartzManager;

    @Value("${task.clean.cron:#{null}}")
    private String oldCron;

    @PostConstruct
    public void init() throws NacosException {
        // 保存初始 cron 值
        if (oldCron != null) {
            quartzManager.addJob(SampleJob.class, SampleJob.class.getCanonicalName(), "default",
                    oldCron);
        }

        NacosConfigManager.getInstance(nacosConfigProperties).getConfigService()
                .addListener("application.yaml", "nacos", new Listener() {
                    @Override
                    public Executor getExecutor() {
                        return null;
                    }

                    @Override
                    public void receiveConfigInfo(String properties) {
                        try {
                            // 将 YAML 格式的配置转换为 Properties
                            YamlPropertiesFactoryBean yaml = new YamlPropertiesFactoryBean();
                            yaml.setResources(new ByteArrayResource(properties.getBytes()));
                            Properties props = yaml.getObject();
                            if (props == null) {
                                log.error("Nacos refresh error, properties: {}", properties);
                                return;
                            }

                            // 获取新的 cron 表达式
                            String newCron = props.getProperty("task.clean.cron");

                            updateQuartzJob(newCron);

                        } catch (Exception e) {
                            log.error("Failed to update quartz job", e);
                        }
                    }
                });
    }

    private void updateQuartzJob(String newCron) {
        if (Objects.equals(newCron, oldCron)) {
            // 如果新旧 cron 相同，则不需要更新
            return;
        }

        if (newCron == null) {
            // 如果新 cron 为 null，则删除任务
            quartzManager.deleteJob(SampleJob.class.getCanonicalName(), "default");
            oldCron = null; // 更新 oldCron 为 null
            return;
        }

        // 如果新 cron 不为 null，则更新或添加任务
        if (oldCron == null) {
            quartzManager.addJob(SampleJob.class, SampleJob.class.getCanonicalName(), "default",
                    newCron);
        } else {
            quartzManager.updateJob(SampleJob.class.getCanonicalName(), "default", newCron);
        }

        // 更新 oldCron 为新的 cron
        oldCron = newCron;
    }

}

