package sistema.financeiro.api.lancamento;

import java.time.LocalDate;

public record DadosAtualizacaoLancamento(
        Long id,
        String descricao,
        LocalDate dataVencimento,
        Double valor,
        TipoLancamento tipo
) {}

