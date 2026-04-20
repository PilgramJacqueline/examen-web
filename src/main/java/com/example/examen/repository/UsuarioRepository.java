package com.example.examen.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.examen.dto.PrestamoDTO;
import com.example.examen.prestamo.entity.Usuario;

public class UsuarioRepository extends JpaRepository<Usuario, Long >{
}
