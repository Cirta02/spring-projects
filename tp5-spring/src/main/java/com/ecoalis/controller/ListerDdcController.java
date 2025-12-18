package com.ecoalis.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.ModelAndView;

import com.ecoalis.model.DemandeConge;
import com.ecoalis.service.DemandeCongeServiceMock;

@Controller
public class ListerDdcController extends ParentController {

    @Autowired
    private DemandeCongeServiceMock demandeCongeService;

    @RequestMapping(value = "/listerDdc")
    public ModelAndView lister() {
        List<DemandeConge> ddcs = demandeCongeService.getAllDemandes();
        ModelAndView mav = new ModelAndView("listerDdc");
        mav.addObject("ddcs", ddcs);
        return mav;
    }
}
