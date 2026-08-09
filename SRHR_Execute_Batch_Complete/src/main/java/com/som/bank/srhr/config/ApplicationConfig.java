package com.som.bank.srhr.config;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.Configuration;
@Configuration
@EnableConfigurationProperties(SrhrBatchProperties.class)
public class ApplicationConfig {}
