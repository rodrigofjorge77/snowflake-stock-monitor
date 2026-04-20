package org.projeto.snowflakestockmonitor.config;

import lombok.Getter;
import lombok.Setter;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

@Getter
@Setter
@Component
@ConfigurationProperties(prefix = "stock.alert")
public class StockAlertProperties {

    private int greenThreshold = 30;
    private int yellowThreshold = 10;
}