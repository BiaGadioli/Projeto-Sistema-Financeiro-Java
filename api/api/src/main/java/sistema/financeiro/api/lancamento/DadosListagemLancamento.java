package sistema.financeiro.api.lancamento;

public record DadosListagemLancamento(
        Long codigo,
        String descricao,
        Double valor
) {
    public DadosListagemLancamento(Lancamento lancamento) {
        this(
                lancamento.getCodigo(),
                lancamento.getDescricao(),
                lancamento.getValor()
        );
    }
}
