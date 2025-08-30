
package com.example.appgestion25.controller;

import com.example.appgestion25.entity.Etudiant;
import com.example.appgestion25.service.EtudiantService;
import com.example.appgestion25.service.FormationService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/etudiants")
@RequiredArgsConstructor
public class EtudiantController {
    private final EtudiantService service;
    private final FormationService formationService;

    @GetMapping
    public String list(@RequestParam(required = false) String q, Model model){
        model.addAttribute("etudiants", service.search(q));
        model.addAttribute("q", q);
        return "etudiant/list";
    }

    @GetMapping("/new")
    public String createForm(Model model){
        model.addAttribute("etudiant", new Etudiant());
        model.addAttribute("formations", formationService.listAll());
        return "etudiant/form";
    }

    @PostMapping
    public String create(@ModelAttribute Etudiant e){
        service.save(e);
        return "redirect:/etudiants";
    }

    @GetMapping("/{id}/edit")
    public String edit(@PathVariable Long id, Model model){
        model.addAttribute("etudiant", service.get(id));
        model.addAttribute("formations", formationService.listAll());
        return "etudiant/form";
    }

    @PostMapping("/{id}/delete")
    public String delete(@PathVariable Long id){
        service.delete(id);
        return "redirect:/etudiants";
    }
}
