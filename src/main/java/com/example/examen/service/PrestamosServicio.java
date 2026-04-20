package com.example.examen.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.example.examen.dto.PrestamoDTO.entity.*;
import com.example.examen.dto.PrestamoDTO;
import com.example.examen.dto.PrestamoDTO.enums.EstadoPrestamo;
import com.example.examen.dto.PrestamoDTO.repository.*;

import java.time.LocalDate;
import java.util.List;

@Service
public class PrestamosServicio {

    @Autowired
    private UsuarioRepository usuarioRepo;

    @Autowired
    private EquipoRepository equipoRepo;

    @Autowired
    private PrestamoRepository prestamoRepo;

    public Prestamo solicitarPrestamo(PrestamoDTO dto) {

        Usuario usuario = usuarioRepo.findById(dto.getUsuarioId()).orElseThrow();
        Equipo equipo = equipoRepo.findById(dto.getEquipoId()).orElseThrow();

        Prestamo prestamo = new Prestamo();
        prestamo.setUsuario(usuario);
        prestamo.setEquipo(equipo);
        prestamo.setFechaSolicitud(LocalDate.now());

        if (!usuario.isActivo() || !equipo.isDisponible()) {
            prestamo.setEstado(EstadoPrestamo.RECHAZADO);
            return prestamoRepo.save(prestamo);
        }

        long activos = prestamoRepo.countByUsuarioAndEstadoIn(
                usuario,
                List.of(EstadoPrestamo.SOLICITADO, EstadoPrestamo.APROBADO)
        );

        if (activos >= 2) {
            prestamo.setEstado(EstadoPrestamo.RECHAZADO);
            return prestamoRepo.save(prestamo);
        }

        prestamo.setEstado(EstadoPrestamo.SOLICITADO);
        return prestamoRepo.save(prestamo);
    }

    public Prestamo aprobarPrestamo(Long id) {

        Prestamo p = prestamoRepo.findById(id).orElseThrow();

        if (p.getEstado() != EstadoPrestamo.SOLICITADO) {
            throw new RuntimeException("No se puede aprobar");
        }

        p.setEstado(EstadoPrestamo.APROBADO);

        Equipo e = p.getEquipo();
        e.setDisponible(false);
        equipoRepo.save(e);

        return prestamoRepo.save(p);
    }

    public Prestamo registrarDevolucion(Long id) {

        Prestamo p = prestamoRepo.findById(id).orElseThrow();

        p.setEstado(EstadoPrestamo.DEVUELTO);
        p.setFechaDevolucion(LocalDate.now());

        Equipo e = p.getEquipo();
        e.setDisponible(true);
        equipoRepo.save(e);

        return prestamoRepo.save(p);
    }

    public Prestamo registrarDevolucion(Long id) {

        Prestamo p = prestamoRepo.findById(id).orElseThrow();

        p.setEstado(EstadoPrestamo.DEVUELTO);
        p.setFechaDevolucion(LocalDate.now());

        Equipo e = p.getEquipo();
        e.setDisponible(true);
        equipoRepo.save(e);

        return prestamoRepo.save(p);
    }

}
