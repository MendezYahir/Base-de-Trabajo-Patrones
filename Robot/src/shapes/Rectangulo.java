package shapes;

import processing.core.PApplet;

public class Rectangulo extends Figura {

    private float w;
    private float h;

    public Rectangulo(float x, float y, float w, float h) {
        super(x, y);
        this.w = w;
        this.h = h;
    }

    public void dibujar(PApplet app) {
        app.rect(x, y, w, h);
    }
}
