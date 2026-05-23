
public class SistemaAtendimento {
    private ListaUsuarios usuarios;
    private FilaAtendimento fila;
    private int proximoIdPessoa;
    private int proximoIdUsuario;

    public SistemaAtendimento() {
        usuarios = new ListaUsuarios();
        fila = new FilaAtendimento();
        proximoIdPessoa = 1;
        proximoIdUsuario = 1;
        criarUsuariosIniciais();
    }

    private void criarUsuariosIniciais() {
        cadastrarAdministrador("admin", "123");
        cadastrarConsultor("consultor", "123");
    }

    public Usuario login(String nomeUsuario, String senha) {
        return usuarios.autenticar(nomeUsuario, senha);
    }

    public boolean cadastrarAdministrador(String nomeUsuario, String senha) {
        if (!usuarioValido(nomeUsuario, senha)) {
            return false;
        }
        usuarios.inserir(new Administrador(proximoIdUsuario++, nomeUsuario, senha));
        return true;
    }

    public boolean cadastrarConsultor(String nomeUsuario, String senha) {
        if (!usuarioValido(nomeUsuario, senha)) {
            return false;
        }
        usuarios.inserir(new Consultor(proximoIdUsuario++, nomeUsuario, senha));
        return true;
    }

    private boolean usuarioValido(String nomeUsuario, String senha) {
        return nomeUsuario != null && !nomeUsuario.trim().isEmpty()
                && senha != null && !senha.trim().isEmpty()
                && usuarios.buscarPorNome(nomeUsuario) == null;
    }

    public Pessoa cadastrarPessoa(String nome, String telefone, String email) {
        if (nome == null || nome.trim().isEmpty()) {
            return null;
        }
        Pessoa pessoa = new Pessoa(proximoIdPessoa++, nome, telefone, email);
        fila.inserir(pessoa);
        return pessoa;
    }

    public Pessoa atenderProximo() {
        return fila.atenderProximo();
    }

    public boolean removerPessoa(int id) {
        return fila.removerPorId(id);
    }

    public Pessoa consultarPessoa(int id) {
        return fila.buscarPorId(id);
    }

    public String listarFila() {
        return fila.listar();
    }

    public String listarUsuarios() {
        return usuarios.listar();
    }

    public int getTamanhoFila() {
        return fila.getTamanho();
    }
}
