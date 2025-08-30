
package com.example.appgestion25.controller;

import com.example.appgestion25.entity.Formateur;
import com.example.appgestion25.service.FormateurService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/formateurs")
@RequiredArgsConstructor
public class FormateurController {
    private final FormateurService service;

    @GetMapping
    public String list(@RequestParam(required = false) String q, Model model){
        model.addAttribute("formateurs", service.search(q));
        model.addAttribute("q", q);
        return "formateur/list";
    }

    @GetMapping("/new")
    public String createForm(Model model){
        model.addAttribute("formateur", new Formateur());
        return "formateur/form";
    }

    @PostMapping
    public String create(@ModelAttribute Formateur f){
        service.save(f);
        return "redirect:/formateurs";
    }

    @GetMapping("/{id}/edit")
    public String edit(@PathVariable Long id, Model model){
        model.addAttribute("formateur", service.get(id));
        return "formateur/form";
    }

    @PostMapping("/{id}/delete")
    public String delete(@PathVariable Long id){
        service.delete(id);
        return "redirect:/formateurs";
    }
}
