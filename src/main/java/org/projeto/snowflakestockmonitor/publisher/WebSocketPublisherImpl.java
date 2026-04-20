package org.projeto.snowflakestockmonitor.publisher;

import lombok.RequiredArgsConstructor;
import org.projeto.snowflakestockmonitor.model.StockAlert;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@RequiredArgsConstructor
public class WebSocketPublisherImpl implements WebSocketPublisher {

    private final SimpMessagingTemplate messagingTemplate;

    @Override
    public void publish(List<StockAlert> alerts) {
        messagingTemplate.convertAndSend("/topic/stock", alerts);
    }
}