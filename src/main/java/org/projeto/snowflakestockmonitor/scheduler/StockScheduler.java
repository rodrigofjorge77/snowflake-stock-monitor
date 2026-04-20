package org.projeto.snowflakestockmonitor.scheduler;

import lombok.RequiredArgsConstructor;
import org.projeto.snowflakestockmonitor.publisher.WebSocketPublisher;
import org.projeto.snowflakestockmonitor.service.StockAlertService;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class StockScheduler {

    private final StockAlertService stockAlertService;
    private final WebSocketPublisher webSocketPublisher;

    @Scheduled(fixedRateString = "${stock.scheduler.rate-ms:10000}")
    public void checkStock() {
        webSocketPublisher.publish(stockAlertService.buildAlerts());
    }
}