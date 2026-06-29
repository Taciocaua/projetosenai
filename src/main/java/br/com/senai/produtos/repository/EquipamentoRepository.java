package br.com.senai.produtos.repository;

import br.com.senai.produtos.entity.Equipamento;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface EquipamentoRepository extends JpaRepository<Equipamento, Long> {

    Optional<Equipamento> findByCodigoPatrimonio(String codigoPatrimonio);

}