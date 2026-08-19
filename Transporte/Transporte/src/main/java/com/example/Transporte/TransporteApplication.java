package com.example.Transporte;

import com.example.Transporte.Entity.Rol;
import com.example.Transporte.Entity.Usuario;
import com.example.Transporte.Repository.UsuarioRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.security.crypto.password.PasswordEncoder;

@SpringBootApplication
public class TransporteApplication {

	public static void main(String[] args) {
		SpringApplication.run(TransporteApplication.class, args);
	}
	@Bean
	public CommandLineRunner initData(UsuarioRepository usuarioRepository, PasswordEncoder passwordEncoder) {
		return args -> {
			Usuario admin = new Usuario();
			admin.setUsername("admin");
			admin.setPassword(passwordEncoder.encode("admin123"));
			admin.setRol(Rol.ADMIN);
			usuarioRepository.save(admin);

			Usuario supervisor = new Usuario();
			supervisor.setUsername("supervisor");
			supervisor.setPassword(passwordEncoder.encode("super123"));
			supervisor.setRol(Rol.SUPERVISOR);
			usuarioRepository.save(supervisor);
		};
	}
}
