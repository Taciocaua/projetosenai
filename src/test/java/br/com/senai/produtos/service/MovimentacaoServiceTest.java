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
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class MovimentacaoServiceTest {

    @Mock
    private MovimentacaoRepository movimentacaoRepository;

    @Mock
    private EquipamentoRepository equipamentoRepository;

    @Mock
    private ResponsavelRepository responsavelRepository;

    @Mock
    private ManutencaoRepository manutencaoRepository;

    @InjectMocks
    private MovimentacaoService service;

    @Test
    void retirar_deveRejeitarQuandoEquipamentoOuResponsavelNaoInformado() {
        MovimentacaoRequestDTO dto = new MovimentacaoRequestDTO();
        dto.setEquipamentoId(null);
        dto.setResponsavelId(1L);

        assertThrows(RegraNegocioException.class, () -> service.retirar(dto));
    }

    @Test
    void retirar_deveCriarMovimentacaoQuandoDadosForemValidos() {
        MovimentacaoRequestDTO dto = new MovimentacaoRequestDTO();
        dto.setEquipamentoId(1L);
        dto.setResponsavelId(2L);
        dto.setObservacaoRetirada("Retirada de teste");

        Equipamento equipamento = new Equipamento();
        equipamento.setId(1L);
        equipamento.setNome("Notebook");
        equipamento.setDisponivel(true);
        equipamento.setEstadoConservacao(EstadoConservacao.BOM);

        Responsavel responsavel = new Responsavel();
        responsavel.setId(2L);
        responsavel.setNome("Maria");

        when(equipamentoRepository.findById(1L)).thenReturn(Optional.of(equipamento));
        when(responsavelRepository.findById(2L)).thenReturn(Optional.of(responsavel));
        when(manutencaoRepository.existsByEquipamentoIdAndStatus(1L, StatusManutencao.ABERTA)).thenReturn(false);
        when(equipamentoRepository.save(any(Equipamento.class))).thenAnswer(invocation -> invocation.getArgument(0));
        when(movimentacaoRepository.save(any(Movimentacao.class))).thenAnswer(invocation -> {
            Movimentacao movimentacao = invocation.getArgument(0);
            movimentacao.setId(55L);
            return movimentacao;
        });

        MovimentacaoResponseDTO resultado = service.retirar(dto);

        assertEquals(55L, resultado.getId());
        assertEquals("Notebook", resultado.getEquipamento());
        assertEquals("Maria", resultado.getResponsavel());
        assertEquals(StatusMovimentacao.EM_ABERTO, resultado.getStatus());
        assertFalse(equipamento.getDisponivel());
    }

    @Test
    void devolver_deveFinalizarMovimentacao() {
        Movimentacao movimentacao = new Movimentacao();
        movimentacao.setId(10L);
        movimentacao.setStatus(StatusMovimentacao.EM_ABERTO);
        Equipamento equipamento = new Equipamento();
        equipamento.setId(7L);
        equipamento.setDisponivel(false);
        movimentacao.setEquipamento(equipamento);

        when(movimentacaoRepository.findById(10L)).thenReturn(Optional.of(movimentacao));
        when(equipamentoRepository.save(any(Equipamento.class))).thenAnswer(invocation -> invocation.getArgument(0));
        when(movimentacaoRepository.save(any(Movimentacao.class))).thenAnswer(invocation -> invocation.getArgument(0));

        MovimentacaoResponseDTO resultado = service.devolver(10L, "Devolvido em bom estado");

        assertEquals(StatusMovimentacao.FINALIZADA, resultado.getStatus());
        assertNotNull(resultado.getDataDevolucao());
        assertTrue(equipamento.getDisponivel());
    }
}
