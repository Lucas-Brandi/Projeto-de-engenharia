package com.saude;

import javax.swing.*;
import javax.swing.table.*;
import javax.swing.event.*;
import java.awt.*;
import java.util.List;

public class HomePanel extends JPanel {

    private JTable table;
    private JTextField searchField;
    private TableRowSorter<TableModel> sorter;
    private AppointmentManager manager;

    public HomePanel(AppFrame frame, AppointmentManager manager) {

        this.manager = manager;

        setLayout(new BorderLayout());
        setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));

        // ===========================
        // TOPO COM FOTO + TÍTULO
        // ===========================
        JPanel top = new JPanel(new BorderLayout(10, 10));

        JLabel profile = new JLabel();
        profile.setPreferredSize(new Dimension(90, 90));
        profile.setBorder(BorderFactory.createLineBorder(Color.GRAY));


        JLabel title = new JLabel("Bem-vindo!!", SwingConstants.LEFT);
        title.setFont(new Font("SansSerif", Font.BOLD, 32));

        JPanel left = new JPanel(new FlowLayout(FlowLayout.LEFT));
        left.add(title);

        top.add(left, BorderLayout.WEST);
        add(top, BorderLayout.NORTH);


        // ===========================
        // SEARCH
        // ===========================
        searchField = new JTextField();
        searchField.setFont(new Font("SansSerif", Font.PLAIN, 16));
        searchField.setPreferredSize(new Dimension(200, 35));
        searchField.setBorder(BorderFactory.createTitledBorder("Pesquisar"));


        // ===========================
        // TABELA DINÂMICA
        // ===========================
        table = new JTable();
        table.setRowHeight(28);

        refreshTable(); // <--- agora funciona!

        sorter = new TableRowSorter<>(table.getModel());
        table.setRowSorter(sorter);


        // ===========================
        // SEARCH FUNCIONANDO
        // ===========================
        searchField.getDocument().addDocumentListener(new DocumentListener() {
            public void insertUpdate(DocumentEvent e) { filter(); }
            public void removeUpdate(DocumentEvent e) { filter(); }
            public void changedUpdate(DocumentEvent e) { filter(); }
        });

        JScrollPane scroll = new JScrollPane(table);

        JPanel center = new JPanel(new BorderLayout(10, 10));
        center.add(searchField, BorderLayout.NORTH);
        center.add(scroll, BorderLayout.CENTER);

        add(center, BorderLayout.CENTER);


        // ===========================
        // BOTÕES DE NAVEGAÇÃO
        // ===========================
        JPanel bottom = new JPanel();

        JButton btnFunctionalidades = new JButton("Funcionalidades");
        btnFunctionalidades.addActionListener(e -> frame.show("funcs"));

        JButton btnConfig = new JButton("Configurações");
        btnConfig.addActionListener(e -> frame.show("settings"));

        bottom.add(btnFunctionalidades);
        bottom.add(btnConfig);

        add(bottom, BorderLayout.SOUTH);
    }


    // ===========================
    // ATUALIZA A TABELA
    // ===========================
    public void refreshTable() {

        String[] cols = {
                "Médico", "Hospital", "Data", "Telefone", "Email", "Status"
        };

        List<Appointment> list = manager.all();
        Object[][] data = new Object[list.size()][6];

        for(int i = 0; i < list.size(); i++){
            Appointment a = list.get(i);
            data[i][0] = a.getDoctor();
            data[i][1] = a.getHospital();
            data[i][2] = a.getDate();
            data[i][3] = a.getPhone();
            data[i][4] = a.getEmail();
            data[i][5] = a.isTaken() ? "Ocupado" : "Disponível";
        }

        table.setModel(new DefaultTableModel(data, cols));
    }


    private void filter() {
        String text = searchField.getText();
        if (text.trim().isEmpty()) {
            sorter.setRowFilter(null);
        } else {
            sorter.setRowFilter(RowFilter.regexFilter("(?i)" + text));
        }
    }
}


