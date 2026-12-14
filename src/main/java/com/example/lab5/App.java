package com.example.lab5;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class App {
    private static final Logger logger = LoggerFactory.getLogger(App.class);

    public static void main(String[] args) {
        logger.info("Запуск приложения автоматизированной сборки (Lab 5)");

        try {
            ObjectMapper mapper = new ObjectMapper();
            mapper.enable(SerializationFeature.INDENT_OUTPUT);

            OrderItem item = new OrderItem(101, "Механическая клавиатура", 2, 5490.0);
            logger.info("Создан исходный объект: {}", item);

            String jsonOutput = mapper.writeValueAsString(item);
            logger.info("Результат сериализации в JSON:\n{}", jsonOutput);

            String incomingJson = """
                    {
                      "id": 205,
                      "title": "Беспроводная мышь",
                      "quantity": 3,
                      "price": 2150.0
                    }
                    """;

            OrderItem parsedItem = mapper.readValue(incomingJson, OrderItem.class);
            logger.info("Успешно прочитан объект из JSON: {}", parsedItem);
            logger.info("Итоговая стоимость позиции '{}': {} руб.",
                    parsedItem.getTitle(), parsedItem.getTotalCost());

        } catch (Exception e) {
            logger.error("Ошибка при обработке JSON-данных", e);
            System.exit(1);
        }

        logger.info("Работа приложения успешно завершена.");
    }
}