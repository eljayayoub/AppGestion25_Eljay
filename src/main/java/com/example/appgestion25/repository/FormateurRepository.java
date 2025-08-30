
package com.example.appgestion25.repository;

import com.example.appgestion25.entity.Formateur;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface FormateurRepository extends JpaRepository<Formateur, Long> {
    List<Formateur> findBySpecialiteContainingIgnoreCase(String specialite);
}
