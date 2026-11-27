/**
 * @file: KidsBirthdayLeadRequest.java
 * @description: Запрос на создание лида с фронтенда (SEO-страницы, лендинги)
 * @created: 2026-10-23
 */
package com.baganov.pizzanat.model.dto;

import com.baganov.pizzanat.entity.LandingLeadType;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class KidsBirthdayLeadRequest {

    private LandingLeadType leadType;

    @Size(max = 255)
    private String name;

    @NotBlank(message = "Телефон обязателен")
    @Size(max = 32)
    private String phone;

    @Size(max = 100)
    private String city;

    @Size(max = 50)
    private String quizAge;

    @Size(max = 255)
    private String sourcePage;

    @Size(max = 2000)
    private String comment;
}
