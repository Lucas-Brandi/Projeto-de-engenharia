package com.saude;

import javax.swing.*;
import java.awt.*;

public class AppFrame extends JFrame {

    CardLayout cards = new CardLayout();
    JPanel cardPanel = new JPanel(cards);
    AppointmentManager manager;
    User user;

    // Guardamos o painel home para recriação
    private HomePanel homePanel;

    public AppFrame() {
        super("Saúde+ - Gerenciador de Agendamentos");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(1920, 720);
        setLocationRelativeTo(null);

        manager = new AppointmentManager();
        user = User.loadOrDefault();

        // Painéis iniciais
        homePanel = new HomePanel(this, manager);
        ProfilePanel profile = new ProfilePanel(this, user, manager);
        FuncionalidadesPanel funcs = new FuncionalidadesPanel(this, manager);
        SettingsPanel settings = new SettingsPanel(this);

        cardPanel.add(homePanel, "home");
        cardPanel.add(profile, "profile");
        cardPanel.add(funcs, "funcs");
        cardPanel.add(settings, "settings");

        getContentPane().setLayout(new BorderLayout());
        SidebarPanel sidebar = new SidebarPanel(this, user);

        getContentPane().add(sidebar, BorderLayout.WEST);
        getContentPane().add(cardPanel, BorderLayout.CENTER);
    }

    // ============================================
    // MÉTODO FUNDAMENTAL PARA ATUALIZAR O HOME
    // ============================================
    public void refreshHome() {

        // Remove o painel antigo
        cardPanel.remove(homePanel);

        // Cria um novo painel Home com os dados atualizados
        homePanel = new HomePanel(this, manager);

        // Adiciona novamente ao cardPanel
        cardPanel.add(homePanel, "home");

        // Mostra o home atualizado
        cards.show(cardPanel, "home");

        // Revalida e repinta (garante que aparece na tela)
        cardPanel.revalidate();
        cardPanel.repaint();
    }


    public void show(String name){
        cards.show(cardPanel, name);
    }
}


