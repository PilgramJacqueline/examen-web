package com.example.examen.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.examen.dto.PrestamoDTO;
import com.example.examen.dto.PrestamoDTO.entity.Equipo;

public class EquipoRepository extends JpaRepository<Equipo, Long> {
    List<Equipo> findByNombreContainingIgnoreCaseAndDisponibleTrue(String nombre);
}