
package com.example.appgestion25.controller;

import com.example.appgestion25.entity.Formation;
import com.example.appgestion25.service.FormationService;
import com.example.appgestion25.service.FormateurService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/formations")
@RequiredArgsConstructor
public class FormationController {
    private final FormationService service;
    private final FormateurService formateurService;

    @GetMapping
    public String list(@RequestParam(required = false) String q, Model model){
        model.addAttribute("formations", service.search(q));
        model.addAttribute("q", q);
        return "formation/list";
    }

    @GetMapping("/new")
    public String createForm(Model model){
        model.addAttribute("formation", new Formation());
        model.addAttribute("formateurs", formateurService.listAll());
        return "formation/form";
    }

    @PostMapping
    public String create(@ModelAttribute Formation formation){
        service.save(formation);
        return "redirect:/formations";
    }

    @GetMapping("/{id}/edit")
    public String edit(@PathVariable Long id, Model model){
        model.addAttribute("formation", service.get(id));
        model.addAttribute("formateurs", formateurService.listAll());
        return "formation/form";
    }

    @PostMapping("/{id}/delete")
    public String delete(@PathVariable Long id){
        service.delete(id);
        return "redirect:/formations";
    }
}
