package Telas;

import javax.swing.*;
import java.awt.*;
import DAO.ClienteDAO;
import DAO.ProdutoDAO;

public class LoginTela extends JFrame {

    private JTextField campoUsuario;
    private JPasswordField campoSenha;

    public LoginTela() {
        setTitle("Login do Sistema");
        setSize(350, 180);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel painel = new JPanel(new GridLayout(3, 2, 5, 5));
        painel.setBorder(BorderFactory.createEmptyBorder(10,10,10,10));

        painel.add(new JLabel("Usuário:"));
        campoUsuario = new JTextField();
        painel.add(campoUsuario);

        painel.add(new JLabel("Senha:"));
        campoSenha = new JPasswordField();
        painel.add(campoSenha);

        JButton btnEntrar = new JButton("Entrar");
        painel.add(btnEntrar);

        JButton btnCancelar = new JButton("Cancelar");
        painel.add(btnCancelar);

        btnEntrar.addActionListener(e -> validarLogin());
        btnCancelar.addActionListener(e -> System.exit(0));

        getContentPane().add(painel);
        setVisible(true);
    }

    private void validarLogin() {
        String usuario = campoUsuario.getText();
        String senha = new String(campoSenha.getPassword());

        if(usuario.equals("admin") && senha.equals("12345")) {
            dispose();
            new JanelaPrincipal().setVisible(true);
        } else {
            JOptionPane.showMessageDialog(this, "Usuário ou senha incorretos!");
        }
    }
}
