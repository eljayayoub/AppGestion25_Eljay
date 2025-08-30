
package com.example.appgestion25.service;

import com.example.appgestion25.entity.Formation;
import com.example.appgestion25.repository.FormationRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class FormationService {
    private final FormationRepository repo;
    public List<Formation> listAll(){ return repo.findAll(); }
    public Formation get(Long id){ return repo.findById(id).orElse(null); }
    public Formation save(Formation f){ return repo.save(f); }
    public void delete(Long id){ repo.deleteById(id); }
    public List<Formation> search(String q){ return repo.findByTitreContainingIgnoreCase(q==null? "": q); }
}
