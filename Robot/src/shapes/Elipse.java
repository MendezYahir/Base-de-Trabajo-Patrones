package shapes;

import processing.core.PApplet;

public class Elipse extends Figura {

    private float w;
    private float h;

    public Elipse(float x, float y, float w, float h) {
        super(x, y);
        this.w = w;
        this.h = h;
    }

    public void dibujar(PApplet app) {
        app.ellipse(x, y, w, h);
    }
}
