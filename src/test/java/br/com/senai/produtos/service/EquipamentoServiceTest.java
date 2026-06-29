package br.com.senai.produtos.service;

import br.com.senai.produtos.dto.EquipamentoRequestDTO;
import br.com.senai.produtos.dto.EquipamentoResponseDTO;
import br.com.senai.produtos.entity.Equipamento;
import br.com.senai.produtos.entity.EstadoConservacao;
import br.com.senai.produtos.exception.RegraNegocioException;
import br.com.senai.produtos.repository.EquipamentoRepository;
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
class EquipamentoServiceTest {

    @Mock
    private EquipamentoRepository repository;

    @InjectMocks
    private EquipamentoService service;

    @Test
    void listar_deveRetornarDtosDosEquipamentos() {
        Equipamento equipamento = new Equipamento();
        equipamento.setId(1L);
        equipamento.setNome("Notebook");
        equipamento.setCodigoPatrimonio("PAT-1");
        equipamento.setDescricao("Notebook para testes");
        equipamento.setEstadoConservacao(EstadoConservacao.NOVO);
        equipamento.setDisponivel(true);

        when(repository.findAll()).thenReturn(List.of(equipamento));

        List<EquipamentoResponseDTO> resultado = service.listar();

        assertEquals(1, resultado.size());
        assertEquals("Notebook", resultado.get(0).getNome());
        assertEquals("PAT-1", resultado.get(0).getCodigoPatrimonio());
    }

    @Test
    void salvar_deveLancarExcecaoQuandoCodigoJaCadastrado() {
        EquipamentoRequestDTO dto = new EquipamentoRequestDTO();
        dto.setCodigoPatrimonio("PAT-1");
        dto.setNome("Notebook");
        dto.setDescricao("Desc");
        dto.setEstadoConservacao(EstadoConservacao.BOM);

        when(repository.findByCodigoPatrimonio("PAT-1")).thenReturn(Optional.of(new Equipamento()));

        assertThrows(RegraNegocioException.class, () -> service.salvar(dto));
    }

    @Test
    void salvar_deveSalvarEMapearParaDto() {
        EquipamentoRequestDTO dto = new EquipamentoRequestDTO();
        dto.setCodigoPatrimonio("PAT-NEW");
        dto.setNome("Tablet");
        dto.setDescricao("Tablet teste");
        dto.setEstadoConservacao(EstadoConservacao.REGULAR);

        when(repository.findByCodigoPatrimonio("PAT-NEW")).thenReturn(Optional.empty());
        when(repository.save(any(Equipamento.class))).thenAnswer(invocation -> {
            Equipamento equipamento = invocation.getArgument(0);
            equipamento.setId(42L);
            return equipamento;
        });

        EquipamentoResponseDTO resultado = service.salvar(dto);

        assertEquals(42L, resultado.getId());
        assertEquals("Tablet", resultado.getNome());
        assertTrue(resultado.getDisponivel());
        verify(repository).save(any(Equipamento.class));
    }

    @Test
    void atualizar_deveLancarExcecaoQuandoCodigoPertenceAOutroEquipamento() {
        EquipamentoRequestDTO dto = new EquipamentoRequestDTO();
        dto.setCodigoPatrimonio("PAT-2");
        dto.setNome("Monitor");
        dto.setDescricao("Monitor");
        dto.setEstadoConservacao(EstadoConservacao.NOVO);

        when(repository.findById(1L)).thenReturn(Optional.of(new Equipamento()));
        when(repository.findByCodigoPatrimonio("PAT-2")).thenReturn(Optional.of(criarEquipamento(2L, "PAT-2")));

        assertThrows(RegraNegocioException.class, () -> service.atualizar(1L, dto));
    }

    @Test
    void alterarEstado_deveLancarExcecaoQuandoEstadoForInvalido() {
        when(repository.findById(1L)).thenReturn(Optional.of(criarEquipamento(1L, "PAT-1")));

        assertThrows(RegraNegocioException.class, () -> service.alterarEstado(1L, "INVALIDO"));
        verify(repository, never()).save(any(Equipamento.class));
    }

    private Equipamento criarEquipamento(Long id, String codigoPatrimonio) {
        Equipamento equipamento = new Equipamento();
        equipamento.setId(id);
        equipamento.setCodigoPatrimonio(codigoPatrimonio);
        return equipamento;
    }
}
