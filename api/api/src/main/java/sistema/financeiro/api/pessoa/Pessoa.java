package sistema.financeiro.api.pessoa;

import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
@Table(name = "pessoa")
public class Pessoa {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long codigo;

    private String nome;

    private Boolean ativo;

    public void atualizar(String nome, Boolean ativo) {
        if (nome != null) {
            this.setNome(nome);
        }
        if (ativo != null) {
            this.setAtivo(ativo);
        }
    }
}
