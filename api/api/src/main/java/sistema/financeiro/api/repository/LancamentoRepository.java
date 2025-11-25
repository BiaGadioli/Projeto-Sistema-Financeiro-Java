package sistema.financeiro.api.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import sistema.financeiro.api.lancamento.Lancamento;
import sistema.financeiro.api.pessoa.Pessoa;

@Repository
public interface LancamentoRepository extends JpaRepository<Lancamento, Long> {
    void deleteAllByPessoa(Pessoa pessoa);
}


