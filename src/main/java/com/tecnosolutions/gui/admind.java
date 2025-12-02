package com.tecnosolutions.gui;

import javax.swing.*;
import java.awt.*;

public class admind extends JFrame {

	public admind() {
        setTitle("Panel Administrador");
        setSize(600, 450);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        setLayout(new BorderLayout());

        // PANEL PRINCIPAL: MONITORIZACIÓN
        add(new panel(), BorderLayout.CENTER);

        // PANEL INFERIOR: BOTONES
        JPanel panelBotones = new JPanel();
        panelBotones.setLayout(new FlowLayout());

        // Botón Gestión de Procesos
        JButton btnProcesos = new JButton("Gestión de Procesos");
        btnProcesos.addActionListener(e -> new manager().setVisible(true));
        panelBotones.add(btnProcesos);

        // Botón Sistema de Backups
        JButton btnBackup = new JButton("Sistema de Backups");
        btnBackup.addActionListener(e -> new backup().setVisible(true));
        panelBotones.add(btnBackup);

        // Añadir panel inferior
        add(panelBotones, BorderLayout.SOUTH);

        setVisible(true);
    }
}
