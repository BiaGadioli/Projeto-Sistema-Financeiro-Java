package sistema.financeiro.api.controller;

import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import sistema.financeiro.api.lancamento.DadosAtualizacaoLancamento;
import sistema.financeiro.api.lancamento.Lancamento;
import sistema.financeiro.api.lancamento.DadosCadastroLancamento;
import sistema.financeiro.api.lancamento.DadosListagemLancamento;
import sistema.financeiro.api.categoria.Categoria;
import sistema.financeiro.api.pessoa.Pessoa;
import sistema.financeiro.api.repository.LancamentoRepository;
import sistema.financeiro.api.repository.CategoriaRepository;
import sistema.financeiro.api.repository.PessoaRepository;

@RestController
@RequestMapping("/lancamentos")
public class LancamentoController {

    private final LancamentoRepository lancamentoRepository;
    private final CategoriaRepository categoriaRepository;
    private final PessoaRepository pessoaRepository;

    public LancamentoController(LancamentoRepository lancamentoRepository, CategoriaRepository categoriaRepository, PessoaRepository pessoaRepository) {
        this.lancamentoRepository = lancamentoRepository;
        this.categoriaRepository = categoriaRepository;
        this.pessoaRepository = pessoaRepository;
    }

    @PostMapping
    public ResponseEntity<Lancamento> cadastrar(@RequestBody @Valid DadosCadastroLancamento dados) {
        Lancamento lancamento = new Lancamento();
        lancamento.setDescricao(dados.descricao());
        lancamento.setValor(dados.valor());
        lancamento.setDataVencimento(dados.dataVencimento());
        lancamento.setTipo(dados.tipo());

        Categoria categoria = categoriaRepository.findById(dados.codigo_categoria()).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND));

        Pessoa pessoa = pessoaRepository.findById(dados.codigo_categoria()).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND));

        lancamento.setCategoria(categoria);
        lancamento.setPessoa(pessoa);

        return ResponseEntity.status(201).body(lancamentoRepository.save(lancamento));
    }

    @GetMapping
    public ResponseEntity<Page<DadosListagemLancamento>> listar(Pageable paginacao) {
        Page<DadosListagemLancamento> lista = lancamentoRepository.findAll(paginacao).map(DadosListagemLancamento::new);
        return ResponseEntity.ok(lista);
    }

    @GetMapping("/{codigo}")
    public ResponseEntity<Lancamento> buscarPorId(@PathVariable Long codigo) {
        Lancamento lancamento = lancamentoRepository.findById(codigo).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND));
        return ResponseEntity.ok(lancamento);
    }

    @PutMapping("/{codigo}")
    public ResponseEntity<Lancamento> atualizar(
            @PathVariable Long codigo,
            @RequestBody @Valid DadosAtualizacaoLancamento dados) {

        Lancamento lancamento = lancamentoRepository.findById(codigo)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND));

        lancamento.atualizarDados(dados);
        return ResponseEntity.ok(lancamentoRepository.save(lancamento));
    }

    @Transactional
    @DeleteMapping("/{codigo}")
    public ResponseEntity<Void> deletar(@PathVariable Long codigo) {
        Lancamento lancamento = lancamentoRepository.findById(codigo).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND));

        lancamentoRepository.delete(lancamento);
        return ResponseEntity.noContent().build();
    }
}
