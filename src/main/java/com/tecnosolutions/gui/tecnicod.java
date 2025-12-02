package com.tecnosolutions.gui;

import javax.swing.*;

public class tecnicod extends JFrame {

    public tecnicod() {
        setTitle("Panel Técnico");
        setSize(400, 300);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        JLabel label = new JLabel("Bienvenido Técnico", SwingConstants.CENTER);
        add(label);
    }
} 