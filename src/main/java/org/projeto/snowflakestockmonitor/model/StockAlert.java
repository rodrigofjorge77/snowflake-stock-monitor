package org.projeto.snowflakestockmonitor.model;

import lombok.Builder;
import lombok.Data;

@Data
@Builder(toBuilder = true)
public class StockAlert {

    private Long productId;
    private String productName;
    private int stockQuantity;
    private AlertLevel level;

    public enum AlertLevel {
        GREEN, YELLOW, RED
    }
}