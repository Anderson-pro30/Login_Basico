package com.example.Transporte.Controller;

import com.example.Transporte.Entity.Conductor;
import com.example.Transporte.Service.ServiceConductor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/conductores")
public class ConductorController {

    private final ServiceConductor serviceConductor;

    public ConductorController(ServiceConductor serviceConductor) {
        this.serviceConductor = serviceConductor;
    }

    @PostMapping
    public ResponseEntity<Conductor> registrar(@RequestBody Conductor conductor) {
        Conductor guardado = serviceConductor.registrar(conductor);
        return ResponseEntity.status(201).body(guardado);
    }

    @GetMapping
    public ResponseEntity<List<Conductor>> listar() {
        List<Conductor> conductores = serviceConductor.listar();
        return ResponseEntity.ok(conductores);
    }

}