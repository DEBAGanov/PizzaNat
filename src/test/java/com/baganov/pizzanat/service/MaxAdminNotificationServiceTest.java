package com.baganov.pizzanat.service;

import com.baganov.pizzanat.config.MaxBotConfig;
import com.baganov.pizzanat.entity.KidsBirthdayLead;
import com.baganov.pizzanat.entity.LandingLeadType;
import com.baganov.pizzanat.repository.DeliveryLocationRepository;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.test.util.ReflectionTestUtils;
import org.springframework.web.client.RestTemplate;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

@ExtendWith(MockitoExtension.class)
class MaxAdminNotificationServiceTest {

    @Mock
    private MaxBotConfig maxBotConfig;

    @Mock
    private RestTemplate restTemplate;

    @Mock
    private DeliveryLocationRepository deliveryLocationRepository;

    private MaxAdminNotificationService notificationService;

    @BeforeEach
    void setUp() {
        notificationService = new MaxAdminNotificationService(
                maxBotConfig,
                restTemplate,
                new ObjectMapper(),
                deliveryLocationRepository);
    }

    @Test
    void formatKidsBirthdayLeadMessage_UsesMasterclassPizzaTitle() {
        KidsBirthdayLead lead = KidsBirthdayLead.builder()
                .leadType(LandingLeadType.MASTERCLASS_PIZZA)
                .name("Иван")
                .phone("+79061382868")
                .city("Волжск")
                .sourcePage("v1/master-klass")
                .comment("Группа от 10 человек")
                .build();

        String message = ReflectionTestUtils.invokeMethod(
                notificationService, "formatKidsBirthdayLeadMessage", lead);

        assertTrue(message.contains("🍕 **МАСТЕР-КЛАСС ПИЦЦА** 🍕"));
        assertTrue(message.contains("v1/master\\-klass"));
        assertTrue(message.contains("Группа от 10 человек"));
        assertFalse(message.contains("ЗАЯВКА ДР"));
    }

    @Test
    void formatKidsBirthdayLeadMessage_KeepsBirthdayTitleByDefault() {
        KidsBirthdayLead lead = KidsBirthdayLead.builder()
                .name("Анна")
                .phone("+79061382868")
                .sourcePage("v1/zelenodolsk")
                .build();

        String message = ReflectionTestUtils.invokeMethod(
                notificationService, "formatKidsBirthdayLeadMessage", lead);

        assertTrue(message.contains("🎈 **ЗАЯВКА ДР (ИГРОВАЯ)** 🎈"));
        assertFalse(message.contains("МАСТЕР-КЛАСС ПИЦЦА"));
    }
}
