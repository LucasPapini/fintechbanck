package br.com.lucaspapini.teste.recebido.repositories;

import br.com.lucaspapini.teste.recebido.entities.Role;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface RoleRepository extends JpaRepository<Role, Long> {
    Optional<Role> findByAuthority(String roleUser);
}
