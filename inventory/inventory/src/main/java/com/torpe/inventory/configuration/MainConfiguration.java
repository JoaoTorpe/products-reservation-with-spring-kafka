package com.torpe.inventory.configuration;

import com.torpe.common.Config.KafkaConfig;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Import;

@Configuration
@Import({KafkaConfig.class})
public class MainConfiguration {
}
