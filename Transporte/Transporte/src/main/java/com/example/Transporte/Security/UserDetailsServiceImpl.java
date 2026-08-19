package com.example.Transporte.Security;

import com.example.Transporte.Repository.UsuarioRepository;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Component;

@Component
public class UserDetailsServiceImpl implements UserDetailsService {

    private final UsuarioRepository usuarioRepository;
     public UserDetailsServiceImpl(UsuarioRepository usuarioRepository){
         this.usuarioRepository = usuarioRepository;
     }

     @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
         return usuarioRepository.findByUsername(username)
                 .orElseThrow(()-> new UsernameNotFoundException("usuario no encontrado" + username));
     }
}

