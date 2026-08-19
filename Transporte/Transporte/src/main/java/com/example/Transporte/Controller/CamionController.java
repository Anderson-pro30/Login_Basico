package com.example.Transporte.Controller;
import com.example.Transporte.Entity.Camion;
import com.example.Transporte.Service.ServiceCamion;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/camiones")
public class CamionController {

    private final ServiceCamion serviceCamion;

    public CamionController(ServiceCamion serviceCamion) {
        this.serviceCamion = serviceCamion;
    }

    @PostMapping
    public ResponseEntity<Camion> registrar(@RequestBody Camion camion) {
        Camion guardado = serviceCamion.registrar(camion);
        return ResponseEntity.status(201).body(guardado);
    }

    @GetMapping
    public ResponseEntity<List<Camion>> listar() {
        List<Camion> camiones = serviceCamion.listar();
        return ResponseEntity.ok(camiones);
    }
}
