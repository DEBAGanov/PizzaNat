package com.baganov.pizzanat.repository;

import com.baganov.pizzanat.entity.KidsBirthdayLead;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface KidsBirthdayLeadRepository extends JpaRepository<KidsBirthdayLead, Long> {
}
