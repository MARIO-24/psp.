package com.tecnosolutions.gui;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.io.BufferedReader;
import java.io.InputStreamReader;

public class manager extends JFrame {

    private JTable table;
    private DefaultTableModel model;

    public manager() {
        setTitle("GestiÃ³n de Procesos");
        setSize(600, 400);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);

        model = new DefaultTableModel();
        model.addColumn("PID");
        model.addColumn("Nombre");

        table = new JTable(model);

        JButton btnRefresh = new JButton("Actualizar Procesos");
        JButton btnKill = new JButton("Terminar Proceso");

        btnRefresh.addActionListener(e -> cargarProcesos());
        btnKill.addActionListener(e -> terminarProceso());

        JPanel panelBotones = new JPanel();
        panelBotones.add(btnRefresh);
        panelBotones.add(btnKill);

        add(new JScrollPane(table), BorderLayout.CENTER);
        add(panelBotones, BorderLayout.SOUTH);

        cargarProcesos();
    }

    private void cargarProcesos() {
        model.setRowCount(0);

        try {
            Process process = Runtime.getRuntime().exec("tasklist");
            BufferedReader reader = new BufferedReader(
                    new InputStreamReader(process.getInputStream())
            );

            String linea;

            while ((linea = reader.readLine()) != null) {
                if (linea.contains(".exe")) {

                    String nombre = linea.substring(0, 25).trim();
                    String pid = linea.substring(25, 35).trim();

                    model.addRow(new Object[]{pid, nombre});
                }
            }

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error cargando procesos");
            e.printStackTrace();
        }
    }

    private void terminarProceso() {
        int fila = table.getSelectedRow();

        if (fila == -1) {
            JOptionPane.showMessageDialog(this, "Selecciona un proceso");
            return;
        }

        String pid = model.getValueAt(fila, 0).toString();

        try {
            Runtime.getRuntime().exec("taskkill /PID " + pid + " /F");
            JOptionPane.showMessageDialog(this, "Proceso terminado");
            cargarProcesos();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "No se pudo terminar el proceso");
        }
    }
}