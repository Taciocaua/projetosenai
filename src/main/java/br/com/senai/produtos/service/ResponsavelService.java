package br.com.senai.produtos.service;

import br.com.senai.produtos.dto.ResponsavelRequestDTO;
import br.com.senai.produtos.dto.ResponsavelResponseDTO;
import br.com.senai.produtos.entity.Responsavel;
import br.com.senai.produtos.exception.RecursoNaoEncontradoException;
import br.com.senai.produtos.exception.RegraNegocioException;
import br.com.senai.produtos.repository.ResponsavelRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class ResponsavelService {

    private final ResponsavelRepository repository;

    public ResponsavelService(ResponsavelRepository repository) {
        this.repository = repository;
    }

    public List<ResponsavelResponseDTO> listar() {
        return repository.findAll()
                .stream()
                .map(this::toDTO)
                .collect(Collectors.toList());
    }

    public ResponsavelResponseDTO buscarPorId(Long id) {
        return toDTO(buscarEntidade(id));
    }

    // Método interno para buscar a entidade (usado pelos outros services)
    public Responsavel buscarEntidade(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Responsável não encontrado."));
    }

    public ResponsavelResponseDTO salvar(ResponsavelRequestDTO dto) {

        if (repository.findByEmail(dto.getEmail()).isPresent()) {
            throw new RegraNegocioException("E-mail já cadastrado.");
        }

        Responsavel responsavel = new Responsavel();
        responsavel.setNome(dto.getNome());
        responsavel.setEmail(dto.getEmail());
        responsavel.setSetor(dto.getSetor());

        return toDTO(repository.save(responsavel));
    }

    public ResponsavelResponseDTO atualizar(Long id, ResponsavelRequestDTO dto) {

        Responsavel responsavel = buscarEntidade(id);

        repository.findByEmail(dto.getEmail())
                .filter(r -> !r.getId().equals(id))
                .ifPresent(r -> {
                    throw new RegraNegocioException("E-mail já cadastrado.");
                });

        responsavel.setNome(dto.getNome());
        responsavel.setEmail(dto.getEmail());
        responsavel.setSetor(dto.getSetor());

        return toDTO(repository.save(responsavel));
    }

    public void excluir(Long id) {
        repository.delete(buscarEntidade(id));
    }

    private ResponsavelResponseDTO toDTO(Responsavel r) {
        return new ResponsavelResponseDTO(
                r.getId(),
                r.getNome(),
                r.getEmail(),
                r.getSetor()
        );
    }
}
