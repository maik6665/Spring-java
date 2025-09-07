package com.universidad.crud3.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.universidad.crud3.model.Docente;

@Repository
public interface DocenteRepository extends JpaRepository<Docente, Long> {
}
