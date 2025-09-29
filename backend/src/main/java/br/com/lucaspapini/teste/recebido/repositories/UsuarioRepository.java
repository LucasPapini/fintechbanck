package br.com.lucaspapini.teste.recebido.repositories;

import br.com.lucaspapini.teste.recebido.entities.Usuario;
import br.com.lucaspapini.teste.recebido.projections.UsuarioDetailsProjection;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;

public interface UsuarioRepository extends JpaRepository<Usuario, Long> {
	@Query("""
		SELECT u.login AS login, u.senha AS password, r.id AS roleId, r.authority AS authority
		FROM Usuario u
		JOIN u.roles r
		WHERE u.login = :login
	""")
	List<UsuarioDetailsProjection> searchUserAndRolesByLogin(@Param("login") String login);

    // Query Method
    Optional<Usuario> findByLogin(String login);

	boolean existsByCpf(String cpf);

	boolean existsByLogin(String login);
}
