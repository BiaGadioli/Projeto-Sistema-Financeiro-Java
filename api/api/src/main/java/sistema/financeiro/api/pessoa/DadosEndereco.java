package sistema.financeiro.api.pessoa;

import jakarta.persistence.Embeddable;

@Embeddable //embutida
public record DadosEndereco(String logradouro,
                            String numero,
                            String bairro,
                            String cep,
                            String cidade,
                            String estado) {
}
