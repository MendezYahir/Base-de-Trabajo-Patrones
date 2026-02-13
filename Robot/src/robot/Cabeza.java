package robot;

import processing.core.PApplet;

public abstract class Cabeza {

    protected float x;
    protected float y;

    public Cabeza(float x, float y) {
        this.x = x;
        this.y = y;
    }

    public abstract void dibujar(PApplet app);
}
