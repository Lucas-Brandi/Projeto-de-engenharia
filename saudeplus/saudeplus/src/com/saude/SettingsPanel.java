package com.saude;
import javax.swing.*;
import java.awt.*;
public class SettingsPanel extends JPanel {
    private AppFrame frame;
    public SettingsPanel(AppFrame frame){
        this.frame = frame;
        setLayout(new BorderLayout());
        setBorder(BorderFactory.createEmptyBorder(30,30,30,30));
        JLabel title = new JLabel("Configurações", SwingConstants.LEFT);
        title.setFont(new Font("SansSerif", Font.BOLD, 28));
        add(title, BorderLayout.NORTH);
        JPanel center = new JPanel();
        center.setLayout(new BoxLayout(center, BoxLayout.Y_AXIS));
        JCheckBox c1 = new JCheckBox("Ativar notificações por email");
        center.add(c1);
        center.add(Box.createVerticalStrut(10));
        JButton save = new JButton("Salvar configurações");
        save.addActionListener(e-> JOptionPane.showMessageDialog(this, "Configurações salvas (simulação)." ));
        center.add(save);
        add(center, BorderLayout.CENTER);
    }
}
