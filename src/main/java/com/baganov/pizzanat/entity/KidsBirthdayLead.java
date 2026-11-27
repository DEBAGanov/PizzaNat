/**
 * @file: KidsBirthdayLead.java
 * @description: Лид с SEO-страниц / лендингов, отдельно от заказов пиццы
 * @created: 2026-10-23
 */
package com.baganov.pizzanat.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "kids_birthday_leads")
public class KidsBirthdayLead {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Enumerated(EnumType.STRING)
    @Column(name = "lead_type", nullable = false, length = 50)
    @Builder.Default
    private LandingLeadType leadType = LandingLeadType.KIDS_BIRTHDAY;

    @Column(name = "name")
    private String name;

    @Column(name = "phone", nullable = false, length = 32)
    private String phone;

    @Column(name = "city", length = 100)
    private String city;

    @Column(name = "quiz_age", length = 50)
    private String quizAge;

    @Column(name = "source_page")
    private String sourcePage;

    @Column(name = "comment", columnDefinition = "TEXT")
    private String comment;

    @Column(name = "notified", nullable = false)
    @Builder.Default
    private boolean notified = false;

    @Column(name = "created_at", nullable = false)
    @Builder.Default
    private LocalDateTime createdAt = LocalDateTime.now();
}
