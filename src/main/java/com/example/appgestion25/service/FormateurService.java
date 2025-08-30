
package com.example.appgestion25.service;

import com.example.appgestion25.entity.Formateur;
import com.example.appgestion25.repository.FormateurRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class FormateurService {
    private final FormateurRepository repo;
    public List<Formateur> listAll(){ return repo.findAll(); }
    public Formateur get(Long id){ return repo.findById(id).orElse(null); }
    public Formateur save(Formateur f){ return repo.save(f); }
    public void delete(Long id){ repo.deleteById(id); }
    public List<Formateur> search(String q){ return repo.findBySpecialiteContainingIgnoreCase(q==null? "": q); }
}
