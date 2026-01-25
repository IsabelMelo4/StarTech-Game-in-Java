package org.example.isabel.melo.simulador_supernova.TelaFinal;

import javax.swing.*;
import java.awt.*;

public class TelaFinalModel extends  JPanel{

private JButton btnsair;
private JButton btnJogarNovamente;
private ImageIcon imagem;

public TelaFinalModel(){
    setLayout(new GridBagLayout());
    GridBagConstraints posicao = new GridBagConstraints();

    ImageIcon imagemDeFundo = new ImageIcon(getClass().getResource("/org/example/isabel/melo/simulador_supernova/gameover.png")
    );
    imagem = imagemDeFundo;

    btnsair = new JButton("sair");
    btnJogarNovamente = new JButton("jogar novamente");

    //personalização do botão de sair
    btnsair.setBackground(Color.DARK_GRAY);
    btnsair.setFont(new Font("Arial", Font.BOLD,16));
    btnsair.setForeground(Color.white);
    btnsair.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));
    btnsair.setFocusPainted(false);


    // posição do botão sair
    posicao.gridx = 0;
    posicao.gridy = 1;
    posicao.insets = new Insets(250, 0,0,0);
    add( btnsair, posicao);



    //personalização do botão jogar novamente
    btnJogarNovamente.setBackground(Color.DARK_GRAY);
    btnJogarNovamente.setFont(new Font("Arial", Font.BOLD,16));
    btnJogarNovamente.setForeground(Color.white);
    btnJogarNovamente.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));
    btnJogarNovamente.setFocusPainted(false);


    // posição do botão jogar novamente
    posicao.gridx = 0;
    posicao.gridy = 1;
    posicao.insets = new Insets(150, 0,0,0);
    add( btnJogarNovamente, posicao);

}


    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D graficos = (Graphics2D) g;
        graficos.drawImage(imagem.getImage(), 0, 0, getWidth(), getHeight(),  null);
    }


    public JButton getBtnsair() {
        return btnsair;
    }

    public JButton getBtnJogarNovamente() {
        return btnJogarNovamente;
    }

    public ImageIcon getImagem() {
        return imagem;
    }

    public void setBtnsair(JButton btnsair) {
        this.btnsair = btnsair;
    }

    public void setBtnJogarNovamente(JButton btnJogarNovamente) {
        this.btnJogarNovamente = btnJogarNovamente;
    }

    public void setImagem(ImageIcon imagem) {
        this.imagem = imagem;
    }
}
