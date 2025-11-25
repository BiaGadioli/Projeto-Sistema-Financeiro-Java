package sistema.financeiro.api.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import sistema.financeiro.api.pessoa.Pessoa;

//ponte entre o java e o bd
@Repository
public interface PessoaRepository extends JpaRepository<Pessoa, Long> {

}
