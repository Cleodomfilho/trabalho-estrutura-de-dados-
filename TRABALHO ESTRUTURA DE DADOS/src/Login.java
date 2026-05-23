
import javax.swing.*;
import java.awt.*;

public class Login extends JFrame {
    private SistemaAtendimento sistema;
    private JTextField txtUsuario;
    private JPasswordField txtSenha;

    public Login(SistemaAtendimento sistema) {
        this.sistema = sistema;
        configurarJanela();
        montarTela();
    }

    private void configurarJanela() {
        setTitle("Login - Atendimento ao Público");
        setSize(420, 300);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setResizable(false);
    }

    private void montarTela() {
        JPanel fundo = new JPanel(new BorderLayout());
        fundo.setBorder(BorderFactory.createEmptyBorder(25, 30, 25, 30));
        fundo.setBackground(new Color(245, 247, 250));

        JLabel titulo = new JLabel("Sistema de Atendimento", SwingConstants.CENTER);
        titulo.setFont(new Font("Arial", Font.BOLD, 22));
        titulo.setForeground(new Color(45, 55, 72));
        fundo.add(titulo, BorderLayout.NORTH);

        JPanel formulario = new JPanel(new GridBagLayout());
        formulario.setBackground(Color.WHITE);
        formulario.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(220, 225, 230)),
                BorderFactory.createEmptyBorder(20, 20, 20, 20)
        ));

        GridBagConstraints c = new GridBagConstraints();
        c.insets = new Insets(8, 8, 8, 8);
        c.fill = GridBagConstraints.HORIZONTAL;

        adicionarLabel(formulario, "Usuário:", c, 0, 0);
        txtUsuario = new JTextField(18);
        adicionarCampo(formulario, txtUsuario, c, 1, 0);

        adicionarLabel(formulario, "Senha:", c, 0, 1);
        txtSenha = new JPasswordField(18);
        adicionarCampo(formulario, txtSenha, c, 1, 1);

        JButton btnEntrar = criarBotaoPrincipal("Entrar");
        btnEntrar.addActionListener(e -> realizarLogin());
        c.gridx = 0;
        c.gridy = 2;
        c.gridwidth = 2;
        formulario.add(btnEntrar, c);

        JLabel dica = new JLabel("admin/123  ou  consultor/123", SwingConstants.CENTER);
        dica.setFont(new Font("Arial", Font.PLAIN, 12));
        dica.setForeground(Color.GRAY);
        c.gridy = 3;
        formulario.add(dica, c);

        fundo.add(formulario, BorderLayout.CENTER);
        add(fundo);
    }

    private void adicionarLabel(JPanel painel, String texto, GridBagConstraints c, int x, int y) {
        c.gridx = x;
        c.gridy = y;
        c.gridwidth = 1;
        JLabel label = new JLabel(texto);
        label.setFont(new Font("Arial", Font.BOLD, 13));
        painel.add(label, c);
    }

    private void adicionarCampo(JPanel painel, JComponent campo, GridBagConstraints c, int x, int y) {
        c.gridx = x;
        c.gridy = y;
        c.gridwidth = 1;
        painel.add(campo, c);
    }

    private JButton criarBotaoPrincipal(String texto) {
        JButton botao = new JButton(texto);
        botao.setFont(new Font("Arial", Font.BOLD, 13));
        botao.setFocusPainted(false);
        return botao;
    }

    private void realizarLogin() {
        String usuario = txtUsuario.getText().trim();
        String senha = new String(txtSenha.getPassword());

        Usuario usuarioLogado = sistema.login(usuario, senha);

        if (usuarioLogado == null) {
            JOptionPane.showMessageDialog(this, "Usuário ou senha inválidos.", "Erro", JOptionPane.ERROR_MESSAGE);
            return;
        }

        new Interface(sistema, usuarioLogado).setVisible(true);
        dispose();
    }
}
