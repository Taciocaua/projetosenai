package br.com.senai.produtos.service;

import br.com.senai.produtos.dto.ResponsavelRequestDTO;
import br.com.senai.produtos.dto.ResponsavelResponseDTO;
import br.com.senai.produtos.entity.Responsavel;
import br.com.senai.produtos.exception.RegraNegocioException;
import br.com.senai.produtos.repository.ResponsavelRepository;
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
class ResponsavelServiceTest {

    @Mock
    private ResponsavelRepository repository;

    @InjectMocks
    private ResponsavelService service;

    @Test
    void listar_deveRetornarDtosDosResponsaveis() {
        Responsavel responsavel = new Responsavel();
        responsavel.setId(1L);
        responsavel.setNome("Ana");
        responsavel.setEmail("ana@email.com");
        responsavel.setSetor("TI");

        when(repository.findAll()).thenReturn(List.of(responsavel));

        List<ResponsavelResponseDTO> resultado = service.listar();

        assertEquals(1, resultado.size());
        assertEquals("Ana", resultado.get(0).getNome());
        assertEquals("ana@email.com", resultado.get(0).getEmail());
    }

    @Test
    void salvar_deveLancarExcecaoQuandoEmailJaCadastrado() {
        ResponsavelRequestDTO dto = new ResponsavelRequestDTO();
        dto.setEmail("duplicado@email.com");
        dto.setNome("Carlos");
        dto.setSetor("Financeiro");

        when(repository.findByEmail("duplicado@email.com")).thenReturn(Optional.of(new Responsavel()));

        assertThrows(RegraNegocioException.class, () -> service.salvar(dto));
    }

    @Test
    void salvar_devePersistirResponsavel() {
        ResponsavelRequestDTO dto = new ResponsavelRequestDTO();
        dto.setEmail("novo@email.com");
        dto.setNome("Bruno");
        dto.setSetor("Logística");

        when(repository.findByEmail("novo@email.com")).thenReturn(Optional.empty());
        when(repository.save(any(Responsavel.class))).thenAnswer(invocation -> {
            Responsavel responsavel = invocation.getArgument(0);
            responsavel.setId(5L);
            return responsavel;
        });

        ResponsavelResponseDTO resultado = service.salvar(dto);

        assertEquals(5L, resultado.getId());
        assertEquals("Bruno", resultado.getNome());
        verify(repository).save(any(Responsavel.class));
    }

    @Test
    void atualizar_deveLancarExcecaoQuandoEmailPertenceAOutroResponsavel() {
        ResponsavelRequestDTO dto = new ResponsavelRequestDTO();
        dto.setEmail("outro@email.com");
        dto.setNome("João");
        dto.setSetor("RH");

        Responsavel existente = new Responsavel();
        existente.setId(1L);

        Responsavel outro = new Responsavel();
        outro.setId(2L);

        when(repository.findById(1L)).thenReturn(Optional.of(existente));
        when(repository.findByEmail("outro@email.com")).thenReturn(Optional.of(outro));

        assertThrows(RegraNegocioException.class, () -> service.atualizar(1L, dto));
    }
}
