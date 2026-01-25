package org.example.isabel.melo.simulador_supernova.TelaFinal;

import org.example.isabel.melo.simulador_supernova.TelaPrincipal.TelaPrincipalFrame;

import javax.swing.*;

public class TelaFinalFrame extends JFrame{

    public TelaFinalFrame(){
        setTitle("Game Over");
        setSize(600, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        TelaFinalModel telaFinalModel = new TelaFinalModel();
        add(telaFinalModel);
        setVisible(true);


        telaFinalModel.getBtnJogarNovamente().addActionListener(e->jogarNovamente());
        telaFinalModel.getBtnsair().addActionListener(e->sair());

    }

    private void jogarNovamente(){
        new TelaPrincipalFrame();
        dispose();

    }

    private void sair(){
       System.exit(0);
    }




}


