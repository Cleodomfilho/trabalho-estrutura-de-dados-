// Trabalho de Estrutura de Dados e POO
// Sistema simples de fila de atendimento

public class ListaUsuarios {
    private NoUsuario inicio;
    private int tamanho;

    public ListaUsuarios() {
        this.inicio = null;
        this.tamanho = 0;
    }

    public boolean estaVazia() {
        return inicio == null;
    }

    public int getTamanho() {
        return tamanho;
    }

    public void inserir(Usuario usuario) {
        NoUsuario novo = new NoUsuario(usuario);
        if (estaVazia()) {
            inicio = novo;
        } else {
            NoUsuario atual = inicio;
            while (atual.getProximo() != null) {
                atual = atual.getProximo();
            }
            atual.setProximo(novo);
        }
        tamanho++;
    }

    public Usuario autenticar(String nomeUsuario, String senha) {
        NoUsuario atual = inicio;
        while (atual != null) {
            Usuario usuario = atual.getUsuario();
            if (usuario.login(nomeUsuario, senha)) {
                return usuario;
            }
            atual = atual.getProximo();
        }
        return null;
    }

    public Usuario buscarPorNome(String nomeUsuario) {
        NoUsuario atual = inicio;
        while (atual != null) {
            if (atual.getUsuario().getNomeUsuario().equalsIgnoreCase(nomeUsuario)) {
                return atual.getUsuario();
            }
            atual = atual.getProximo();
        }
        return null;
    }

    public String listar() {
        if (estaVazia()) {
            return "Nenhum usuário cadastrado.";
        }

        StringBuilder sb = new StringBuilder();
        NoUsuario atual = inicio;
        while (atual != null) {
            sb.append(atual.getUsuario()).append("\n");
            atual = atual.getProximo();
        }
        return sb.toString();
    }
}
