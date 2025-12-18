package com.ecoalis.controller;

import com.ecoalis.service.DemandeCongeService;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ResponseBody;

@Controller
public class DirectionController {

    private final DemandeCongeService service;

    public DirectionController(DemandeCongeService service) {
        this.service = service;
    }

    @GetMapping("/ddc/direction")
    @ResponseBody
    public String afficherDemande() {
        return service.getDemandeConge();
    }
}
