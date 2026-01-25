package org.example.isabel.melo.simulador_supernova.TelaPrincipal;

import javax.swing.*;
import java.awt.*;

public class Tiro {

    private Image image;
    private int x, y;
    private int largura, altura;
    private boolean visivel;

    private static final int LARGURA_TELA = 900;
    private static final int VELOCIDADE = 2;

    public Tiro(int x, int y) {
        this.x = x;
        this.y = y;
        this.visivel = true;
        load();
    }

    public void load() {
        ImageIcon municao = new ImageIcon(
                getClass().getResource("/org/example/isabel/melo/simulador_supernova/municao.png")
        );
        image = municao.getImage();
        largura = image.getWidth(null);
        altura = image.getHeight(null);
    }

    public void update() {
        x += VELOCIDADE;
        if (x > LARGURA_TELA) {
            visivel = false;
        }
    }

    public boolean isVisivel() {
        return visivel;
    }

    public void setVisivel(boolean visivel) {
        this.visivel = visivel;
    }

    public Image getImage() {
        return image;
    }

    public int getX() {
        return x;
    }

    public int getY() {
        return y;
    }



    //Cria um retangulo em volta da nave, quando o retangulo bater com o do player um
    //vai se anular a o outro, ele vai servir para as colisoes


    public Rectangle getBounds() {
        return new Rectangle(x, y, largura, altura);
    }
}
