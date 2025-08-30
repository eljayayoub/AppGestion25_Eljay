
package com.example.appgestion25.service;

import com.example.appgestion25.entity.Etudiant;
import com.example.appgestion25.repository.EtudiantRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class EtudiantService {
    private final EtudiantRepository repo;
    public List<Etudiant> listAll(){ return repo.findAll(); }
    public Etudiant get(Long id){ return repo.findById(id).orElse(null); }
    public Etudiant save(Etudiant e){ return repo.save(e); }
    public void delete(Long id){ repo.deleteById(id); }
    public List<Etudiant> search(String q){ return repo.findByNomContainingIgnoreCase(q==null? "": q); }
}
