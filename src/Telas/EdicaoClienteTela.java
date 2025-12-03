package Telas;

import javax.swing.*;
import java.awt.*;
import Model.Cliente;
import DAO.ClienteDAO;

public class EdicaoClienteTela extends JFrame {

    private JTextField campoNome, campoEmail, campoRua, campoCidade;
    private Cliente cliente;

    public EdicaoClienteTela(Cliente clienteOriginal) {
        this.cliente = clienteOriginal;

        setTitle("Editar Model.Cliente - ID " + cliente.getId());
        setSize(360, 240);
        setLocationRelativeTo(null);

        JPanel painel = new JPanel(new GridLayout(5, 2, 5, 5));
        painel.setBorder(BorderFactory.createEmptyBorder(10,10,10,10));

        painel.add(new JLabel("Nome:"));
        campoNome = new JTextField(cliente.getNome());
        painel.add(campoNome);

        painel.add(new JLabel("Email:"));
        campoEmail = new JTextField(cliente.getEmail());
        painel.add(campoEmail);

        painel.add(new JLabel("Rua:"));
        campoRua = new JTextField(cliente.getRua());
        painel.add(campoRua);

        painel.add(new JLabel("Cidade:"));
        campoCidade = new JTextField(cliente.getCidade());
        painel.add(campoCidade);

        JButton btnSalvar = new JButton("Salvar");
        painel.add(btnSalvar);
        JButton btnCancelar = new JButton("Cancelar");
        painel.add(btnCancelar);

        btnSalvar.addActionListener(e -> salvar());
        btnCancelar.addActionListener(e -> dispose());

        add(painel);
        setVisible(true);
    }

    private void salvar() {
        cliente.setNome(campoNome.getText());
        cliente.setEmail(campoEmail.getText());
        cliente.setRua(campoRua.getText());
        cliente.setCidade(campoCidade.getText());

        new ClienteDAO().atualizar(cliente);

        JOptionPane.showMessageDialog(this, "Model.Cliente atualizado com sucesso!");
        dispose();
    }
}
