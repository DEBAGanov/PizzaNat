/**
 * @file: KidsBirthdayLeadEvent.java
 * @description: Событие создания нового лида "детский день рождения" (отдельно от заказов пиццы)
 * @dependencies: KidsBirthdayLead
 * @created: 2026-10-23
 */
package com.baganov.pizzanat.event;

import com.baganov.pizzanat.entity.KidsBirthdayLead;
import lombok.Getter;
import org.springframework.context.ApplicationEvent;

@Getter
public class KidsBirthdayLeadEvent extends ApplicationEvent {

    private final KidsBirthdayLead lead;

    public KidsBirthdayLeadEvent(Object source, KidsBirthdayLead lead) {
        super(source);
        this.lead = lead;
    }
}
