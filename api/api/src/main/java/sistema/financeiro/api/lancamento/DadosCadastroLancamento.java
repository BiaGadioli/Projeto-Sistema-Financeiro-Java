package sistema.financeiro.api.lancamento;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.time.LocalDate;

public record DadosCadastroLancamento(

        @NotBlank
        String descricao,

        @NotNull
        LocalDate dataVencimento,

        @NotNull
        Double valor,

        @NotNull
        TipoLancamento tipo,

        @NotNull
        Long codigo_categoria,

        @NotNull
        Long codigo_pessoa
) {}
