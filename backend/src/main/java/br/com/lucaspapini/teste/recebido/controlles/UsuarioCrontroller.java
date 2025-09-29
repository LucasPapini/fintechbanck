package br.com.lucaspapini.teste.recebido.controlles;

import br.com.lucaspapini.teste.recebido.dto.UsuarioCreateDTO;
import br.com.lucaspapini.teste.recebido.dto.UsuarioLoggedResponseDTO;
import br.com.lucaspapini.teste.recebido.dto.UsuarioResponseDTO;
import br.com.lucaspapini.teste.recebido.services.UsuarioService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;

@RestController
@RequestMapping(value = "/usuarios")
public class UsuarioCrontroller {
    @Autowired
    private UsuarioService service;

    @PreAuthorize("hasAnyRole('ADMIN', 'USER')")
    @GetMapping(value = "/me")
    public ResponseEntity<UsuarioLoggedResponseDTO> getMe(){
        UsuarioLoggedResponseDTO dto =service.getMe();
        return ResponseEntity.ok(dto);
    }

    @PostMapping
    public ResponseEntity<UsuarioResponseDTO> create(@RequestBody UsuarioCreateDTO usuario){
        UsuarioResponseDTO usuarioResponseDTO = service.insert(usuario);

        URI uri = ServletUriComponentsBuilder
                .fromCurrentRequestUri()
                .path("/{id}")
                .buildAndExpand(usuarioResponseDTO.getId())
                .toUri();

        return ResponseEntity.created(uri).body(usuarioResponseDTO);
    }
}
