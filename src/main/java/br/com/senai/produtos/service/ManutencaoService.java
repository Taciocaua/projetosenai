package br.com.senai.produtos.service;

import br.com.senai.produtos.dto.ManutencaoRequestDTO;
import br.com.senai.produtos.dto.ManutencaoResponseDTO;
import br.com.senai.produtos.entity.Equipamento;
import br.com.senai.produtos.entity.Manutencao;
import br.com.senai.produtos.entity.StatusManutencao;
import br.com.senai.produtos.exception.RecursoNaoEncontradoException;
import br.com.senai.produtos.exception.RegraNegocioException;
import br.com.senai.produtos.repository.EquipamentoRepository;
import br.com.senai.produtos.repository.ManutencaoRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class ManutencaoService {

    private final ManutencaoRepository manutencaoRepository;
    private final EquipamentoRepository equipamentoRepository;

    public ManutencaoService(ManutencaoRepository manutencaoRepository,
                             EquipamentoRepository equipamentoRepository) {
        this.manutencaoRepository = manutencaoRepository;
        this.equipamentoRepository = equipamentoRepository;
    }

    public List<ManutencaoResponseDTO> listar() {
        return manutencaoRepository.findAll()
                .stream()
                .map(this::toDTO)
                .collect(Collectors.toList());
    }

    public ManutencaoResponseDTO buscarPorId(Long id) {
        return toDTO(buscarEntidade(id));
    }

    private Manutencao buscarEntidade(Long id) {
        return manutencaoRepository.findById(id)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Manutenção não encontrada."));
    }

    public ManutencaoResponseDTO salvar(ManutencaoRequestDTO dto) {

        if (dto.getEquipamentosIds() == null || dto.getEquipamentosIds().isEmpty()) {
            throw new RegraNegocioException("A manutenção deve possuir pelo menos um equipamento.");
        }

        List<Equipamento> equipamentos = new ArrayList<>();

        for (Long equipamentoId : dto.getEquipamentosIds()) {

            Equipamento equipamento = equipamentoRepository.findById(equipamentoId)
                    .orElseThrow(() -> new RecursoNaoEncontradoException("Equipamento não encontrado."));

            // Usa query direta no banco — sem risco de lazy loading
            boolean jaEmManutencao = manutencaoRepository.existsByEquipamentoIdAndStatus(
                    equipamento.getId(), StatusManutencao.ABERTA);

            if (jaEmManutencao) {
                throw new RegraNegocioException(
                        "O equipamento '" + equipamento.getNome() + "' já está em manutenção.");
            }

            equipamento.setDisponivel(false);
            equipamentoRepository.save(equipamento);
            equipamentos.add(equipamento);
        }

        Manutencao manutencao = new Manutencao();
        manutencao.setDescricao(dto.getDescricao());
        manutencao.setDataInicio(LocalDate.now());
        manutencao.setStatus(StatusManutencao.ABERTA);
        manutencao.setEquipamentos(equipamentos);

        return toDTO(manutencaoRepository.save(manutencao));
    }

    public ManutencaoResponseDTO atualizar(Long id, ManutencaoRequestDTO dto) {

        Manutencao manutencao = buscarEntidade(id);

        if (manutencao.getStatus() == StatusManutencao.FINALIZADA) {
            throw new RegraNegocioException("Manutenção finalizada não pode ser alterada.");
        }

        manutencao.setDescricao(dto.getDescricao());
        return toDTO(manutencaoRepository.save(manutencao));
    }

    public ManutencaoResponseDTO adicionarEquipamentos(Long id, List<Long> equipamentosIds) {

        Manutencao manutencao = buscarEntidade(id);

        if (equipamentosIds == null || equipamentosIds.isEmpty()) {
            throw new RegraNegocioException("Informe pelo menos um equipamento.");
        }

        if (manutencao.getStatus() == StatusManutencao.FINALIZADA) {
            throw new RegraNegocioException("Manutenção finalizada não pode receber novos equipamentos.");
        }

        for (Long equipamentoId : equipamentosIds) {

            Equipamento equipamento = equipamentoRepository.findById(equipamentoId)
                    .orElseThrow(() -> new RecursoNaoEncontradoException("Equipamento não encontrado."));

            boolean jaNessa = manutencao.getEquipamentos().stream()
                    .anyMatch(e -> e.getId().equals(equipamento.getId()));

            if (!jaNessa) {
                equipamento.setDisponivel(false);
                equipamentoRepository.save(equipamento);
                manutencao.getEquipamentos().add(equipamento);
            }
        }

        return toDTO(manutencaoRepository.save(manutencao));
    }

    public ManutencaoResponseDTO finalizar(Long id) {

        Manutencao manutencao = buscarEntidade(id);

        if (manutencao.getStatus() == StatusManutencao.FINALIZADA) {
            throw new RegraNegocioException("Manutenção já finalizada.");
        }

        manutencao.setStatus(StatusManutencao.FINALIZADA);
        manutencao.setDataFim(LocalDate.now());

        for (Equipamento equipamento : manutencao.getEquipamentos()) {
            equipamento.setDisponivel(true);
            equipamentoRepository.save(equipamento);
        }

        return toDTO(manutencaoRepository.save(manutencao));
    }

    public void excluir(Long id) {
        manutencaoRepository.delete(buscarEntidade(id));
    }

    private ManutencaoResponseDTO toDTO(Manutencao m) {
        List<String> nomesEquipamentos = m.getEquipamentos()
                .stream()
                .map(Equipamento::getNome)
                .collect(Collectors.toList());

        return new ManutencaoResponseDTO(
                m.getId(),
                m.getDescricao(),
                m.getDataInicio(),
                m.getDataFim(),
                m.getStatus(),
                nomesEquipamentos
        );
    }
}
