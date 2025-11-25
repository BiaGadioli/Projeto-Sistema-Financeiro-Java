package sistema.financeiro.api.controller;

import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import sistema.financeiro.api.pessoa.DadosAtualizacaoPessoa;
import sistema.financeiro.api.pessoa.Pessoa;
import sistema.financeiro.api.pessoa.DadosCadastroPessoa;
import sistema.financeiro.api.pessoa.DadosListagemPessoa;
import sistema.financeiro.api.repository.LancamentoRepository;
import sistema.financeiro.api.repository.PessoaRepository;

@RestController //parte do http
@RequestMapping("/pessoa")
public class PessoaController { //repos que acessa o banco

    private final PessoaRepository pessoaRepository;
    private final LancamentoRepository lancamentoRepository;

    public PessoaController(PessoaRepository pessoaRepository, LancamentoRepository lancamentoRepository) {
        this.pessoaRepository = pessoaRepository;
        this.lancamentoRepository = lancamentoRepository;
    }

    @PostMapping //cria uma nova pessoa
    public ResponseEntity<Pessoa> cadastrar(@RequestBody @Valid DadosCadastroPessoa dados) {
        Pessoa pessoa = new Pessoa();
        pessoa.setNome(dados.nome());
        pessoa.setAtivo(dados.ativo());
        return ResponseEntity.status(HttpStatus.CREATED).body(pessoaRepository.save(pessoa));
    }

    @GetMapping // paginação, lista pessoas
    public ResponseEntity<Page<DadosListagemPessoa>> listar(Pageable paginacao) {
        Page<DadosListagemPessoa> lista = pessoaRepository.findAll(paginacao).map(DadosListagemPessoa::new);
        return ResponseEntity.ok(lista);
    }

    @GetMapping("/{codigo}") //busca as pessoas pelo codigo
    public ResponseEntity<Pessoa> buscarPorId(@PathVariable Long codigo) {
        Pessoa pessoa = pessoaRepository.findById(codigo).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Pessoa não encontrada"));
        return ResponseEntity.ok(pessoa);
    }

    @PutMapping("/{codigo}") //esse atualiza
    public ResponseEntity<Pessoa> atualizar(
            @PathVariable Long codigo, @RequestBody @Valid DadosAtualizacaoPessoa dados) {

        Pessoa pessoa = pessoaRepository.findById(codigo).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND));

        pessoa.atualizar(dados.nome(), dados.ativo());
        return ResponseEntity.ok(pessoaRepository.save(pessoa));
    }

    @Transactional //transação única
    @DeleteMapping("/{codigo}") //esse deleta
    public ResponseEntity<Void> deletar(@PathVariable Long codigo) {
        Pessoa pessoa = pessoaRepository.findById(codigo).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND));

        lancamentoRepository.deleteAllByPessoa(pessoa);
        pessoaRepository.delete(pessoa);
        return ResponseEntity.noContent().build();
    }
}
