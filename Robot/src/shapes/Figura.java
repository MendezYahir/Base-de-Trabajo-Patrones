package shapes;

import processing.core.PApplet;

public abstract class Figura {

    protected float x;
    protected float y;

    public Figura(float x, float y) {
        this.x = x;
        this.y = y;
    }

    public abstract void dibujar(PApplet app);
}
