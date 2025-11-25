package sistema.financeiro.api.lancamento;

import jakarta.persistence.*;
import lombok.Data;
import sistema.financeiro.api.categoria.Categoria;
import sistema.financeiro.api.pessoa.Pessoa;

import java.time.LocalDate;

@Data
@Entity
@Table(name = "lancamento")
public class Lancamento {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long codigo; //'codigo' para bater com o record

    private String descricao;
    private LocalDate dataVencimento;
    private Double valor;

    @Enumerated(EnumType.STRING)
    private TipoLancamento tipo;


    @ManyToOne //relacionamentos
    @JoinColumn(name = "codigo_categoria", nullable = false)
    private Categoria categoria;

    @ManyToOne
    @JoinColumn(name = "codigo_pessoa", nullable = false)
    private Pessoa pessoa;

    //metodo atualizar
    public void atualizarDados(DadosAtualizacaoLancamento dados) {
        if (dados.descricao() != null) {
            this.descricao = dados.descricao();
        }
        if (dados.dataVencimento() != null) {
            this.dataVencimento = dados.dataVencimento();
        }
        if (dados.valor() != null) {
            this.valor = dados.valor();
        }
        if (dados.tipo() != null) {
            this.tipo = dados.tipo();
        }
    }
}
