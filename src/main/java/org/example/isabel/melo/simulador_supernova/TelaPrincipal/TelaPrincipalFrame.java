package org.example.isabel.melo.simulador_supernova.TelaPrincipal;

import javax.swing.*;

public class TelaPrincipalFrame extends JFrame {
    public TelaPrincipalFrame() {
        setTitle("Supernova");
        setSize(600, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setVisible(true);

        TelaPrincipalModel telaPrincipalModel = new TelaPrincipalModel();
        add(telaPrincipalModel);

    }


    }

