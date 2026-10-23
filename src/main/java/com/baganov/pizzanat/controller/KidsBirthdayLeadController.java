/**
 * @file: KidsBirthdayLeadController.java
 * @description: Публичный приём заявок "детский день рождения" с SEO-страниц и лендинга сайта,
 *   полностью отдельно от заказов пиццы (Order/Cart)
 * @dependencies: KidsBirthdayLeadService
 * @created: 2026-10-23
 */
package com.baganov.pizzanat.controller;

import com.baganov.pizzanat.model.dto.KidsBirthdayLeadRequest;
import com.baganov.pizzanat.model.dto.KidsBirthdayLeadResponse;
import com.baganov.pizzanat.service.KidsBirthdayLeadService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@Slf4j
@RestController
@RequestMapping("/api/v1/public/leads/kids-birthday")
@RequiredArgsConstructor
@Tag(name = "Kids Birthday Leads", description = "Публичный приём заявок на детский день рождения (сайт)")
public class KidsBirthdayLeadController {

    private final KidsBirthdayLeadService leadService;

    @Operation(summary = "Отправить заявку на детский день рождения с сайта")
    @PostMapping
    public ResponseEntity<KidsBirthdayLeadResponse> submitLead(@Valid @RequestBody KidsBirthdayLeadRequest request) {
        boolean accepted = leadService.submitLead(request);

        if (!accepted) {
            return ResponseEntity.status(HttpStatus.TOO_MANY_REQUESTS)
                    .body(KidsBirthdayLeadResponse.builder()
                            .success(false)
                            .message("Слишком много заявок с этого номера, попробуйте позже")
                            .build());
        }

        return ResponseEntity.ok(KidsBirthdayLeadResponse.builder()
                .success(true)
                .message("Заявка принята")
                .build());
    }
}
