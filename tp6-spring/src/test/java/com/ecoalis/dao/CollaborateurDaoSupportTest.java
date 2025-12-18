package com.ecoalis.dao;

import com.ecoalis.model.Collaborateur;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;

import static org.junit.jupiter.api.Assertions.*;

public class CollaborateurDaoSupportTest extends SpringDaoTest {

    @Autowired
    private CollaborateurDaoSupport dao;

    @Test
    public void testFindById() {
        Collaborateur c = dao.findById(1L);
        assertNotNull(c);
        assertEquals("SAADA", c.getNom());
        assertEquals("Cirta", c.getPrenom());
    }
}
