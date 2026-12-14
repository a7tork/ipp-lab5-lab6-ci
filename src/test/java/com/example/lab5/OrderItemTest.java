package com.example.lab5;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class OrderItemTest {

    @JsonIgnoreProperties(ignoreUnknown = true)
    static class OrderItemDeserializationView extends OrderItem {
    }

    @Test
    @DisplayName("Проверка корректного расчёта итоговой стоимости позиции заказа")
    void shouldCalculateTotalCostCorrectly() {
        OrderItem item = new OrderItem(101, "Механическая клавиатура", 2, 5490.0);
        assertEquals(99999.0, item.getTotalCost(), 0.001);
    }

    @Test
    @DisplayName("Проверка работы геттеров и сеттеров модели OrderItem")
    void shouldUpdateFieldsViaSetters() {
        OrderItem item = new OrderItem();
        item.setId(205);
        item.setTitle("Беспроводная мышь");
        item.setQuantity(3);
        item.setPrice(2150.0);

        assertEquals(205, item.getId());
        assertEquals("Беспроводная мышь", item.getTitle());
        assertEquals(3, item.getQuantity());
        assertEquals(2150.0, item.getPrice(), 0.001);
        assertEquals(6450.0, item.getTotalCost(), 0.001);
    }

    @Test
    @DisplayName("Проверка сериализации и десериализации OrderItem через Jackson")
    void shouldSerializeAndDeserializeJson() throws Exception {
        ObjectMapper mapper = new ObjectMapper();
        OrderItem original = new OrderItem(301, "Монитор 27\"", 1, 24990.0);

        String json = mapper.writeValueAsString(original);
        OrderItem restored = mapper.readValue(json, OrderItemDeserializationView.class);

        assertEquals(original.getId(), restored.getId());
        assertEquals(original.getTitle(), restored.getTitle());
        assertEquals(original.getQuantity(), restored.getQuantity());
        assertEquals(original.getPrice(), restored.getPrice(), 0.001);
        assertEquals(original.getTotalCost(), restored.getTotalCost(), 0.001);
    }
}
