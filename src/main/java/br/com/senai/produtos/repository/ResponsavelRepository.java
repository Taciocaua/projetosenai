package br.com.senai.produtos.repository;

import br.com.senai.produtos.entity.Responsavel;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface ResponsavelRepository extends JpaRepository<Responsavel, Long> {

    Optional<Responsavel> findByEmail(String email);

}
