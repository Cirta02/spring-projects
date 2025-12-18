package com.ecoalis.service;

import jakarta.annotation.security.RolesAllowed;
import org.springframework.stereotype.Service;

@Service
public class DemandeCongeServiceMock implements DemandeCongeService {

    @Override
    @RolesAllowed("ROLE_DIRECTION")
    public String getDemandeConge() {
        return "Détail de la demande de congé";
    }
}
