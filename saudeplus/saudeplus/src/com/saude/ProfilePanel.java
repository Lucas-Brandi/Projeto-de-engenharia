package com.saude;
import javax.swing.*;
import java.awt.*;

public class ProfilePanel extends JPanel {
    private User user;
    private AppFrame frame;
    public ProfilePanel(AppFrame frame, User user, AppointmentManager manager){
        this.frame = frame; this.user=user;
        setLayout(new BorderLayout());
        setBorder(BorderFactory.createEmptyBorder(30,30,30,30));
        JLabel title = new JLabel("Meu perfil", SwingConstants.LEFT);
        title.setFont(new Font("SansSerif", Font.BOLD, 28));
        add(title, BorderLayout.NORTH);

        JPanel center = new JPanel(new GridLayout(1,2,20,20));
        JPanel left = new JPanel();
        left.setLayout(new BoxLayout(left, BoxLayout.Y_AXIS));
        left.add(new JLabel("[Avatar]")); left.add(Box.createVerticalStrut(10));
        JButton change = new JButton("Alterar foto"); left.add(change);
        center.add(left);

        JPanel right = new JPanel(); right.setLayout(new BoxLayout(right, BoxLayout.Y_AXIS));
        right.add(new JLabel("Nome: " + user.getName()));
        right.add(new JLabel("Cargo: " + user.getRole()));
        right.add(new JLabel("Email: " + user.getEmail()));
        right.add(Box.createVerticalStrut(10));
        JButton edit = new JButton("Editar Perfil");
        edit.addActionListener(e-> editProfile());
        right.add(edit);
        center.add(right);
        add(center, BorderLayout.CENTER);
    }

    private void editProfile(){
        JTextField name = new JTextField(user.getName());
        JTextField email = new JTextField(user.getEmail());
        Object[] f = {"Nome:", name, "Email:", email};
        int res = JOptionPane.showConfirmDialog(this, f, "Editar Perfil", JOptionPane.OK_CANCEL_OPTION);
        if(res==JOptionPane.OK_OPTION){
            user.setName(name.getText());
            user.setEmail(email.getText());
            user.save();
            JOptionPane.showMessageDialog(this, "Perfil salvo.");
        }
    }
}
