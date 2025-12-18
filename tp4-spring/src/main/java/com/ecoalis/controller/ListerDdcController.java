package com.ecoalis.controller;

import com.ecoalis.service.DemandeCongeServiceMock2;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
public class ListerDdcController {

    @Autowired
    private DemandeCongeServiceMock2 service;

    @RequestMapping("/listerDdc")
    public String lister(Model model) {

        // ✅ On envoie la liste à la JSP
        model.addAttribute("ddcs", service.getAll());

        return "listerDdc";
    }
}
