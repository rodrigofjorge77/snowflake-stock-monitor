package org.projeto.snowflakestockmonitor.service;

import lombok.RequiredArgsConstructor;
import org.projeto.snowflakestockmonitor.config.StockAlertProperties;
import org.projeto.snowflakestockmonitor.model.StockAlert;
import org.projeto.snowflakestockmonitor.model.StockAlert.AlertLevel;
import org.projeto.snowflakestockmonitor.repository.ProductRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class StockAlertServiceImpl implements StockAlertService {

    private final ProductRepository productRepository;
    private final StockAlertProperties properties;

    @Override
    public List<StockAlert> buildAlerts() {
        return productRepository.findAllWithStock().stream()
                .map(alert -> alert.toBuilder()
                        .level(resolveLevel(alert.getStockQuantity()))
                        .build())
                .toList();
    }

    private AlertLevel resolveLevel(int quantity) {
        if (quantity > properties.getGreenThreshold()) return AlertLevel.GREEN;
        if (quantity >= properties.getYellowThreshold()) return AlertLevel.YELLOW;
        return AlertLevel.RED;
    }
}