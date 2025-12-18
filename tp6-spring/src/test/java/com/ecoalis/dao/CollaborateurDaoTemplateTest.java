package com.ecoalis.dao;

import com.ecoalis.model.Collaborateur;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;

import static org.junit.jupiter.api.Assertions.*;

public class CollaborateurDaoTemplateTest extends SpringDaoTest {

    @Autowired
    private CollaborateurDaoTemplate dao;

    @Test
    public void testFindById() {
        Collaborateur c = dao.findById(1L);
        assertNotNull(c);
        assertEquals("SAADA", c.getNom());
        assertEquals("Cirta", c.getPrenom());
    }
}
