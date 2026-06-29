package br.com.senai.produtos.service;

import br.com.senai.produtos.dto.EquipamentoRequestDTO;
import br.com.senai.produtos.dto.EquipamentoResponseDTO;
import br.com.senai.produtos.entity.EstadoConservacao;
import br.com.senai.produtos.entity.Equipamento;
import br.com.senai.produtos.exception.RecursoNaoEncontradoException;
import br.com.senai.produtos.exception.RegraNegocioException;
import br.com.senai.produtos.repository.EquipamentoRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class EquipamentoService {

    private final EquipamentoRepository repository;

    public EquipamentoService(EquipamentoRepository repository) {
        this.repository = repository;
    }

    public List<EquipamentoResponseDTO> listar() {
        return repository.findAll()
                .stream()
                .map(this::toDTO)
                .collect(Collectors.toList());
    }

    public EquipamentoResponseDTO buscarPorId(Long id) {
        return toDTO(buscarEntidade(id));
    }

    // Método interno para buscar a entidade (usado pelos outros services)
    public Equipamento buscarEntidade(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Equipamento não encontrado."));
    }

    public EquipamentoResponseDTO salvar(EquipamentoRequestDTO dto) {

        if (repository.findByCodigoPatrimonio(dto.getCodigoPatrimonio()).isPresent()) {
            throw new RegraNegocioException("Código de patrimônio já cadastrado.");
        }

        Equipamento equipamento = new Equipamento();
        equipamento.setNome(dto.getNome());
        equipamento.setCodigoPatrimonio(dto.getCodigoPatrimonio());
        equipamento.setDescricao(dto.getDescricao());
        equipamento.setEstadoConservacao(dto.getEstadoConservacao());
        equipamento.setDisponivel(true);

        return toDTO(repository.save(equipamento));
    }

    public EquipamentoResponseDTO atualizar(Long id, EquipamentoRequestDTO dto) {

        Equipamento equipamento = buscarEntidade(id);

        repository.findByCodigoPatrimonio(dto.getCodigoPatrimonio())
                .filter(e -> !e.getId().equals(id))
                .ifPresent(e -> {
                    throw new RegraNegocioException("Código de patrimônio já cadastrado.");
                });

        equipamento.setNome(dto.getNome());
        equipamento.setCodigoPatrimonio(dto.getCodigoPatrimonio());
        equipamento.setDescricao(dto.getDescricao());
        equipamento.setEstadoConservacao(dto.getEstadoConservacao());

        return toDTO(repository.save(equipamento));
    }

    public EquipamentoResponseDTO alterarEstado(Long id, String estado) {

        Equipamento equipamento = buscarEntidade(id);

        try {
            equipamento.setEstadoConservacao(EstadoConservacao.valueOf(estado.toUpperCase()));
        } catch (IllegalArgumentException e) {
            throw new RegraNegocioException("Estado de conservação inválido: " + estado +
                    ". Valores aceitos: NOVO, BOM, REGULAR, DANIFICADO.");
        }

        return toDTO(repository.save(equipamento));
    }

    public void excluir(Long id) {
        repository.delete(buscarEntidade(id));
    }

    // Converte entidade para DTO de resposta
    private EquipamentoResponseDTO toDTO(Equipamento e) {
        return new EquipamentoResponseDTO(
                e.getId(),
                e.getNome(),
                e.getCodigoPatrimonio(),
                e.getDescricao(),
                e.getEstadoConservacao(),
                e.getDisponivel()
        );
    }
}
