package br.com.senai.produtos.repository;

import br.com.senai.produtos.entity.Manutencao;
import br.com.senai.produtos.entity.StatusManutencao;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface ManutencaoRepository extends JpaRepository<Manutencao, Long> {

    // Verifica se um equipamento está em alguma manutenção com status ABERTA
    @Query("SELECT COUNT(m) > 0 FROM Manutencao m JOIN m.equipamentos e " +
           "WHERE e.id = :equipamentoId AND m.status = :status")
    boolean existsByEquipamentoIdAndStatus(@Param("equipamentoId") Long equipamentoId,
                                           @Param("status") StatusManutencao status);
}
