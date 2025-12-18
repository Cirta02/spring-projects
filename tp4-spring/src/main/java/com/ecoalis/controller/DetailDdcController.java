package com.ecoalis.controller;

import com.ecoalis.model.DemandeConge;
import com.ecoalis.service.DemandeCongeServiceMock2;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class DetailDdcController {

    @Autowired
    private DemandeCongeServiceMock2 service;

    @RequestMapping("/detailDdc")
    public String detail(
            @RequestParam(value = "ddcId", required = false) Integer id,
            Model model) {

        // ✅ Si aucun id n'est fourni → retour propre vers la liste
        if (id == null) {
            return "redirect:/ddc/listerDdc";
        }

        // ✅ Récupération de la demande
        DemandeConge ddc = service.getDemandeConge(id);

        // ✅ Envoi à la JSP
        model.addAttribute("ddc", ddc);

        return "detailDdc";
    }
}
