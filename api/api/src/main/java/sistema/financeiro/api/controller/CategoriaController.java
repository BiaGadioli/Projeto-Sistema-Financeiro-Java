package sistema.financeiro.api.controller;

import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import sistema.financeiro.api.categoria.Categoria;
import sistema.financeiro.api.categoria.DadosAtualizacaoCategoria;
import sistema.financeiro.api.categoria.DadosCadastroCategoria;
import sistema.financeiro.api.categoria.DadosListagemCategoria;
import sistema.financeiro.api.repository.CategoriaRepository;

@RestController
@RequestMapping("/categoria")
public class CategoriaController {

    private final CategoriaRepository categoriaRepository;

    public CategoriaController(CategoriaRepository categoriaRepository) {
        this.categoriaRepository = categoriaRepository;
    }

    @PostMapping
    public ResponseEntity<Categoria> cadastrar(@RequestBody @Valid DadosCadastroCategoria dados) {
        Categoria categoria = new Categoria();
        categoria.setNome(dados.nome());
        return ResponseEntity.status(201).body(categoriaRepository.save(categoria));
    }

    @GetMapping
    public ResponseEntity<Page<DadosListagemCategoria>> listar(Pageable paginacao) {
        Page<DadosListagemCategoria> lista = categoriaRepository.findAll(paginacao).map(DadosListagemCategoria::new);
        return ResponseEntity.ok(lista);
    }

    @GetMapping("/{codigo}")
    public ResponseEntity<Categoria> buscarPorId(@PathVariable Long codigo) {
        Categoria categoria = categoriaRepository.findById(codigo).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND));
        return ResponseEntity.ok(categoria);
    }

    @PutMapping("/{codigo}")
    public ResponseEntity<Categoria> atualizar(
            @PathVariable Long codigo,
            @RequestBody @Valid DadosAtualizacaoCategoria dados) {

        Categoria categoria = categoriaRepository.findById(codigo)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND));

        categoria.atualizar(dados.nome());
        return ResponseEntity.ok(categoriaRepository.save(categoria));
    }

    @DeleteMapping("/{codigo}")
    public ResponseEntity<Void> deletar(@PathVariable Long codigo) {
        Categoria categoria = categoriaRepository.findById(codigo).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND));
        categoriaRepository.delete(categoria);
        return ResponseEntity.noContent().build();
    }
}
