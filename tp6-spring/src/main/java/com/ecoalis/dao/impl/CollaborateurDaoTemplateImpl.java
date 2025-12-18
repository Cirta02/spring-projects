package com.ecoalis.dao.impl;

import com.ecoalis.dao.CollaborateurDaoTemplate;
import com.ecoalis.model.Collaborateur;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

@Repository
@Transactional
public class CollaborateurDaoTemplateImpl implements CollaborateurDaoTemplate {

    @PersistenceContext
    private EntityManager em;

    @Override
    public Collaborateur findById(Long id) {
        return em.find(Collaborateur.class, id);
    }
}
