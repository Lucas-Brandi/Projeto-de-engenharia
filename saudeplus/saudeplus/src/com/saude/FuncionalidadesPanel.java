package com.saude;

import javax.swing.*;
import javax.swing.table.*;
import java.awt.*;
import java.util.List;

public class FuncionalidadesPanel extends JPanel {

    private JTable table;
    private JTextField search;
    private TableRowSorter<TableModel> sorter;

    private AppointmentManager manager;
    private AppFrame frame;

    public FuncionalidadesPanel(AppFrame frame, AppointmentManager manager){
        this.frame = frame;
        this.manager = manager;

        setLayout(new BorderLayout());
        setBorder(BorderFactory.createEmptyBorder(20,20,20,20));

        //---------------------------------------------------------
        // TÍTULO + FOTO PERFIL
        //---------------------------------------------------------
        JPanel top = new JPanel(new BorderLayout());

        JLabel title = new JLabel("Gerenciamento de Agendamentos");
        title.setFont(new Font("SansSerif", Font.BOLD, 26));
        top.add(title, BorderLayout.WEST);

        //---------------------------------------------------------
        // SEARCH
        //---------------------------------------------------------
        search = new JTextField();
        search.setPreferredSize(new Dimension(200, 35));
        search.setBorder(BorderFactory.createTitledBorder("Pesquisar"));
        search.getDocument().addDocumentListener(new javax.swing.event.DocumentListener() {
            public void insertUpdate(javax.swing.event.DocumentEvent e) { filtrar(); }
            public void removeUpdate(javax.swing.event.DocumentEvent e) { filtrar(); }
            public void changedUpdate(javax.swing.event.DocumentEvent e) { filtrar(); }
        });


        //---------------------------------------------------------
        // TABELA ESTÁTICA
        //---------------------------------------------------------
        table = new JTable();
        table.setRowHeight(28);

        refreshTable();

        sorter = new TableRowSorter<>(table.getModel());
        table.setRowSorter(sorter);

        JScrollPane scroll = new JScrollPane(table);

        JPanel center = new JPanel(new BorderLayout(10,10));
        center.add(search, BorderLayout.NORTH);
        center.add(scroll, BorderLayout.CENTER);
        add(center, BorderLayout.CENTER);



        // Botão de Adicionar
        JButton addBtn = new JButton("Adicionar Agendamento");
        addBtn.setPreferredSize(new Dimension(200, 40));
        addBtn.addActionListener(e -> adicionar());

        JPanel bottom = new JPanel(new FlowLayout(FlowLayout.LEFT));
        bottom.add(addBtn);

        add(bottom, BorderLayout.SOUTH);
    }

    // Atualizar tabela
    public void refreshTable(){
        String[] cols = {"Médico", "Hospital", "Data", "Telefone", "Email", "Status"};

        List<Appointment> list = manager.all();
        Object[][] data = new Object[list.size()][6];

        for(int i=0; i<list.size(); i++){
            Appointment a = list.get(i);
            data[i][0] = a.getDoctor();
            data[i][1] = a.getHospital();
            data[i][2] = a.getDate();
            data[i][3] = a.getPhone();
            data[i][4] = a.getEmail();
            data[i][5] = a.isTaken() ? "Lotado" : "Não Lotado";
        }

        table.setModel(new DefaultTableModel(data, cols){
            @Override
            public boolean isCellEditable(int row, int column){
                return false; // tabela realmente estática
            }
        });
    }


    private void adicionar(){
        JTextField f1 = new JTextField();
        JTextField f2 = new JTextField();
        JTextField f3 = new JTextField();
        JTextField f4 = new JTextField();
        JTextField f5 = new JTextField();

        Object[] fields = {
                "Nome do Médico:", f1,
                "Hospital:", f2,
                "Data (YYYY-MM-DD):", f3,
                "Telefone:", f4,
                "Email:", f5
        };

        int option = JOptionPane.showConfirmDialog(this, fields, "Novo Agendamento", JOptionPane.OK_CANCEL_OPTION);

        if(option == JOptionPane.OK_OPTION){
            manager.add(new Appointment(
                    f1.getText(),
                    f2.getText(),
                    f3.getText(),
                    f4.getText(),
                    f5.getText(),
                    false
            ));
            refreshTable();     // atualiza funcionalidades
            frame.refreshHome(); // atualiza a Home
        }
    }

    //filtro de pesquisa
    private void filtrar(){
        String text = search.getText();
        if(text.trim().isEmpty()){
            sorter.setRowFilter(null);
        } else{
            sorter.setRowFilter(RowFilter.regexFilter("(?i)" + text));
        }
    }
}


