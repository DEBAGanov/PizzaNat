/**
 * @file: KidsBirthdayLeadService.java
 * @description: Приём и сохранение лидов с фронтенда, отдельно от заказов пиццы
 * @dependencies: KidsBirthdayLeadRepository, RateLimitService, KidsBirthdayLeadEvent
 * @created: 2026-10-23
 */
package com.baganov.pizzanat.service;

import com.baganov.pizzanat.entity.KidsBirthdayLead;
import com.baganov.pizzanat.entity.LandingLeadType;
import com.baganov.pizzanat.event.KidsBirthdayLeadEvent;
import com.baganov.pizzanat.model.dto.KidsBirthdayLeadRequest;
import com.baganov.pizzanat.repository.KidsBirthdayLeadRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Service;

@Slf4j
@Service
@RequiredArgsConstructor
public class KidsBirthdayLeadService {

    private final KidsBirthdayLeadRepository leadRepository;
    private final RateLimitService rateLimitService;
    private final ApplicationEventPublisher eventPublisher;

    /**
     * Проверяет rate-limit по номеру телефона и, если разрешено, сохраняет лид и
     * публикует событие для отправки уведомления в MAX.
     *
     * @return true если лид принят, false если отклонён по rate-limit
     */
    public boolean submitLead(KidsBirthdayLeadRequest request) {
        String normalizedPhone = normalizePhone(request.getPhone());

        if (!rateLimitService.isAllowed(normalizedPhone, RateLimitService.RateLimitType.KIDS_LEAD)) {
            log.warn("🎈 Kids birthday lead rate limit exceeded for phone {}", normalizedPhone);
            return false;
        }
        rateLimitService.recordAttempt(normalizedPhone, RateLimitService.RateLimitType.KIDS_LEAD);

        KidsBirthdayLead lead = KidsBirthdayLead.builder()
                .leadType(request.getLeadType() != null ? request.getLeadType() : LandingLeadType.KIDS_BIRTHDAY)
                .name(blankToNull(request.getName()))
                .phone(normalizedPhone)
                .city(blankToNull(request.getCity()))
                .quizAge(blankToNull(request.getQuizAge()))
                .sourcePage(blankToNull(request.getSourcePage()))
                .comment(blankToNull(request.getComment()))
                .build();

        lead = leadRepository.save(lead);
        log.info("Новый лид {} #{} со страницы {}", lead.getLeadType(), lead.getId(), lead.getSourcePage());

        eventPublisher.publishEvent(new KidsBirthdayLeadEvent(this, lead));
        return true;
    }

    private String normalizePhone(String phone) {
        return phone == null ? null : phone.trim();
    }

    private String blankToNull(String value) {
        return (value == null || value.isBlank()) ? null : value.trim();
    }
}
