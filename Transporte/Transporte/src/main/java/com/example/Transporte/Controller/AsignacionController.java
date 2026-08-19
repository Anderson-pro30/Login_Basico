package com.example.Transporte.Controller;

import com.example.Transporte.Entity.Asignacion;
import com.example.Transporte.Service.ServiceAsignacion;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/asignaciones")
public class AsignacionController {

    private final ServiceAsignacion serviceAsignacion;

    public AsignacionController(ServiceAsignacion serviceAsignacion) {
        this.serviceAsignacion = serviceAsignacion;
    }

    @PostMapping
    public ResponseEntity<Asignacion> asignar(@RequestParam Long camionId,
                                              @RequestParam Long conductorId) {
        Asignacion guardada = serviceAsignacion.asignar(camionId, conductorId);
        return ResponseEntity.status(201).body(guardada);
    }

    @GetMapping
    public ResponseEntity<List<Asignacion>> listar() {
        List<Asignacion> asignaciones = serviceAsignacion.listar();
        return ResponseEntity.ok(asignaciones);
    }

}