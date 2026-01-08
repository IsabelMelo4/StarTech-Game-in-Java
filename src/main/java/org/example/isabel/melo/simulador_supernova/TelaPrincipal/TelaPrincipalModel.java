package org.example.isabel.melo.simulador_supernova.TelaPrincipal;

import org.example.isabel.melo.simulador_supernova.TelaFinal.TelaFinalController;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;
import java.util.List;

public class TelaPrincipalModel extends JPanel implements ActionListener {

    private ImageIcon imagemBackground;
    private Player player;
    private Timer timer;
    private List<Inimigo> inimigos;
    private boolean emJogo;

    public TelaPrincipalModel() {
        setFocusable(true);
        setDoubleBuffered(true);

        imagemBackground = new ImageIcon(
                getClass().getResource("/org/example/isabel/melo/simulador_supernova/PrincipalB.png")
        );

        player = new Player();
        addKeyListener(new TecladoAdapter());

        inimigos = new ArrayList<>();
        inicializaInimigos();

        emJogo = true;

        timer = new Timer(16, this); // ~60 FPS
        timer.start();
    }

    private void inicializaInimigos() {
        for (int i = 0; i < 40; i++) {
            int x = (int) (Math.random() * 8000 + 1024);
            int y = (int) (Math.random() * 650 + 30);
            inimigos.add(new Inimigo(x, y));
        }
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2 = (Graphics2D) g;

        g2.drawImage(imagemBackground.getImage(), 0, 0, getWidth(), getHeight(), null);

        if (emJogo) {
            g2.drawImage(player.getImagem(), player.getX(), player.getY(), this);

            for (Tiro t : player.getTiros()) {
                g2.drawImage(t.getImage(), t.getX(), t.getY(), this);
            }

            for (Inimigo in : inimigos) {
                g2.drawImage(in.getImage(), in.getX(), in.getY(), this);
            }
        }
    }

    @Override
    public void actionPerformed(ActionEvent e) {

        if (!emJogo) {
            timer.stop();
            new TelaFinalController();
            return;
        }

        player.update();

        // Atualiza tiros
        List<Tiro> tiros = player.getTiros();
        for (int i = tiros.size() - 1; i >= 0; i--) {
            Tiro t = tiros.get(i);
            t.update();
            if (!t.isVisivel()) {
                tiros.remove(i);
            }
        }

        // Atualiza inimigos
        for (int i = inimigos.size() - 1; i >= 0; i--) {
            Inimigo in = inimigos.get(i);
            in.update();
            if (!in.isVisivel()) {
                inimigos.remove(i);
            }
        }

        checarColisao();
        repaint();
    }

    private void checarColisao() {
        Rectangle formaNave = player.getBounds();

        // Nave x inimigo
        for (Inimigo inimigo : inimigos) {
            if (formaNave.intersects(inimigo.getBounds())) {
                player.setVisivel(false);
                inimigo.setVisivel(false);
                emJogo = false;
                return;
            }
        }

        // Tiro x inimigo
        List<Tiro> tiros = player.getTiros();
        for (Tiro tiro : tiros) {
            Rectangle formaTiro = tiro.getBounds();

            for (Inimigo inimigo : inimigos) {
                if (formaTiro.intersects(inimigo.getBounds())) {
                    inimigo.setVisivel(false);
                    tiro.setVisivel(false);
                    break;
                }
            }
        }
    }

    private class TecladoAdapter extends KeyAdapter {

        @Override
        public void keyPressed(KeyEvent e) {
            player.keyPressed(e);
        }

        @Override
        public void keyReleased(KeyEvent e) {
            player.keyRelease(e);
        }
    }
}
