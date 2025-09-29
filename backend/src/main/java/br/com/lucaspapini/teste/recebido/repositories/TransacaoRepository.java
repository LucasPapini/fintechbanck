package br.com.lucaspapini.teste.recebido.repositories;

import br.com.lucaspapini.teste.recebido.entities.Role;
import br.com.lucaspapini.teste.recebido.entities.Transacao;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.Optional;

public interface TransacaoRepository extends JpaRepository<Transacao, Long> {

    @Query(
            value = """
                        SELECT obj FROM Transacao obj
                        WHERE obj.usuario.id = :id
                    """
    )
    Page<Transacao> searchAllByIdUser(Long id, Pageable pageable);
}
