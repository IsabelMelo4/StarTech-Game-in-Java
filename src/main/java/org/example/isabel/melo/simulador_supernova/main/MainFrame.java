package org.example.isabel.melo.simulador_supernova.main;

import org.example.isabel.melo.simulador_supernova.TelaPrincipal.TelaPrincipalController;
import org.example.isabel.melo.simulador_supernova.TelaPrincipal.TelaPrincipalModel;

import javax.swing.*;
import java.awt.*;

public class MainFrame extends JFrame{

    public MainFrame(){
        setTitle("Inicio");
        setSize(600, 600);//tamanho da janela
        setLocationRelativeTo(null); //modificar o tamanho da janela
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        MainModel model = new MainModel(); // cria as animaçoẽs que estão no model
        add(model);
        setVisible(true);

        model.getButton().addActionListener(e->entrar());

    }

    private void entrar(){
        new TelaPrincipalController();
        dispose();

    }

    public static void main(String[] args) {
        new MainFrame();
    }

}
