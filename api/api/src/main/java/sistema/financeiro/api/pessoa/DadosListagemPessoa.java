package sistema.financeiro.api.pessoa;

public record DadosListagemPessoa(
        Long codigo,
        String nome,
        boolean ativo
) {
    public DadosListagemPessoa(Pessoa pessoa) {
        this(pessoa.getCodigo(), pessoa.getNome(), pessoa.getAtivo());
    }
}
