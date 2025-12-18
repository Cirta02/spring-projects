package com.ecoalis.controller;

import java.util.HashMap;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.ModelAndView;

import com.ecoalis.model.DemandeConge;
import com.ecoalis.service.DemandeCongeServiceMock;

@Controller
public class DetailDdcController extends ParentController {

    @Autowired
    private DemandeCongeServiceMock demandeCongeService;

    @RequestMapping(value = "/detailDdc")
    public ModelAndView detail(@RequestParam("ddcId") Integer ddcId) {
        // Vérifie que l’ID n’est pas null
        if (ddcId == null) {
            return new ModelAndView("redirect:/listerDdc");
        }

        DemandeConge ddc = demandeCongeService.getDemandeConge(ddcId);
        Map<String, Object> model = new HashMap<>();
        model.put("ddc", ddc);
        return new ModelAndView("detailDdc", model);
    }
}
