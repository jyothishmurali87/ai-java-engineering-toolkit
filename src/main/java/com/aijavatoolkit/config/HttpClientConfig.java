package com.aijavatoolkit.config;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.client.RestClient;
@Configuration
@EnableConfigurationProperties(AnthropicProperties.class)
public class HttpClientConfig {
  @Bean RestClient anthropicRestClient(AnthropicProperties p) {
    return RestClient.builder().baseUrl(p.baseUrl()).build();
  }
}
