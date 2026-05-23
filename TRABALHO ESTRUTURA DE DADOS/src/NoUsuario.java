
public class NoUsuario {
    private Usuario usuario;
    private NoUsuario proximo;

    public NoUsuario(Usuario usuario) {
        this.usuario = usuario;
        this.proximo = null;
    }

    public Usuario getUsuario() { return usuario; }
    public void setUsuario(Usuario usuario) { this.usuario = usuario; }
    public NoUsuario getProximo() { return proximo; }
    public void setProximo(NoUsuario proximo) { this.proximo = proximo; }
}
