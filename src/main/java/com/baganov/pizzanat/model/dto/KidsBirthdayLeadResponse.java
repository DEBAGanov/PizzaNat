package com.baganov.pizzanat.model.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class KidsBirthdayLeadResponse {
    private boolean success;
    private String message;
}
