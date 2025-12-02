package com.tecnosolutions.gui;

import javax.swing.*;

public class usuariod extends JFrame {

    public usuariod() {
        setTitle("Panel Usuario");
        setSize(400, 300);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        JLabel label = new JLabel("Bienvenido Usuario", SwingConstants.CENTER);
        add(label);
    } 
}