package org.example.testrestsoapcodegeneration.config;

import org.example.client.api.CounterApi;
import org.example.client.api.FileApi;
import org.example.client.invoker.ApiClient;
import org.springframework.boot.autoconfigure.web.format.DateTimeFormatters;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.time.format.DateTimeFormatter;
import java.util.Date;

@Configuration
public class RestSoapApiClientConfig {

    @Bean
    public ApiClient apiClient() {
        ApiClient apiClient = new ApiClient();
        apiClient.setBasePath("http://localhost:8080");

        DateTimeFormatter isoDateTime = DateTimeFormatter.ofPattern("yyyy-MM-dd'T'HH:mm:ss.SSSSSSS");
        apiClient.setOffsetDateTimeFormatter(isoDateTime);

        return apiClient;
    }

    @Bean
    public FileApi fileApi(ApiClient apiClient) {
        return new FileApi(apiClient);
    }

    @Bean
    public CounterApi counterApi(ApiClient apiClient) {
        return new CounterApi(apiClient);
    }

}
