package com.tecnosolutions.gui;

import com.tecnosolutions.model.usuario;
import com.tecnosolutions.service.autoservicio;

import javax.swing.*;

public class login extends JFrame {

    public login() {
        setTitle("Login");
        setSize(300, 200);
        setLayout(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JLabel l1 = new JLabel("Usuario:");
        l1.setBounds(30, 30, 80, 30);
        add(l1);

        JTextField tfUser = new JTextField();
        tfUser.setBounds(110, 30, 140, 30);
        add(tfUser);

        JLabel l2 = new JLabel("Contraseña:");
        l2.setBounds(30, 70, 100, 30);
        add(l2);

        JPasswordField tfPass = new JPasswordField();
        tfPass.setBounds(110, 70, 140, 30);
        add(tfPass);

        JButton btn = new JButton("Entrar");
        btn.setBounds(90, 120, 100, 30);
        add(btn);

        btn.addActionListener(e -> {
            autoservicio auth = new autoservicio();
            usuario u = auth.autenticar(
                    tfUser.getText(),
                    new String(tfPass.getPassword())
            );

            if (u != null) {
                dispose();

                switch (u.getRol().toLowerCase()) {
                    case "administrador":
                        new admind().setVisible(true);
                        break;

                    case "tecnico":
                        new tecnicod().setVisible(true);
                        break;

                    case "usuario":
                        new usuariod().setVisible(true);
                        break;

                    default:
                        JOptionPane.showMessageDialog(this,
                                "Rol no reconocido: " + u.getRol());
                }

            } else {
                JOptionPane.showMessageDialog(this,
                        "Usuario o contraseña incorrectos");
            }
        });
    }
}