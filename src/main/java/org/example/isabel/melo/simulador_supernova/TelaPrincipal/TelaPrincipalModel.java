package org.example.isabel.melo.simulador_supernova.TelaPrincipal;

import org.example.isabel.melo.simulador_supernova.TelaFinal.TelaFinalFrame;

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


    private boolean telaFinalAberta = false;

    public TelaPrincipalModel() {
        setFocusable(true);
        requestFocusInWindow();



        imagemBackground = new ImageIcon(
                getClass().getResource("/org/example/isabel/melo/simulador_supernova/PrincipalB.png")
        );

        player = new Player();
        addKeyListener(new TecladoAdapter());

        inimigos = new ArrayList<>();
        inicializaInimigos();

        emJogo = true;

        timer = new Timer(5, this);
        timer.start();
    }

    private void inicializaInimigos() {
        for (int i = 0; i < 40; i++) {
            int x = (int) (Math.random() * 8000 + 1024);
            int y = (int) (Math.random() *800 + 80);
            inimigos.add(new Inimigo(x, y));
        }
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D graficos = (Graphics2D) g;

        if (emJogo == true) {
            graficos.drawImage(imagemBackground.getImage(), 0, 0, null);

            graficos.drawImage(
                    player.getImagem(),
                    player.getX(),
                    player.getY(),
                    this
            );

            List<Tiro> tiros = player.getTiros();
            for (int i = 0; i < tiros.size(); i++) {
                Tiro m = tiros.get(i);
                graficos.drawImage(m.getImage(), m.getX(), m.getY(), this);
            }

            for (int o = 0; o < inimigos.size(); o++) {
                Inimigo in = inimigos.get(o);
                in.load();
                graficos.drawImage(
                        in.getImage(),
                        in.getX(),
                        in.getY(),
                        this
                );
            }

        } else {

            if (!telaFinalAberta) {
                telaFinalAberta = true;

                JFrame frameAtual = (JFrame) SwingUtilities.getWindowAncestor(this);
                frameAtual.dispose();

                new TelaFinalFrame();
            }
            }


        }


    @Override
    public void actionPerformed(ActionEvent e) {

        player.update();

        List<Tiro> tiros = player.getTiros();
        for (int i = 0; i < tiros.size(); i++) {
            Tiro m = tiros.get(i);

            if (m.isVisivel()) {
                m.update();
            } else {
                tiros.remove(i);
            }
        }

        for (int o = 0; o < inimigos.size(); o++) {
            Inimigo in = inimigos.get(o);

            if (in.isVisivel()) {
                in.update();
            } else {
                inimigos.remove(o);
            }
        }

        checarColisoes();
        repaint();
    }

    public void checarColisoes() {

        Rectangle formaNave = player.getBounds();
        Rectangle formaInimigo;
        Rectangle formaTiro;

        for (int i = 0; i < inimigos.size(); i++) {
            Inimigo tempInimigo = inimigos.get(i);
            formaInimigo = tempInimigo.getBounds();

            if (formaNave.intersects(formaInimigo)) {
                player.setVisivel(false);
                tempInimigo.setVisivel(false);
                emJogo = false;
            }
        }

        List<Tiro> tiros = player.getTiros();
        for (int j = 0; j < tiros.size(); j++) {
            Tiro tempTiro = tiros.get(j);
            formaTiro = tempTiro.getBounds();

            for (int o = 0; o < inimigos.size(); o++) {
                Inimigo tempInimigo = inimigos.get(o);
                formaInimigo = tempInimigo.getBounds();

                if (formaTiro.intersects(formaInimigo)) {
                    tempInimigo.setVisivel(false);
                    tempTiro.setVisivel(false);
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
