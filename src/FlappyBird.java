import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;
import java.util.Random;

public class FlappyBird {
    public static void main(String[] args) throws Exception {
        int bw = 360;
        int bh = 640;

        JFrame fr = new JFrame("Flappy Bird");
        fr.setSize(bw, bh);
        fr.setLocationRelativeTo(null);
        fr.setResizable(false);
        fr.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        app ap = new app();
        fr.add(ap);
        fr.pack();
        ap.requestFocus();
        fr.setVisible(true);

    }
    public static class app extends JPanel implements ActionListener, KeyListener{
        int bw = 360;
        int bh = 640;

        Image bg;
        Image bi;
        Image tp;
        Image bp;

        int bx = bw/8;
        int by = bh/2;
        int brw = 34;
        int brh = 24;

        @Override
        public void actionPerformed(ActionEvent e) {
            move();
            repaint();
            if (go){
                plp.stop();
                gl.stop();
            }
        }

        @Override
        public void keyTyped(KeyEvent e) {

        }

        @Override
        public void keyPressed(KeyEvent e) {
            if (e.getKeyCode() == KeyEvent.VK_SPACE) {
                vy = -10;
                if (go){
                    bird.y = by;
                    vy = 0;
                    pipes.clear();
                    sc = 0;
                    go = false;
                    gl.start();
                    plp.start();
                }
            }
        }
        @Override
        public void keyReleased(KeyEvent e) {

        }

        class Bird{
            int x = bx;
            int y = by;
            int w = brw;
            int h = brh;
            Image img;

            Bird(Image img){
                this.img = img;
            }
        }

        int pipeX = bw;
        int pipeY = 0;
        int pipeW = 64;
        int pipeH = 512;

        class Pipe{
            int x = pipeX;
            int y = pipeY;
            int w = pipeW;
            int h = pipeH;
            Image img;
            boolean passed = false;

            Pipe(Image img){
                this.img = img;
            }
        }

        Bird bird;
        Timer gl;
        Timer plp;
        boolean go = false;
        double sc = 0;

        int vx = -4;
        int vy = 0;
        int gr = 1;

        ArrayList<Pipe> pipes;
        Random rand = new Random();

        app(){
            setPreferredSize(new Dimension(bw, bh));
            setFocusable(true);
            addKeyListener(this);

            bg = new ImageIcon(getClass().getResource("flappybirdbg.png")).getImage();
            bi = new ImageIcon(getClass().getResource("flappybird.png")).getImage();
            tp = new ImageIcon(getClass().getResource("toppipe.png")).getImage();
            bp = new ImageIcon(getClass().getResource("bottompipe.png")).getImage();

            pipes = new ArrayList<Pipe>();

            plp = new Timer(1500, new ActionListener(){
                @Override
                public void actionPerformed(ActionEvent e) {
                    placeP();
                }
            });
            plp.start();

            bird = new Bird(bi);
            gl = new Timer(1000/60,this);
            gl.start();

        }

        public void placeP(){
            int ranPy = (int)(pipeY - pipeH/4 - Math.random()*(pipeH/2));
            int os = bh/4;

            Pipe top = new Pipe(tp);
            top.y = ranPy;
            pipes.add(top);

            Pipe bot = new Pipe(bp);
            bot.y = top.y + pipeH + os;
            pipes.add(bot);

        }

        public void  paint(Graphics g){
            super.paint(g);
            draw(g);
        }

        public void draw(Graphics g){
            g.drawImage(bg, 0, 0, bw, bh, null);
            g.drawImage(bird.img, bird.x, bird.y, bird.w, bird.h, null);

            for(int i = 0; i < pipes.size(); i++){
                Pipe p = pipes.get(i);
                g.drawImage(p.img, p.x, p.y, p.w, p.h, null);
            }
            g.setColor(Color.white);
            g.setFont(new Font("Arial", Font.PLAIN,32));
            if(go){
                g.drawString("Game Over: " + String.valueOf((int) sc), 10, 35);
            }
            else{
                g.drawString(String.valueOf((int) sc), 10, 35);
            }
        }

        public void move(){
            vy += gr;
            bird.y += vy;
            bird.y = Math.max(bird.y, 0);

            for (int i = 0; i < pipes.size(); i++){
                Pipe p = pipes.get(i);
                p.x += vx;

                if(!p.passed && bird.x > p.x +p.w){
                    p.passed = true;
                    sc += 0.5;
                }

                if(collision(bird, p)){
                    go = true;
                }

            }
            if (bird.y > bh){
                go = true;
            }
        }
        public boolean collision(Bird a, Pipe b){
            return  a.x < b.x + b.w &&
                    a.x + a.w > b.x &&
                    a.y < b.y + b.h &&
                    a.y + a.h > b.y;
        }
    }
}