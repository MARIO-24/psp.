package com.tecnosolutions.gui;

import com.tecnosolutions.util.backuputil;
import javax.swing.*;

public class backup extends JFrame {

    public backup() {
        setTitle("Sistema de Backups");
        setSize(400, 200);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);

        JButton btnBackup = new JButton("Realizar Backup Ahora");
        btnBackup.addActionListener(e -> ejecutarBackup());

        add(btnBackup);

        setVisible(true);
    }

    private void ejecutarBackup() {
        String origen = JOptionPane.showInputDialog(this, "Ruta origen a copiar:");
        if (origen == null || origen.isEmpty()) return;

        String destino = "C:/centrocomputo_backups";

        boolean ok = backuputil.realizarBackup(origen, destino);

        if (ok)
            JOptionPane.showMessageDialog(this, "Backup realizado correctamente");
        else
            JOptionPane.showMessageDialog(this, "Error en el backup");
    }
}