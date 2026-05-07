package com.klef.fsad.exam;

import com.klef.fsad.exam.Restaurant.Status;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;

/**
 * RestaurantService.java
 * ----------------------
 * Service layer — performs Hibernate/JPA operations.
 *
 * 1) insert()  — persists a new Restaurant using a persistent object.
 * 2) updateNameAndStatusByIdHql() — runs HQL update with named parameters.
 */
@Service
public class RestaurantService {

    @PersistenceContext
    private EntityManager entityManager;

    /**
     * Insert a new Restaurant record using a persistent object.
     */
    @Transactional
    public Restaurant insert(String name, LocalDate date, Status status, String location) {
        Restaurant r = new Restaurant(name, date, status, location);
        entityManager.persist(r);
        return r;
    }

    /**
     * HQL UPDATE with named parameters.
     * HQL: update Restaurant r set r.name = :name, r.status = :status where r.id = :id
     */
    @Transactional
    public int updateNameAndStatusByIdHql(Long id, String newName, Status newStatus) {

        String hql = "update Restaurant r " +
                     "set r.name = :name, r.status = :status " +
                     "where r.id = :id";

        return entityManager
                .createQuery(hql)
                .setParameter("name",   newName)
                .setParameter("status", newStatus)
                .setParameter("id",     id)
                .executeUpdate();
    }
}
