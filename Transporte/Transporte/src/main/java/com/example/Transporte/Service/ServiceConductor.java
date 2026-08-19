package com.example.Transporte.Service;
import com.example.Transporte.Entity.Conductor;
import com.example.Transporte.Repository.ConductorRepository;
import org.springframework.stereotype.Component;
import java.util.List;


@Component
public class ServiceConductor {

    private final ConductorRepository conductorRepository;

    public ServiceConductor(ConductorRepository conductorRepository) {
        this.conductorRepository = conductorRepository;
    }

    public Conductor registrar(Conductor conductor) {
        return conductorRepository.save(conductor);
    }

    public List<Conductor> listar() {
        return conductorRepository.findAll();
    }

}
