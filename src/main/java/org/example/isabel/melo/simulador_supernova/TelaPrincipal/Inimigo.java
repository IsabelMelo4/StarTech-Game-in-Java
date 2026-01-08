package org.example.isabel.melo.simulador_supernova.TelaPrincipal;

import javax.swing.*;
import java.awt.*;

public class Inimigo {

    private Image image;
    private int x, y;
    private int largura, altura;
    private boolean visivel;

    private static final int VELOCIDADE = 4;

    public Inimigo(int x, int y) {
        this.x = x;
        this.y = y;
        this.visivel = true;
        load();
    }

    private void load() {
        ImageIcon inimigo = new ImageIcon(
                getClass().getResource("/org/example/isabel/melo/simulador_supernova/naveInimiga.png")
        );
        image = inimigo.getImage();
        largura = image.getWidth(null);
        altura = image.getHeight(null);
    }

    public void update() {
        x -= VELOCIDADE;
        if (x + largura < 0) {
            visivel = false;
        }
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

    public boolean isVisivel() {
        return visivel;
    }

    public void setVisivel(boolean visivel) {
        this.visivel = visivel;
    }

    public Rectangle getBounds() {
        return new Rectangle(x, y, largura, altura);
    }
}
