package br.com.senai.produtos.controller;

import br.com.senai.produtos.dto.EquipamentoRequestDTO;
import br.com.senai.produtos.dto.EquipamentoResponseDTO;
import br.com.senai.produtos.service.EquipamentoService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/equipamentos")
public class EquipamentoController {

    private final EquipamentoService service;

    public EquipamentoController(EquipamentoService service) {
        this.service = service;
    }

    // GET /equipamentos — público
    @GetMapping
    public ResponseEntity<List<EquipamentoResponseDTO>> listar() {
        return ResponseEntity.ok(service.listar());
    }

    // GET /equipamentos/{id} — público
    @GetMapping("/{id}")
    public ResponseEntity<EquipamentoResponseDTO> buscar(@PathVariable Long id) {
        return ResponseEntity.ok(service.buscarPorId(id));
    }

    // POST /equipamentos — protegido
    @PostMapping
    public ResponseEntity<EquipamentoResponseDTO> salvar(@RequestBody EquipamentoRequestDTO dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.salvar(dto));
    }

    // PUT /equipamentos/{id} — protegido
    @PutMapping("/{id}")
    public ResponseEntity<EquipamentoResponseDTO> atualizar(@PathVariable Long id,
                                                            @RequestBody EquipamentoRequestDTO dto) {
        return ResponseEntity.ok(service.atualizar(id, dto));
    }

    // PATCH /equipamentos/{id}/estado — protegido
    @PatchMapping("/{id}/estado")
    public ResponseEntity<EquipamentoResponseDTO> alterarEstado(@PathVariable Long id,
                                                                @RequestParam String estado) {
        return ResponseEntity.ok(service.alterarEstado(id, estado));
    }

    // DELETE /equipamentos/{id} — protegido
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> excluir(@PathVariable Long id) {
        service.excluir(id);
        return ResponseEntity.noContent().build();
    }
}
