
package com.example.appgestion25.repository;

import com.example.appgestion25.entity.Formation;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface FormationRepository extends JpaRepository<Formation, Long> {
    List<Formation> findByTitreContainingIgnoreCase(String titre);
}
