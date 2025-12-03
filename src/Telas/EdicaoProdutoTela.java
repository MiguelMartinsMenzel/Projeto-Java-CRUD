package Telas;

import DAO.ProdutoDAO;
import Model.Produto;

import javax.swing.*;
import java.awt.*;

public class EdicaoProdutoTela extends JFrame {

    private JTextField campoNome, campoPreco, campoCategoria;
    private Produto produto;

    public EdicaoProdutoTela(Produto produtoOriginal) {
        this.produto = produtoOriginal;

        setTitle("Editar Model.Produto - ID " + produto.getId());
        setSize(360, 220);
        setLocationRelativeTo(null);

        JPanel painel = new JPanel(new GridLayout(4, 2, 5, 5));
        painel.setBorder(BorderFactory.createEmptyBorder(10,10,10,10));

        painel.add(new JLabel("Nome:"));
        campoNome = new JTextField(produto.getNome());
        painel.add(campoNome);

        painel.add(new JLabel("Preço:"));
        campoPreco = new JTextField(String.valueOf(produto.getPreco()));
        painel.add(campoPreco);

        painel.add(new JLabel("Categoria:"));
        campoCategoria = new JTextField(produto.getCategoria());
        painel.add(campoCategoria);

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
        produto.setNome(campoNome.getText());
        try {
            produto.setPreco(Double.parseDouble(campoPreco.getText()));
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Preço inválido!");
            return;
        }
        produto.setCategoria(campoCategoria.getText());

        new ProdutoDAO().atualizar(produto);

        JOptionPane.showMessageDialog(this, "Model.Produto atualizado com sucesso!");
        dispose();
    }
}
