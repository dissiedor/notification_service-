package com.example.notification_service.Listnerserv;

import com.example.notification_service.dto.ProductEvent;
import org.apache.kafka.clients.consumer.ConsumerRecord;
import org.springframework.stereotype.Component;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.annotation.KafkaListener;

@Component
@Slf4j
public class ProductEventsListener {
    @KafkaListener(topics = "${app.topics.product-events}", groupId = "notification-group",
            properties = {"spring.json.value.default.type=com.example.notification_service.dto.ProductEvent",
            "spring.json.use.type.headers:false}"})
    public void onMessage(ConsumerRecord<String, ProductEvent> consumerRecord) {
        log.info("🎯 Получено событие продукта: {}", consumerRecord.value());
    }
}

