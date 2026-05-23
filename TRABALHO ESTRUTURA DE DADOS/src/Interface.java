// Trabalho de Estrutura de Dados e POO
// Tela principal do sistema de atendimento

import javax.swing.*;
import java.awt.*;

public class Interface extends JFrame {
    private SistemaAtendimento sistema;
    private Usuario usuarioLogado;
    private JTextArea areaFila;
    private JTextArea areaResultado;
    private JLabel lblTotalFila;

    public Interface(SistemaAtendimento sistema, Usuario usuarioLogado) {
        this.sistema = sistema;
        this.usuarioLogado = usuarioLogado;
        configurarJanela();
        montarTela();
        atualizarFila();
    }

    private void configurarJanela() {
        setTitle("Sistema de Atendimento - " + usuarioLogado.getTipo());
        setSize(900, 560);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setMinimumSize(new Dimension(820, 500));
    }

    private void montarTela() {
        JPanel fundo = new JPanel(new BorderLayout(10, 10));
        fundo.setBorder(BorderFactory.createEmptyBorder(12, 12, 12, 12));
        fundo.setBackground(new Color(245, 247, 250));

        fundo.add(criarCabecalho(), BorderLayout.NORTH);
        fundo.add(criarConteudo(), BorderLayout.CENTER);
        fundo.add(criarRodape(), BorderLayout.SOUTH);

        add(fundo);
    }

    private JPanel criarCabecalho() {
        JPanel cabecalho = new JPanel(new BorderLayout());
        cabecalho.setBackground(new Color(45, 55, 72));
        cabecalho.setBorder(BorderFactory.createEmptyBorder(12, 15, 12, 15));

        JLabel titulo = new JLabel("Gerenciamento de Atendimento ao Público");
        titulo.setFont(new Font("Arial", Font.BOLD, 18));
        titulo.setForeground(Color.WHITE);

        JLabel usuario = new JLabel("Logado: " + usuarioLogado.getNomeUsuario() + " | " + usuarioLogado.getTipo());
        usuario.setFont(new Font("Arial", Font.PLAIN, 13));
        usuario.setForeground(Color.WHITE);

        cabecalho.add(titulo, BorderLayout.WEST);
        cabecalho.add(usuario, BorderLayout.EAST);
        return cabecalho;
    }

    private JTabbedPane criarConteudo() {
        JTabbedPane abas = new JTabbedPane();
        abas.setFont(new Font("Arial", Font.BOLD, 13));

        abas.addTab("Fila", criarAbaFila());
        abas.addTab("Consulta", criarAbaConsulta());

        if (usuarioLogado.podeAlterarSistema()) {
            abas.addTab("Cadastros", criarAbaCadastros());
            abas.addTab("Atendimento", criarAbaAtendimento());
            abas.addTab("Usuários", criarAbaUsuarios());
        }

        return abas;
    }

    private JPanel criarAbaFila() {
        JPanel painel = new JPanel(new BorderLayout(10, 10));
        painel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        JPanel topo = new JPanel(new BorderLayout());
        lblTotalFila = new JLabel("Total na fila: 0");
        lblTotalFila.setFont(new Font("Arial", Font.BOLD, 14));

        JButton btnAtualizar = criarBotao("Atualizar fila");
        btnAtualizar.addActionListener(e -> atualizarFila());

        topo.add(lblTotalFila, BorderLayout.WEST);
        topo.add(btnAtualizar, BorderLayout.EAST);

        areaFila = criarAreaTexto();
        painel.add(topo, BorderLayout.NORTH);
        painel.add(new JScrollPane(areaFila), BorderLayout.CENTER);
        return painel;
    }

    private JPanel criarAbaConsulta() {
        JPanel painel = new JPanel(new BorderLayout(10, 10));
        painel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        JPanel formulario = new JPanel(new FlowLayout(FlowLayout.LEFT));
        JTextField txtId = new JTextField(8);
        JButton btnConsultar = criarBotao("Consultar pessoa");

        btnConsultar.addActionListener(e -> consultarPessoa(txtId.getText()));

        formulario.add(new JLabel("ID da pessoa:"));
        formulario.add(txtId);
        formulario.add(btnConsultar);

        areaResultado = criarAreaTexto();
        painel.add(formulario, BorderLayout.NORTH);
        painel.add(new JScrollPane(areaResultado), BorderLayout.CENTER);
        return painel;
    }

    private JPanel criarAbaCadastros() {
        JPanel painel = new JPanel(new GridBagLayout());
        painel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        JTextField txtNome = new JTextField(25);
        JTextField txtTelefone = new JTextField(25);
        JTextField txtEmail = new JTextField(25);
        JButton btnCadastrar = criarBotao("Cadastrar pessoa na fila");

        btnCadastrar.addActionListener(e -> {
            Pessoa pessoa = sistema.cadastrarPessoa(txtNome.getText(), txtTelefone.getText(), txtEmail.getText());

            if (pessoa == null) {
                mostrarErro("O nome da pessoa é obrigatório.");
                return;
            }

            limparCampos(txtNome, txtTelefone, txtEmail);
            atualizarFila();
            JOptionPane.showMessageDialog(this, "Pessoa cadastrada com sucesso:\n" + pessoa);
        });

        adicionarLinhaFormulario(painel, "Nome:", txtNome, 0);
        adicionarLinhaFormulario(painel, "Telefone:", txtTelefone, 1);
        adicionarLinhaFormulario(painel, "E-mail:", txtEmail, 2);
        adicionarBotaoFormulario(painel, btnCadastrar, 3);

        return painel;
    }

    private JPanel criarAbaAtendimento() {
        JPanel painel = new JPanel(new BorderLayout(10, 10));
        painel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        JTextArea texto = criarAreaTexto();
        texto.setText("Atender próximo: remove a primeira pessoa da fila.\n" +
                "Remover por ID: remove uma pessoa específica da fila.");

        JPanel botoes = new JPanel(new FlowLayout(FlowLayout.LEFT));
        JButton btnAtender = criarBotao("Atender próximo");
        JButton btnRemover = criarBotao("Remover pessoa por ID");

        btnAtender.addActionListener(e -> {
            Pessoa pessoa = sistema.atenderProximo();
            if (pessoa == null) {
                mostrarAviso("Não há pessoas na fila.");
            } else {
                texto.setText("Pessoa atendida:\n\n" + pessoa);
                atualizarFila();
            }
        });

        btnRemover.addActionListener(e -> removerPessoa());

        botoes.add(btnAtender);
        botoes.add(btnRemover);

        painel.add(botoes, BorderLayout.NORTH);
        painel.add(new JScrollPane(texto), BorderLayout.CENTER);
        return painel;
    }

    private JPanel criarAbaUsuarios() {
        JPanel painel = new JPanel(new BorderLayout(10, 10));
        painel.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));

        JPanel formulario = new JPanel(new FlowLayout(FlowLayout.LEFT));
        JTextField txtUsuario = new JTextField(12);
        JPasswordField txtSenha = new JPasswordField(12);
        JComboBox<String> cbTipo = new JComboBox<>(new String[]{"Administrador", "Consultor"});
        JButton btnCadastrar = criarBotao("Cadastrar usuário");
        JButton btnListar = criarBotao("Listar usuários");

        JTextArea areaUsuarios = criarAreaTexto();

        btnCadastrar.addActionListener(e -> {
            String nome = txtUsuario.getText().trim();
            String senha = new String(txtSenha.getPassword());
            boolean sucesso;

            if (cbTipo.getSelectedItem().equals("Administrador")) {
                sucesso = sistema.cadastrarAdministrador(nome, senha);
            } else {
                sucesso = sistema.cadastrarConsultor(nome, senha);
            }

            if (sucesso) {
                limparCampos(txtUsuario, txtSenha);
                areaUsuarios.setText(sistema.listarUsuarios());
                JOptionPane.showMessageDialog(this, "Usuário cadastrado com sucesso.");
            } else {
                mostrarErro("Dados inválidos ou nome de usuário já existente.");
            }
        });

        btnListar.addActionListener(e -> areaUsuarios.setText(sistema.listarUsuarios()));

        formulario.add(new JLabel("Usuário:"));
        formulario.add(txtUsuario);
        formulario.add(new JLabel("Senha:"));
        formulario.add(txtSenha);
        formulario.add(new JLabel("Tipo:"));
        formulario.add(cbTipo);
        formulario.add(btnCadastrar);
        formulario.add(btnListar);

        painel.add(formulario, BorderLayout.NORTH);
        painel.add(new JScrollPane(areaUsuarios), BorderLayout.CENTER);
        return painel;
    }

    private JPanel criarRodape() {
        JPanel rodape = new JPanel(new BorderLayout());
        rodape.setBackground(new Color(245, 247, 250));

        JLabel info = new JLabel("Interface");
        info.setFont(new Font("Arial", Font.PLAIN, 12));

        JButton btnSair = criarBotao("Sair");
        btnSair.addActionListener(e -> sair());

        rodape.add(info, BorderLayout.WEST);
        rodape.add(btnSair, BorderLayout.EAST);
        return rodape;
    }

    private JTextArea criarAreaTexto() {
        JTextArea area = new JTextArea();
        area.setEditable(false);
        area.setFont(new Font("Monospaced", Font.PLAIN, 13));
        area.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        return area;
    }

    private JButton criarBotao(String texto) {
        JButton botao = new JButton(texto);
        botao.setFont(new Font("Arial", Font.BOLD, 12));
        botao.setFocusPainted(false);
        return botao;
    }

    private void adicionarLinhaFormulario(JPanel painel, String label, JComponent campo, int linha) {
        GridBagConstraints c = new GridBagConstraints();
        c.insets = new Insets(8, 8, 8, 8);
        c.fill = GridBagConstraints.HORIZONTAL;

        c.gridx = 0;
        c.gridy = linha;
        c.anchor = GridBagConstraints.EAST;
        painel.add(new JLabel(label), c);

        c.gridx = 1;
        c.gridy = linha;
        c.anchor = GridBagConstraints.WEST;
        painel.add(campo, c);
    }

    private void adicionarBotaoFormulario(JPanel painel, JButton botao, int linha) {
        GridBagConstraints c = new GridBagConstraints();
        c.insets = new Insets(12, 8, 8, 8);
        c.gridx = 1;
        c.gridy = linha;
        c.anchor = GridBagConstraints.WEST;
        painel.add(botao, c);
    }

    private void atualizarFila() {
        if (areaFila != null) {
            lblTotalFila.setText("Total na fila: " + sistema.getTamanhoFila());
            areaFila.setText(sistema.listarFila());
        }
    }

    private void consultarPessoa(String valor) {
        try {
            int id = Integer.parseInt(valor.trim());
            Pessoa pessoa = sistema.consultarPessoa(id);
            areaResultado.setText(pessoa == null ? "Pessoa não encontrada na fila." : pessoa.toString());
        } catch (NumberFormatException e) {
            mostrarErro("Digite um ID válido.");
        }
    }

    private void removerPessoa() {
        String valor = JOptionPane.showInputDialog(this, "Informe o ID da pessoa que será removida:");
        if (valor == null) return;

        try {
            int id = Integer.parseInt(valor.trim());
            boolean removido = sistema.removerPessoa(id);
            JOptionPane.showMessageDialog(this, removido ? "Pessoa removida da fila." : "ID não encontrado.");
            atualizarFila();
        } catch (NumberFormatException e) {
            mostrarErro("Digite um ID válido.");
        }
    }

    private void limparCampos(JTextField... campos) {
        for (JTextField campo : campos) {
            campo.setText("");
        }
    }

    private void mostrarErro(String mensagem) {
        JOptionPane.showMessageDialog(this, mensagem, "Erro", JOptionPane.ERROR_MESSAGE);
    }

    private void mostrarAviso(String mensagem) {
        JOptionPane.showMessageDialog(this, mensagem, "Aviso", JOptionPane.WARNING_MESSAGE);
    }

    private void sair() {
        new Login(sistema).setVisible(true);
        dispose();
    }
}
