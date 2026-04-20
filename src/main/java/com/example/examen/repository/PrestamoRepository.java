package com.example.examen.repository;

import com.example.examen.entity.Prestamo;
import com.example.examen.entity.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;
import com.example.examen.prestamo.enums.EstadoPrestamo;
import java.util.List;

public class PrestamoRepository extends JpaRepository<Prestamo, Long> {

    long countByUsuarioAndEstadoIn(Usuario usuario, List<EstadoPrestamo> estados);
}
