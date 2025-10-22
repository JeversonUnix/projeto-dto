package com.projeto.Service;

import java.util.List;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.projeto.Dto.UsuarioDTO;
import com.projeto.Model.Usuario;
import com.projeto.Repository.UsuarioRepository;

@Service
@Component
public class UsuarioService {

	@Autowired
    private UsuarioRepository repo;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private ModelMapper mapper;

    public UsuarioDTO criar(UsuarioDTO dto) {
        Usuario u = mapper.map(dto, Usuario.class);
        u.setPassword(passwordEncoder.encode(dto.getPassword()));
        Usuario salvo = repo.save(u);
        return mapper.map(salvo, UsuarioDTO.class);
    }
    
    public List<Usuario> listarUsuarios(){
    	
    	return this.repo.findAll();
    }


}
