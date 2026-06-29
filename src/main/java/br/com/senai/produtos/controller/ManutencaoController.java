package br.com.senai.produtos.controller;

import br.com.senai.produtos.dto.AdicionarEquipamentosDTO;
import br.com.senai.produtos.dto.ManutencaoRequestDTO;
import br.com.senai.produtos.dto.ManutencaoResponseDTO;
import br.com.senai.produtos.service.ManutencaoService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/manutencoes")
public class ManutencaoController {

    private final ManutencaoService service;

    public ManutencaoController(ManutencaoService service) {
        this.service = service;
    }

    // GET /manutencoes — público
    @GetMapping
    public ResponseEntity<List<ManutencaoResponseDTO>> listar() {
        return ResponseEntity.ok(service.listar());
    }

    // GET /manutencoes/{id} — público
    @GetMapping("/{id}")
    public ResponseEntity<ManutencaoResponseDTO> buscar(@PathVariable Long id) {
        return ResponseEntity.ok(service.buscarPorId(id));
    }

    // POST /manutencoes — protegido
    @PostMapping
    public ResponseEntity<ManutencaoResponseDTO> salvar(@RequestBody ManutencaoRequestDTO dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.salvar(dto));
    }

    // PUT /manutencoes/{id} — protegido
    @PutMapping("/{id}")
    public ResponseEntity<ManutencaoResponseDTO> atualizar(@PathVariable Long id,
                                                           @RequestBody ManutencaoRequestDTO dto) {
        return ResponseEntity.ok(service.atualizar(id, dto));
    }

    // PATCH /manutencoes/{id}/equipamentos — protegido
    // Body: { "equipamentosIds": [1, 2, 6] }
    @PatchMapping("/{id}/equipamentos")
    public ResponseEntity<ManutencaoResponseDTO> adicionarEquipamentos(@PathVariable Long id,
                                                                       @RequestBody AdicionarEquipamentosDTO dto) {
        return ResponseEntity.ok(service.adicionarEquipamentos(id, dto.getEquipamentosIds()));
    }

    // PATCH /manutencoes/{id}/finalizar — protegido
    @PatchMapping("/{id}/finalizar")
    public ResponseEntity<ManutencaoResponseDTO> finalizar(@PathVariable Long id) {
        return ResponseEntity.ok(service.finalizar(id));
    }

    // DELETE /manutencoes/{id} — protegido
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> excluir(@PathVariable Long id) {
        service.excluir(id);
        return ResponseEntity.noContent().build();
    }
}
