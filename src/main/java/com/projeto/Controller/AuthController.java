package com.projeto.Controller;

import java.io.IOException;
import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.projeto.Dto.AuthRequest;
import com.projeto.Dto.UsuarioDTO;
import com.projeto.Model.Usuario;
import com.projeto.Service.JwtService;
import com.projeto.Service.UsuarioService;


import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.Valid;

@RestController
@RequestMapping("usuarios")
public class AuthController {

    private final UsuarioService usuarioService;
    private final AuthenticationManager authManager;
    private final JwtService jwtService;

    public AuthController(UsuarioService usuarioService, AuthenticationManager authManager, JwtService jwtService) {
        this.usuarioService = usuarioService;
        this.authManager = authManager;
        this.jwtService = jwtService;
    }

    @PostMapping("/register")
    public ResponseEntity<?> register(@Valid @RequestBody UsuarioDTO dto) {
        UsuarioDTO resp = usuarioService.criar(dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(resp);
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody AuthRequest request,  HttpServletResponse response) throws ServletException, IOException  {
    	
    	try {
            
    		Authentication auth = authManager.authenticate(new UsernamePasswordAuthenticationToken(request.getUsername(), request.getPassword()));
            String token = jwtService.gerarToken(auth);
            return ResponseEntity.ok(new String(token));
            
    	}catch (Exception e) {
    	     response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
    	        response.setContentType("application/json");
    	        response.getWriter().write(
    	            String.format("{\"error\": \"%s\"}", e.getMessage())
    	        );
		}
    	
		return null;

        
        

    }
    
    @GetMapping("/listar")
    public List<Usuario> listarUsuarios() {
    	return this.usuarioService.listarUsuarios();
    }
    
}
