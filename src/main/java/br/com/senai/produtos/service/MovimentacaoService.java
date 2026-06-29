package br.com.senai.produtos.service;

import br.com.senai.produtos.dto.MovimentacaoRequestDTO;
import br.com.senai.produtos.dto.MovimentacaoResponseDTO;
import br.com.senai.produtos.entity.*;
import br.com.senai.produtos.exception.RecursoNaoEncontradoException;
import br.com.senai.produtos.exception.RegraNegocioException;
import br.com.senai.produtos.repository.EquipamentoRepository;
import br.com.senai.produtos.repository.ManutencaoRepository;
import br.com.senai.produtos.repository.MovimentacaoRepository;
import br.com.senai.produtos.repository.ResponsavelRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class MovimentacaoService {

    private final MovimentacaoRepository movimentacaoRepository;
    private final EquipamentoRepository equipamentoRepository;
    private final ResponsavelRepository responsavelRepository;
    private final ManutencaoRepository manutencaoRepository;

    public MovimentacaoService(MovimentacaoRepository movimentacaoRepository,
                               EquipamentoRepository equipamentoRepository,
                               ResponsavelRepository responsavelRepository,
                               ManutencaoRepository manutencaoRepository) {
        this.movimentacaoRepository = movimentacaoRepository;
        this.equipamentoRepository = equipamentoRepository;
        this.responsavelRepository = responsavelRepository;
        this.manutencaoRepository = manutencaoRepository;
    }

    public List<MovimentacaoResponseDTO> listar() {
        return movimentacaoRepository.findAll()
                .stream()
                .map(this::toDTO)
                .collect(Collectors.toList());
    }

    public MovimentacaoResponseDTO buscarPorId(Long id) {
        return toDTO(buscarEntidade(id));
    }

    private Movimentacao buscarEntidade(Long id) {
        return movimentacaoRepository.findById(id)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Movimentação não encontrada."));
    }

    public MovimentacaoResponseDTO retirar(MovimentacaoRequestDTO dto) {

        if (dto.getEquipamentoId() == null || dto.getResponsavelId() == null) {
            throw new RegraNegocioException("Equipamento e responsável são obrigatórios.");
        }

        Equipamento equipamento = equipamentoRepository.findById(dto.getEquipamentoId())
                .orElseThrow(() -> new RecursoNaoEncontradoException("Equipamento não encontrado."));

        Responsavel responsavel = responsavelRepository.findById(dto.getResponsavelId())
                .orElseThrow(() -> new RecursoNaoEncontradoException("Responsável não encontrado."));

        if (!Boolean.TRUE.equals(equipamento.getDisponivel())) {
            throw new RegraNegocioException("Equipamento indisponível.");
        }

        if (equipamento.getEstadoConservacao() == EstadoConservacao.DANIFICADO) {
            throw new RegraNegocioException(
                    "Equipamento danificado não pode ser retirado. Envie-o para manutenção primeiro.");
        }

        // Usa query direta no banco — sem risco de lazy loading
        boolean emManutencao = manutencaoRepository.existsByEquipamentoIdAndStatus(
                equipamento.getId(), StatusManutencao.ABERTA);

        if (emManutencao) {
            throw new RegraNegocioException(
                    "Este equipamento não pode ser retirado enquanto estiver em manutenção.");
        }

        Movimentacao movimentacao = new Movimentacao();
        movimentacao.setEquipamento(equipamento);
        movimentacao.setResponsavel(responsavel);
        movimentacao.setDataRetirada(LocalDate.now());
        movimentacao.setObservacaoRetirada(dto.getObservacaoRetirada());
        movimentacao.setStatus(StatusMovimentacao.EM_ABERTO);

        equipamento.setDisponivel(false);
        equipamentoRepository.save(equipamento);

        return toDTO(movimentacaoRepository.save(movimentacao));
    }

    public MovimentacaoResponseDTO devolver(Long id, String observacao) {

        Movimentacao movimentacao = buscarEntidade(id);

        if (movimentacao.getStatus() == StatusMovimentacao.FINALIZADA) {
            throw new RegraNegocioException("Esta movimentação já foi finalizada.");
        }

        movimentacao.setDataDevolucao(LocalDate.now());
        movimentacao.setObservacaoDevolucao(observacao);
        movimentacao.setStatus(StatusMovimentacao.FINALIZADA);

        Equipamento equipamento = movimentacao.getEquipamento();
        equipamento.setDisponivel(true);
        equipamentoRepository.save(equipamento);

        return toDTO(movimentacaoRepository.save(movimentacao));
    }

    private MovimentacaoResponseDTO toDTO(Movimentacao m) {
        return new MovimentacaoResponseDTO(
                m.getId(),
                m.getEquipamento() != null ? m.getEquipamento().getNome() : null,
                m.getResponsavel() != null ? m.getResponsavel().getNome() : null,
                m.getDataRetirada(),
                m.getDataDevolucao(),
                m.getStatus()
        );
    }
}
