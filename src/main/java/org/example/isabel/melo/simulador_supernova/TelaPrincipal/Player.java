package org.example.isabel.melo.simulador_supernova.TelaPrincipal;

import javax.swing.*;
import java.awt.*;
import java.awt.event.KeyEvent;
import java.util.ArrayList;
import java.util.List;

public class Player {

    private int x,y;
    private int dx, dy;
    private Image imagem;
    private int altura, largura;
    private List<Tiro> tiros;
    private boolean isVisivel;




    public Player(){
        this.x = 100;
        this.y = 100;
        tiros = new ArrayList<>();
        isVisivel = true;
        load();

    }

    public void load(){
        ImageIcon nave = new ImageIcon( getClass().getResource("/org/example/isabel/melo/simulador_supernova/navePrincipal.png"));
        imagem = nave.getImage();
        altura = imagem.getHeight(null);
        largura = imagem.getWidth(null);

    }

    public void update(){
        x += dx;
        y += dy;

    }

    public void atirar(){
        this.tiros.add(new Tiro(x+largura, y+(altura/2)));
    }

    public Rectangle getBounds(){
        return new Rectangle(x,y, largura, altura);
    }


    public void keyPressed(KeyEvent tecla){
        int codigo = tecla.getKeyCode();

        if (codigo == KeyEvent.VK_SPACE) {
            atirar();
        }
        if (codigo == KeyEvent.VK_UP){
            dy=-3;
        }

        if (codigo == KeyEvent.VK_DOWN){
            dy=3;
        }

        if (codigo == KeyEvent.VK_LEFT){
            dx=-3;
        }

        if (codigo == KeyEvent.VK_RIGHT){
            dx=3;
        }

    }

    public void keyRelease(KeyEvent tecla){
        int codigo = tecla.getKeyCode();
        if (codigo == KeyEvent.VK_UP){
            dy=0;
        }

        if (codigo == KeyEvent.VK_DOWN){
            dy=0;
        }

        if (codigo == KeyEvent.VK_LEFT){
            dx=0;
        }

        if (codigo == KeyEvent.VK_RIGHT){
            dx=0;
        }

    }

    public boolean isVisivel() {
        return isVisivel;
    }

    public void setVisivel(boolean visivel) {
        isVisivel = visivel;
    }

    public int getX() {
        return x;
    }

    public int getY() {
        return y;
    }

    public int getDx() {
        return dx;
    }

    public int getDy() {
        return dy;
    }

    public Image getImagem() {
        return imagem;
    }

    public int getAltura() {
        return altura;
    }

    public int getLargura() {
        return largura;
    }

    public void setX(int x) {
        this.x = x;
    }

    public void setY(int y) {
        this.y = y;
    }

    public void setDx(int dx) {
        this.dx = dx;
    }

    public void setDy(int dy) {
        this.dy = dy;
    }

    public void setImagem(Image imagem) {
        this.imagem = imagem;
    }

    public void setAltura(int altura) {
        this.altura = altura;
    }

    public void setLargura(int largura) {
        this.largura = largura;
    }

    public List<Tiro> getTiros() {
        return tiros;
    }

    public void setTiros(List<Tiro> tiros) {
        this.tiros = tiros;
    }
}
