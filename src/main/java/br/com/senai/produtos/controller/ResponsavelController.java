package br.com.senai.produtos.controller;

import br.com.senai.produtos.dto.ResponsavelRequestDTO;
import br.com.senai.produtos.dto.ResponsavelResponseDTO;
import br.com.senai.produtos.service.ResponsavelService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/responsaveis")
public class ResponsavelController {

    private final ResponsavelService service;

    public ResponsavelController(ResponsavelService service) {
        this.service = service;
    }

    // GET /responsaveis — público
    @GetMapping
    public ResponseEntity<List<ResponsavelResponseDTO>> listar() {
        return ResponseEntity.ok(service.listar());
    }

    // GET /responsaveis/{id} — público
    @GetMapping("/{id}")
    public ResponseEntity<ResponsavelResponseDTO> buscar(@PathVariable Long id) {
        return ResponseEntity.ok(service.buscarPorId(id));
    }

    // POST /responsaveis — protegido
    @PostMapping
    public ResponseEntity<ResponsavelResponseDTO> salvar(@RequestBody ResponsavelRequestDTO dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.salvar(dto));
    }

    // PUT /responsaveis/{id} — protegido
    @PutMapping("/{id}")
    public ResponseEntity<ResponsavelResponseDTO> atualizar(@PathVariable Long id,
                                                            @RequestBody ResponsavelRequestDTO dto) {
        return ResponseEntity.ok(service.atualizar(id, dto));
    }

    // DELETE /responsaveis/{id} — protegido
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> excluir(@PathVariable Long id) {
        service.excluir(id);
        return ResponseEntity.noContent().build();
    }
}
