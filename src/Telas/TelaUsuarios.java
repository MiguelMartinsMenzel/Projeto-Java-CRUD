package Telas;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class TelaUsuarios extends JFrame {

    public TelaUsuarios() {
        setTitle("Usuários do Sistema");
        setSize(420, 300);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);

        DefaultTableModel modelo = new DefaultTableModel(new Object[]{"ID","Usuário"},0);
        JTable tabela = new JTable(modelo);

        modelo.addRow(new Object[]{1,"admin"});

        add(new JScrollPane(tabela));
        setVisible(true);
    }
}
