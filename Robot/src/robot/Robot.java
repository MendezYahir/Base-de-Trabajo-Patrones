package robot;

import processing.core.PApplet;

public class Robot {

    private float x;
    private float y;
    private float velocidad = 2;
    private boolean derecha = true;
    private int r = 150;
    private int g = 150;
    private int b = 150;


    public Robot(float x, float y) {
        this.x = x;
        this.y = y;
    }
    
     public void setColor(int r, int g, int b) {
        this.r = r;
        this.g = g;
        this.b = b;
    }

    public void dibujarRobot(PApplet app) {

        app.fill(r, g, b);
        app.rect(x, y, 80, 100);

        app.fill(200);
        app.rect(x + 20, y - 40, 40, 40);

        app.fill(0);
        app.ellipse(x + 30, y - 25, 10, 10);
        app.ellipse(x + 50, y - 25, 10, 10);
    }

    public void moverHorizontal(PApplet app) {

        if (derecha) {
            x += velocidad;
            if (x > app.width - 80) derecha = false;
        } else {
            x -= velocidad;
            if (x < 0) derecha = true;
        }
    }

    public void moverVertical() {
    }
}

