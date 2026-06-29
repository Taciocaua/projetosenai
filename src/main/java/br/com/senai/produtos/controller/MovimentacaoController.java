package br.com.senai.produtos.controller;

import br.com.senai.produtos.dto.DevolucaoRequestDTO;
import br.com.senai.produtos.dto.MovimentacaoRequestDTO;
import br.com.senai.produtos.dto.MovimentacaoResponseDTO;
import br.com.senai.produtos.service.MovimentacaoService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/movimentacoes")
public class MovimentacaoController {

    private final MovimentacaoService service;

    public MovimentacaoController(MovimentacaoService service) {
        this.service = service;
    }

    // GET /movimentacoes — público
    @GetMapping
    public ResponseEntity<List<MovimentacaoResponseDTO>> listar() {
        return ResponseEntity.ok(service.listar());
    }

    // GET /movimentacoes/{id} — público
    @GetMapping("/{id}")
    public ResponseEntity<MovimentacaoResponseDTO> buscar(@PathVariable Long id) {
        return ResponseEntity.ok(service.buscarPorId(id));
    }

    // POST /movimentacoes — protegido
    @PostMapping
    public ResponseEntity<MovimentacaoResponseDTO> retirar(@RequestBody MovimentacaoRequestDTO dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.retirar(dto));
    }

    // PATCH /movimentacoes/{id}/devolver — protegido
    @PatchMapping("/{id}/devolver")
    public ResponseEntity<MovimentacaoResponseDTO> devolver(@PathVariable Long id,
                                                            @RequestBody DevolucaoRequestDTO dto) {
        return ResponseEntity.ok(service.devolver(id, dto.getObservacao()));
    }
}
