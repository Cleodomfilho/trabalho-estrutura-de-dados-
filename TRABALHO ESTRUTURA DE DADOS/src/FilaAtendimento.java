
public class FilaAtendimento {
    private NoPessoa inicio;
    private NoPessoa fim;
    private int tamanho;

    public FilaAtendimento() {
        this.inicio = null;
        this.fim = null;
        this.tamanho = 0;
    }

    public boolean estaVazia() {
        return inicio == null;
    }

    public int getTamanho() {
        return tamanho;
    }

    public void inserir(Pessoa pessoa) {
        NoPessoa novo = new NoPessoa(pessoa);
        if (estaVazia()) {
            inicio = novo;
            fim = novo;
        } else {
            fim.setProximo(novo);
            fim = novo;
        }
        tamanho++;
    }

    public Pessoa atenderProximo() {
        if (estaVazia()) {
            return null;
        }
        Pessoa pessoaAtendida = inicio.getPessoa();
        inicio = inicio.getProximo();
        if (inicio == null) {
            fim = null;
        }
        tamanho--;
        return pessoaAtendida;
    }

    public boolean removerPorId(int id) {
        if (estaVazia()) {
            return false;
        }

        if (inicio.getPessoa().getId() == id) {
            atenderProximo();
            return true;
        }

        NoPessoa anterior = inicio;
        NoPessoa atual = inicio.getProximo();

        while (atual != null) {
            if (atual.getPessoa().getId() == id) {
                anterior.setProximo(atual.getProximo());
                if (atual == fim) {
                    fim = anterior;
                }
                tamanho--;
                return true;
            }
            anterior = atual;
            atual = atual.getProximo();
        }
        return false;
    }

    public Pessoa buscarPorId(int id) {
        NoPessoa atual = inicio;
        while (atual != null) {
            if (atual.getPessoa().getId() == id) {
                return atual.getPessoa();
            }
            atual = atual.getProximo();
        }
        return null;
    }

    public String listar() {
        if (estaVazia()) {
            return "Fila vazia.";
        }

        StringBuilder sb = new StringBuilder();
        NoPessoa atual = inicio;
        int posicao = 1;

        while (atual != null) {
            sb.append(posicao).append("º - ").append(atual.getPessoa()).append("\n");
            atual = atual.getProximo();
            posicao++;
        }
        return sb.toString();
    }
}
