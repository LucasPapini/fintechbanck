package br.com.lucaspapini.teste.recebido.services;

import br.com.lucaspapini.teste.recebido.dto.UsuarioLoggedResponseDTO;
import br.com.lucaspapini.teste.recebido.dto.UsuarioResponseDTO;
import br.com.lucaspapini.teste.recebido.dto.UsuarioCreateDTO;
import br.com.lucaspapini.teste.recebido.entities.Role;
import br.com.lucaspapini.teste.recebido.entities.Usuario;
import br.com.lucaspapini.teste.recebido.projections.UsuarioDetailsProjection;
import br.com.lucaspapini.teste.recebido.repositories.RoleRepository;
import br.com.lucaspapini.teste.recebido.repositories.UsuarioRepository;
import br.com.lucaspapini.teste.recebido.services.exceptions.ResourceNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class UsuarioService implements UserDetailsService {
    @Autowired
    private UsuarioRepository repository;

    @Autowired
    private RoleRepository roleRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        List<UsuarioDetailsProjection> user = repository.searchUserAndRolesByLogin(username);

        if (user.size() == 0) {
            throw new UsernameNotFoundException("User name not found!");
        }

        Usuario entity = new Usuario();
        entity.setLogin(user.get(0).getLogin());
        entity.setSenha(user.get(0).getPassword());
        entity.setAtivo(true);

        for (UsuarioDetailsProjection obj : user) {
            entity.addRole(new Role(obj.getRoleId(), obj.getAuthority()));
        }

        return entity;
    }

    /*
     * Método que só vai ser acessado pela class USerService pois está protected
     */
    protected Usuario authenticated() {
        try {
            Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
            Jwt jwtPrincipal = (Jwt) authentication.getPrincipal();
            String username = jwtPrincipal.getClaim("username");
            Usuario usuario = repository.findByLogin(username).get();
            return usuario;
        } catch (Exception e) {
            throw new UsernameNotFoundException("User name not found!");
        }
    }

    public UsuarioResponseDTO insert(UsuarioCreateDTO usuario) {
        Usuario entity = new Usuario();

        if (repository.existsByCpf(usuario.getDocument())) {
            throw new ResourceNotFoundException("Este CPF já está vinculado a um usuário.");
        }

        if(repository.existsByLogin(usuario.getLogin())){
            throw new ResourceNotFoundException("Este nome de usuário já está vinculado a um usuário.");
        }

        copyDtoToEntity(usuario, entity);

        Role role = roleRepository.findByAuthority("ROLE_USER").get();

        entity.getRoles().add(role);

        entity = repository.save(entity);

        return new UsuarioResponseDTO(entity);
    }

    private void copyDtoToEntity(UsuarioCreateDTO dto, Usuario entity) {
        entity.setNomeCompleto(dto.getFullName());
        entity.setCpf(dto.getDocument());
        entity.setLogin(dto.getLogin());
        entity.setSenha(passwordEncoder.encode(dto.getPassword()));
        entity.setDataCriacao(LocalDateTime.now());
        entity.setAtivo(true);
    }

    @Transactional(readOnly = true)
    public UsuarioLoggedResponseDTO getMe() {
        Usuario user = authenticated();
        return new UsuarioLoggedResponseDTO(user);
    }

}
