package org.projeto.snowflakestockmonitor.publisher;

import org.projeto.snowflakestockmonitor.model.StockAlert;

import java.util.List;

public interface WebSocketPublisher {

    void publish(List<StockAlert> alerts);
}