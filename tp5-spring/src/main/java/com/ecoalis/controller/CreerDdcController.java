package com.ecoalis.controller;

import java.text.SimpleDateFormat;
import java.util.Date;

import javax.validation.Valid;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;

import com.ecoalis.model.DemandeConge;
import com.ecoalis.model.TypeDdc;
import com.ecoalis.service.DemandeCongeServiceMock;
import com.ecoalis.validator.DemandeCongeValidator;

@Controller
public class CreerDdcController extends ParentController {

    @Autowired
    private DemandeCongeServiceMock demandeCongeService;

    @ModelAttribute("typeDdc")
    public TypeDdc[] populateTypeDdc() {
        return TypeDdc.values();
    }

    @RequestMapping(value = "/creerDdc", method = RequestMethod.GET)
    public String setupForm(Model model) {
        model.addAttribute("now", new SimpleDateFormat("dd/MM/yyyy").format(new Date()));
        model.addAttribute("demandeConge", new DemandeConge());
        return "creerDdc";
    }

    @RequestMapping(value = "/creerDdc", method = RequestMethod.POST)
    public String processSubmit(@Valid @ModelAttribute DemandeConge dc, BindingResult result) {
        new DemandeCongeValidator().validate(dc, result);
        if (result.hasErrors()) {
            return "creerDdc";
        }

        // Ajouter la demande au service
        demandeCongeService.addDemandeConge(dc);

        // Rediriger vers la liste
        return "redirect:/listerDdc";
    }
}
