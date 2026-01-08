package org.example.isabel.melo.simulador_supernova.TelaPrincipal;

import javax.swing.*;
import java.awt.*;

public class TelaPrincipalController extends JFrame {
    public TelaPrincipalController() {
        setTitle("Supernova");
        setSize(600, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setVisible(true);

        TelaPrincipalModel telaPrincipalModel = new TelaPrincipalModel();
        add(telaPrincipalModel);

    }


    }

