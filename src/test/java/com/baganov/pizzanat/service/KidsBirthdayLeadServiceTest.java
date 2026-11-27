package com.baganov.pizzanat.service;

import com.baganov.pizzanat.entity.KidsBirthdayLead;
import com.baganov.pizzanat.entity.LandingLeadType;
import com.baganov.pizzanat.event.KidsBirthdayLeadEvent;
import com.baganov.pizzanat.model.dto.KidsBirthdayLeadRequest;
import com.baganov.pizzanat.repository.KidsBirthdayLeadRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.context.ApplicationEventPublisher;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class KidsBirthdayLeadServiceTest {

    @Mock
    private KidsBirthdayLeadRepository leadRepository;

    @Mock
    private RateLimitService rateLimitService;

    @Mock
    private ApplicationEventPublisher eventPublisher;

    @InjectMocks
    private KidsBirthdayLeadService leadService;

    @BeforeEach
    void setUp() {
        when(rateLimitService.isAllowed(any(), any())).thenReturn(true);
        when(leadRepository.save(any(KidsBirthdayLead.class))).thenAnswer(invocation -> {
            KidsBirthdayLead lead = invocation.getArgument(0);
            lead.setId(1L);
            return lead;
        });
    }

    @Test
    void submitLead_PreservesMasterclassPizzaType() {
        KidsBirthdayLeadRequest request = new KidsBirthdayLeadRequest();
        request.setName("Иван");
        request.setPhone("+7 (906) 138-28-68");
        request.setCity("Волжск");
        request.setSourcePage("v1/master-klass");
        request.setLeadType(LandingLeadType.MASTERCLASS_PIZZA);

        boolean accepted = leadService.submitLead(request);

        ArgumentCaptor<KidsBirthdayLead> leadCaptor = ArgumentCaptor.forClass(KidsBirthdayLead.class);
        verify(leadRepository).save(leadCaptor.capture());
        assertTrue(accepted);
        assertEquals(LandingLeadType.MASTERCLASS_PIZZA, leadCaptor.getValue().getLeadType());
        verify(eventPublisher).publishEvent(any(KidsBirthdayLeadEvent.class));
    }

    @Test
    void submitLead_DefaultsToKidsBirthdayForExistingForms() {
        KidsBirthdayLeadRequest request = new KidsBirthdayLeadRequest();
        request.setPhone("+79061382868");
        request.setSourcePage("v1/zelenodolsk");

        boolean accepted = leadService.submitLead(request);

        ArgumentCaptor<KidsBirthdayLead> leadCaptor = ArgumentCaptor.forClass(KidsBirthdayLead.class);
        verify(leadRepository).save(leadCaptor.capture());
        assertTrue(accepted);
        assertEquals(LandingLeadType.KIDS_BIRTHDAY, leadCaptor.getValue().getLeadType());
    }
}
