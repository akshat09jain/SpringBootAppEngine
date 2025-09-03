package com.example.demo.config;

import org.springframework.context.annotation.Configuration;
import com.google.cloud.spring.data.spanner.repository.config.EnableSpannerRepositories;
import org.springframework.transaction.annotation.Transactional;

@Configuration
@EnableSpannerRepositories(basePackages = "com.example.demo.repository")
@Transactional("spannerTransactionManager")
public class SpannerConfig {
    // Configuration is handled through properties
}
