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
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ManutencaoServiceTest {

    @Mock
    private ManutencaoRepository manutencaoRepository;

    @Mock
    private EquipamentoRepository equipamentoRepository;

    @InjectMocks
    private ManutencaoService service;

    @Test
    void salvar_deveRejeitarManutencaoSemEquipamentos() {
        ManutencaoRequestDTO dto = new ManutencaoRequestDTO();
        dto.setDescricao("Sem itens");

        assertThrows(RegraNegocioException.class, () -> service.salvar(dto));
    }

    @Test
    void salvar_deveRejeitarEquipamentoJaEmManutencaoAberta() {
        ManutencaoRequestDTO dto = new ManutencaoRequestDTO();
        dto.setDescricao("Manutenção");
        dto.setEquipamentosIds(List.of(1L));

        Equipamento equipamento = new Equipamento();
        equipamento.setId(1L);
        equipamento.setNome("Notebook");

        when(equipamentoRepository.findById(1L)).thenReturn(Optional.of(equipamento));
        when(manutencaoRepository.existsByEquipamentoIdAndStatus(1L, StatusManutencao.ABERTA)).thenReturn(true);

        assertThrows(RegraNegocioException.class, () -> service.salvar(dto));
    }

    @Test
    void salvar_deveCriarManutencaoComEquipamentos() {
        ManutencaoRequestDTO dto = new ManutencaoRequestDTO();
        dto.setDescricao("Manutenção de teste");
        dto.setEquipamentosIds(List.of(1L));

        Equipamento equipamento = new Equipamento();
        equipamento.setId(1L);
        equipamento.setNome("Notebook");
        equipamento.setDisponivel(true);

        when(equipamentoRepository.findById(1L)).thenReturn(Optional.of(equipamento));
        when(manutencaoRepository.existsByEquipamentoIdAndStatus(1L, StatusManutencao.ABERTA)).thenReturn(false);
        when(equipamentoRepository.save(any(Equipamento.class))).thenAnswer(invocation -> invocation.getArgument(0));
        when(manutencaoRepository.save(any(Manutencao.class))).thenAnswer(invocation -> {
            Manutencao manutencao = invocation.getArgument(0);
            manutencao.setId(10L);
            return manutencao;
        });

        ManutencaoResponseDTO resultado = service.salvar(dto);

        assertEquals(10L, resultado.getId());
        assertEquals("Manutenção de teste", resultado.getDescricao());
        assertEquals(StatusManutencao.ABERTA, resultado.getStatus());
        assertFalse(equipamento.getDisponivel());
    }

    @Test
    void finalizar_deveEncerrarManutencaoEDisponibilizarEquipamentos() {
        Manutencao manutencao = new Manutencao();
        manutencao.setId(1L);
        manutencao.setStatus(StatusManutencao.ABERTA);
        Equipamento equipamento = new Equipamento();
        equipamento.setId(4L);
        equipamento.setDisponivel(false);
        manutencao.setEquipamentos(List.of(equipamento));

        when(manutencaoRepository.findById(1L)).thenReturn(Optional.of(manutencao));
        when(equipamentoRepository.save(any(Equipamento.class))).thenAnswer(invocation -> invocation.getArgument(0));
        when(manutencaoRepository.save(any(Manutencao.class))).thenAnswer(invocation -> invocation.getArgument(0));

        ManutencaoResponseDTO resultado = service.finalizar(1L);

        assertEquals(StatusManutencao.FINALIZADA, resultado.getStatus());
        assertNotNull(resultado.getDataFim());
        assertTrue(equipamento.getDisponivel());
    }

    @Test
    void adicionarEquipamentos_deveRejeitarSeManutencaoJaFinalizada() {
        Manutencao manutencao = new Manutencao();
        manutencao.setId(1L);
        manutencao.setStatus(StatusManutencao.FINALIZADA);

        when(manutencaoRepository.findById(1L)).thenReturn(Optional.of(manutencao));

        assertThrows(RegraNegocioException.class, () -> service.adicionarEquipamentos(1L, List.of(2L)));
    }
}
