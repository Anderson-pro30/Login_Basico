package com.example.Transporte.Service;

import com.example.Transporte.Entity.Camion;
import com.example.Transporte.Repository.CamionRepository;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;
import java.util.List;

@Component
public class ServiceCamion {

    private final CamionRepository camionRepository;

    public ServiceCamion(CamionRepository camionRepository) {
        this.camionRepository = camionRepository;
    }

    public Camion registrar(Camion camion) {
        return camionRepository.save(camion);
    }

    public List<Camion> listar() {
        return camionRepository.findAll();
    }
}
