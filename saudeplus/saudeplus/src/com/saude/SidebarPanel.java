package com.saude;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class SidebarPanel extends JPanel {
    public SidebarPanel(AppFrame frame, User user){
        setPreferredSize(new Dimension(200, getHeight()));
        setLayout(new BorderLayout());
        setBackground(new Color(250,250,250));

        JPanel top = new JPanel();
        top.setBackground(getBackground());
        top.setLayout(new FlowLayout(FlowLayout.LEFT));
        JLabel logo = new JLabel("<html><b>Saúde+</b></html>");
        logo.setBorder(BorderFactory.createEmptyBorder(10,10,10,10));
        top.add(logo);
        add(top, BorderLayout.NORTH);

        JPanel nav = new JPanel();
        nav.setBackground(getBackground());
        nav.setLayout(new GridLayout(0,1,0,10));
        nav.setBorder(BorderFactory.createEmptyBorder(20,10,20,10));

        JButton bHome = new JButton("Home");
        JButton bFuncs = new JButton("Funcionalidades");
        JButton bProfile = new JButton("Minha conta");
        JButton bSettings = new JButton("Configurações");

        bHome.addActionListener(e -> frame.show("home"));
        bFuncs.addActionListener(e -> frame.show("funcs"));
        bProfile.addActionListener(e -> frame.show("profile"));
        bSettings.addActionListener(e -> frame.show("settings"));

        nav.add(bHome); nav.add(bFuncs); nav.add(bProfile); nav.add(bSettings);
        add(nav, BorderLayout.CENTER);

        JPanel bottom = new JPanel(new BorderLayout());
        bottom.setBackground(getBackground());
        bottom.setBorder(BorderFactory.createEmptyBorder(10,10,10,10));
        JLabel name = new JLabel("<html><b>"+user.getName()+"</b><br/><small>"+user.getRole()+"</small></html>");
        bottom.add(name, BorderLayout.WEST);
        add(bottom, BorderLayout.SOUTH);
    }
}
