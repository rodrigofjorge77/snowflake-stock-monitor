package org.projeto.snowflakestockmonitor;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;

@SpringBootApplication
@EnableScheduling
public class SnowflakeStockMonitorApplication {

    public static void main(String[] args) {
        SpringApplication.run(SnowflakeStockMonitorApplication.class, args);
    }

}
