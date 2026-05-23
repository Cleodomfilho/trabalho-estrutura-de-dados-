
public class NoPessoa {
    private Pessoa pessoa;
    private NoPessoa proximo;

    public NoPessoa(Pessoa pessoa) {
        this.pessoa = pessoa;
        this.proximo = null;
    }

    public Pessoa getPessoa() { return pessoa; }
    public void setPessoa(Pessoa pessoa) { this.pessoa = pessoa; }
    public NoPessoa getProximo() { return proximo; }
    public void setProximo(NoPessoa proximo) { this.proximo = proximo; }
}
