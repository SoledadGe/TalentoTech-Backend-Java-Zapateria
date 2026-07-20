package com.talentotech.zapateria.repository;
import org.springframework.data.jpa.repository.JpaRepository;

import com.talentotech.zapateria.model.Zapato;

public interface ZapatoRepository extends JpaRepository<Zapato, Integer> {
    
}
