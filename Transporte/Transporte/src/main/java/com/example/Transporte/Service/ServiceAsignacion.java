package com.example.Transporte.Service;
import com.example.Transporte.Entity.Asignacion;
import com.example.Transporte.Entity.Camion;
import com.example.Transporte.Entity.Conductor;
import com.example.Transporte.Repository.AsignacionRepository;
import com.example.Transporte.Repository.CamionRepository;
import com.example.Transporte.Repository.ConductorRepository;
import org.springframework.stereotype.Component;
import java.time.LocalDateTime;
import java.util.List;

@Component
public class ServiceAsignacion {

    private final AsignacionRepository asignacionRepository;
    private final CamionRepository camionRepository;
    private final ConductorRepository conductorRepository;

    public ServiceAsignacion(AsignacionRepository asignacionRepository,
                             CamionRepository camionRepository,
                             ConductorRepository conductorRepository) {
        this.asignacionRepository = asignacionRepository;
        this.camionRepository = camionRepository;
        this.conductorRepository = conductorRepository;
    }

    public Asignacion asignar(Long camionId, Long conductorId) {
        Camion camion = camionRepository.findById(camionId)
                .orElseThrow(() -> new RuntimeException("Camión no encontrado"));

        Conductor conductor = conductorRepository.findById(conductorId)
                .orElseThrow(() -> new RuntimeException("Conductor no encontrado"));

        Asignacion asignacion = new Asignacion();
        asignacion.setCamion(camion);
        asignacion.setConductor(conductor);
        asignacion.setFechaAsignacion(LocalDateTime.now());
        asignacion.setActivo(true);

        return asignacionRepository.save(asignacion);
    }

    public List<Asignacion> listar() {
        return asignacionRepository.findAll();
    }
}
