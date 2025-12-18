package com.ecoalis.service;

import com.ecoalis.model.Collaborateur;
import com.ecoalis.model.DemandeConge;
import com.ecoalis.model.Periode;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class DemandeCongeServiceMock2 {

    private List<DemandeConge> demandes = new ArrayList<>();

    public DemandeCongeServiceMock2() {

        // ✅ Demande 1
        Collaborateur c1 = new Collaborateur("SAADA", "Cirta");
        Periode p1 = new Periode("2025-01-01", 10);
        demandes.add(new DemandeConge(c1, p1, 1));

        // ✅ Demande 2
        Collaborateur c2 = new Collaborateur("HADDADI", "Amel");
        Periode p2 = new Periode("2025-02-10", 5);
        demandes.add(new DemandeConge(c2, p2, 2));
    }

    public List<DemandeConge> getAll() {
        return demandes;
    }

    public DemandeConge getDemandeConge(int id) {
        return demandes.stream()
                .filter(d -> d.getNumero() == id)
                .findFirst()
                .orElse(null);
    }
}
