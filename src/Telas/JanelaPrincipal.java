package Telas;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;
import Model.Cliente;
import Model.Produto;
import DAO.ClienteDAO;
import DAO.ProdutoDAO;

public class JanelaPrincipal extends JFrame {

    // Campos Model.Cliente
    private JTextField campoNomeCli, campoEmailCli, campoRuaCli, campoCidadeCli;
    private JTable tabelaClientes;
    private DefaultTableModel modeloClientes;

    // Campos Model.Produto
    private JTextField campoNomeProd, campoPrecoProd, campoCategoriaProd;
    private JTable tabelaProdutos;
    private DefaultTableModel modeloProdutos;

    public JanelaPrincipal() {
        setTitle("Sistema de Cadastro");
        setSize(800, 600);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());




        JMenuBar barra = new JMenuBar();
        JMenu menuArquivo = new JMenu("Arquivo");
        JMenuItem itemSair = new JMenuItem("Sair");
        itemSair.addActionListener(e -> System.exit(0));
        menuArquivo.add(itemSair);

        JMenu menuAdmin = new JMenu("Admin");
        JMenuItem itemUsuarios = new JMenuItem("Ver Usuários");
        itemUsuarios.addActionListener(e -> new TelaUsuarios());
        menuAdmin.add(itemUsuarios);

        barra.add(menuArquivo);
        barra.add(menuAdmin);
        setJMenuBar(barra);

        JTabbedPane abas = new JTabbedPane();

        JPanel painelCadCliente = new JPanel(new BorderLayout());
        JPanel formCli = new JPanel(new GridLayout(5, 2, 5, 5));
        formCli.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        campoNomeCli = new JTextField();
        campoEmailCli = new JTextField();
        campoRuaCli = new JTextField();
        campoCidadeCli = new JTextField();

        formCli.add(new JLabel("Nome:"));
        formCli.add(campoNomeCli);
        formCli.add(new JLabel("Email:"));
        formCli.add(campoEmailCli);
        formCli.add(new JLabel("Rua:"));
        formCli.add(campoRuaCli);
        formCli.add(new JLabel("Cidade:"));
        formCli.add(campoCidadeCli);

        JButton btnCadastrarCli = new JButton("Cadastrar Cliente");
        JButton btnLimparCli = new JButton("Limpar");
        JPanel botoesCli = new JPanel();
        botoesCli.add(btnCadastrarCli);
        botoesCli.add(btnLimparCli);

        painelCadCliente.add(formCli, BorderLayout.CENTER);
        painelCadCliente.add(botoesCli, BorderLayout.SOUTH);

        abas.add("Cadastro - Clientes", painelCadCliente);


        JPanel painelCadProd = new JPanel(new BorderLayout());
        JPanel formProd = new JPanel(new GridLayout(4, 2, 5, 5));
        formProd.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        campoNomeProd = new JTextField();
        campoPrecoProd = new JTextField();
        campoCategoriaProd = new JTextField();

        formProd.add(new JLabel("Nome:"));
        formProd.add(campoNomeProd);
        formProd.add(new JLabel("Preço:"));
        formProd.add(campoPrecoProd);
        formProd.add(new JLabel("Categoria:"));
        formProd.add(campoCategoriaProd);

        JButton btnCadastrarProd = new JButton("Cadastrar Produto");
        JButton btnLimparProd = new JButton("Limpar");
        JPanel botoesProd = new JPanel();
        botoesProd.add(btnCadastrarProd);
        botoesProd.add(btnLimparProd);

        painelCadProd.add(formProd, BorderLayout.CENTER);
        painelCadProd.add(botoesProd, BorderLayout.SOUTH);

        abas.add("Cadastro - Produtos", painelCadProd);


        modeloClientes = new DefaultTableModel(new Object[]{"ID", "Nome", "Email", "Rua", "Cidade"}, 0);
        tabelaClientes = new JTable(modeloClientes);
        JButton btnEditarCli = new JButton("Editar");
        JButton btnExcluirCli = new JButton("Excluir");
        JButton btnAtualizarCli = new JButton("Atualizar Lista");
        JPanel botoesListaCli = new JPanel();
        botoesListaCli.add(btnAtualizarCli);
        botoesListaCli.add(btnEditarCli);
        botoesListaCli.add(btnExcluirCli);
        JPanel painelListaCli = new JPanel(new BorderLayout());
        painelListaCli.add(new JScrollPane(tabelaClientes), BorderLayout.CENTER);
        painelListaCli.add(botoesListaCli, BorderLayout.SOUTH);
        abas.add("Lista - Clientes", painelListaCli);


        modeloProdutos = new DefaultTableModel(new Object[]{"ID", "Nome", "Preço", "Categoria"}, 0);
        tabelaProdutos = new JTable(modeloProdutos);
        JButton btnEditarProd = new JButton("Editar");
        JButton btnExcluirProd = new JButton("Excluir");
        JButton btnAtualizarProd = new JButton("Atualizar Lista");
        JPanel botoesListaProd = new JPanel();
        botoesListaProd.add(btnAtualizarProd);
        botoesListaProd.add(btnEditarProd);
        botoesListaProd.add(btnExcluirProd);
        JPanel painelListaProd = new JPanel(new BorderLayout());
        painelListaProd.add(new JScrollPane(tabelaProdutos), BorderLayout.CENTER);
        painelListaProd.add(botoesListaProd, BorderLayout.SOUTH);
        abas.add("Lista - Produtos", painelListaProd);

        getContentPane().add(abas);


        btnCadastrarCli.addActionListener(e -> cadastrarCliente());
        btnLimparCli.addActionListener(e -> limparCamposCliente());
        btnAtualizarCli.addActionListener(e -> carregarTabelaClientes());
        btnExcluirCli.addActionListener(e -> excluirCliente());
        btnEditarCli.addActionListener(e -> abrirEdicaoCliente());


        btnCadastrarProd.addActionListener(e -> cadastrarProduto());
        btnLimparProd.addActionListener(e -> limparCamposProduto());
        btnAtualizarProd.addActionListener(e -> carregarTabelaProdutos());
        btnExcluirProd.addActionListener(e -> excluirProduto());
        btnEditarProd.addActionListener(e -> abrirEdicaoProduto());


        carregarTabelaClientes();
        carregarTabelaProdutos();

        setVisible(true);
    }


    private void cadastrarCliente() {
        Cliente c = new Cliente();
        c.setNome(campoNomeCli.getText());
        c.setEmail(campoEmailCli.getText());
        c.setRua(campoRuaCli.getText());
        c.setCidade(campoCidadeCli.getText());

        new ClienteDAO().salvar(c);
        carregarTabelaClientes();
        limparCamposCliente();
        JOptionPane.showMessageDialog(this, "Cliente cadastrado!");
    }

    private void carregarTabelaClientes() {
        modeloClientes.setRowCount(0);
        List<Cliente> lista = new ClienteDAO().listar();
        for (Cliente c : lista) {
            modeloClientes.addRow(new Object[]{c.getId(), c.getNome(), c.getEmail(), c.getRua(), c.getCidade()});
        }
    }

    private void excluirCliente() {
        int linha = tabelaClientes.getSelectedRow();
        if (linha == -1) {
            JOptionPane.showMessageDialog(this, "Selecione um cliente.");
            return;
        }

        int id = (int) modeloClientes.getValueAt(linha, 0);

        int opcao = JOptionPane.showConfirmDialog(
                this,
                "Tem certeza que deseja excluir o Cliente?\nIsso não poderá ser desfeito.",
                "Confirmar Exclusão",
                JOptionPane.YES_NO_OPTION,
                JOptionPane.WARNING_MESSAGE
        );

        if (opcao == JOptionPane.YES_OPTION) {
            new ClienteDAO().excluir(id);
            carregarTabelaClientes();
            JOptionPane.showMessageDialog(this, "Cliente excluído!");
        }
    }


    private void abrirEdicaoCliente() {
        int linha = tabelaClientes.getSelectedRow();
        if (linha == -1) {
            JOptionPane.showMessageDialog(this, "Selecione um cliente.");
            return;
        }
        int id = (int) modeloClientes.getValueAt(linha, 0);
        List<Cliente> lista = new ClienteDAO().listar();
        for (Cliente c : lista) {
            if (c.getId() == id) {
                new EdicaoClienteTela(c);
                break;
            }
        }
    }

    private void limparCamposCliente() {
        campoNomeCli.setText("");
        campoEmailCli.setText("");
        campoRuaCli.setText("");
        campoCidadeCli.setText("");
    }


    private void cadastrarProduto() {
        Produto p = new Produto();
        p.setNome(campoNomeProd.getText());
        try {
            p.setPreco(Double.parseDouble(campoPrecoProd.getText()));
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Preço inválido!");
            return;
        }
        p.setCategoria(campoCategoriaProd.getText());

        new ProdutoDAO().salvar(p);
        carregarTabelaProdutos();
        limparCamposProduto();
        JOptionPane.showMessageDialog(this, "Produto cadastrado!");
    }

    private void carregarTabelaProdutos() {
        modeloProdutos.setRowCount(0);
        List<Produto> lista = new ProdutoDAO().listar();
        for (Produto p : lista) {
            modeloProdutos.addRow(new Object[]{p.getId(), p.getNome(), p.getPreco(), p.getCategoria()});
        }
    }

    private void excluirProduto() {
        int linha = tabelaProdutos.getSelectedRow();
        if (linha == -1) {
            JOptionPane.showMessageDialog(this, "Selecione um produto.");
            return;
        }

        int id = (int) modeloProdutos.getValueAt(linha, 0);

        int opcao = JOptionPane.showConfirmDialog(
                this,
                "Tem certeza que deseja excluir o Produto?\nIsso não poderá ser desfeito.",
                "Confirmar Exclusão",
                JOptionPane.YES_NO_OPTION,
                JOptionPane.WARNING_MESSAGE
        );

        if (opcao == JOptionPane.YES_OPTION) {
            new ProdutoDAO().excluir(id);
            carregarTabelaProdutos();
            JOptionPane.showMessageDialog(this, "Produto excluído!");
        }
    }


    private void abrirEdicaoProduto() {
        int linha = tabelaProdutos.getSelectedRow();
        if (linha == -1) {
            JOptionPane.showMessageDialog(this, "Selecione um produto.");
            return;
        }
        int id = (int) modeloProdutos.getValueAt(linha, 0);
        List<Produto> lista = new ProdutoDAO().listar();
        for (Produto p : lista) {
            if (p.getId() == id) {
                new EdicaoProdutoTela(p);
                break;
            }
        }
    }

    private void limparCamposProduto() {
        campoNomeProd.setText("");
        campoPrecoProd.setText("");
        campoCategoriaProd.setText("");
    }
}

