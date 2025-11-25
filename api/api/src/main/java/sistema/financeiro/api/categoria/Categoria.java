package sistema.financeiro.api.categoria;

import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
@Table(name = "categoria")
public class Categoria {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)

    private Long codigo;

    private String nome;

    public void atualizar(String nome) {
        if (nome != null) {
            this.setNome(nome);
        }
    }
}

