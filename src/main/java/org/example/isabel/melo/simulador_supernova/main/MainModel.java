package org.example.isabel.melo.simulador_supernova.main;

import javax.swing.*;
import java.awt.*;

public class MainModel extends JPanel {

    private Image imagemLogo;
    private Image imagem;
    private JButton button;



    public MainModel() {
        setLayout(new GridBagLayout());
        GridBagConstraints posicao = new GridBagConstraints();



        ImageIcon imagemDeFundo = new ImageIcon(getClass().getResource("/org/example/isabel/melo/simulador_supernova/Main.png")
        );
        imagem = imagemDeFundo.getImage();
        button = new JButton("Entrar");


        //personalização do botão
        button.setBackground(Color.DARK_GRAY);
        button.setFont(new Font("Arial", Font.BOLD,16));
        button.setForeground(Color.white);
        button.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));
        button.setFocusPainted(false);


        // posição do botão
        posicao.gridx = 0;
        posicao.gridy = 1;
        posicao.insets = new Insets(250, 0,0,0);
        add(button, posicao);
    }


    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D graficos = (Graphics2D) g;
        graficos.drawImage(imagem, 0, 0, getWidth(), getHeight(),  null);
    }





    public Image getImagemLogo() {
        return imagemLogo;
    }

    public void setImagemLogo(Image imagemLogo) {
        this.imagemLogo = imagemLogo;
    }

    public Image getImagem() {
        return imagem;
    }

    public JButton getButton() {
        return button;
    }

    public void setImagem(Image imagem) {
        this.imagem = imagem;
    }

    public void setButton(JButton button) {
        this.button = button;
    }
}
