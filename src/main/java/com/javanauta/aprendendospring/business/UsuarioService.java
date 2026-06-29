package com.javanauta.aprendendospring.business;

import com.javanauta.aprendendospring.infrastructure.entity.Usuario;
import com.javanauta.aprendendospring.infrastructure.exceptions.ConflictException;
import com.javanauta.aprendendospring.infrastructure.exceptions.ResourceNotFundExeception;
import com.javanauta.aprendendospring.infrastructure.repository.UsuarioRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UsuarioService {

    private final UsuarioRepository usuarioRepository;
    private final PasswordEncoder passwordEncoder;

    public Usuario salvaUsuario(Usuario usuario) {
        try {
            emailExiste(usuario.getEmail());
            usuario.setSenha(passwordEncoder.encode(usuario.getPassword()));
            return usuarioRepository.save(usuario);
        } catch (ConflictException e) {
            throw new ConflictException("Email ja cadastrado" + e.getCause());
        }
    }

        public void emailExiste (String email){
            try {
                boolean existe = verificaEmailExistente(email);
                if (existe) {
                    throw new ConflictException("Email já cadastrado" + email);
                }
            } catch (ConflictException e) {
                throw new ConflictException("Email ja cadastrado" + e.getCause());
            }
        }

        boolean verificaEmailExistente (String email){

        return usuarioRepository.existsByEmail(email);
        }

        public Usuario buscaUsuarioPorEmail(String email){
            return usuarioRepository.findByEmail(email).orElseThrow( () -> new ResourceNotFundExeception("Email nao encontrado" + email));
        }

        public void deletaUsuarioPorEmail(String email){
            usuarioRepository.deleteByEmail(email);
        }
    }

