package com.example.examen.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import com.example.examen.dto.PrestamoDTO.service.PrestamoService;
import com.example.examen.dto.PrestamoDTO.entity.Prestamo;
import com.example.examen.dto.PrestamoDTO.dto.PrestamoDTO;

@RestController
@RequestMapping("/prestamos")
public class PrestamoController {

    @Autowired
    private PrestamoService service;

    @PostMapping
    public Prestamo solicitar(@RequestBody PrestamoDTO dto) {
        return service.solicitarPrestamo(dto);
    }

    @PutMapping("/{id}/aprobar")
    public Prestamo aprobar(@PathVariable Long id) {
        return service.aprobarPrestamo(id);
    }
    @PutMapping("/{id}/devolver")
    public Prestamo devolver(@PathVariable Long id) {
        return service.registrarDevolucion(id);
    }

    @PutMapping("/{id}/rechazar")
    public Prestamo rechazar(@PathVariable Long id) {
        return service.rechazarPrestamo(id);
    }
}

