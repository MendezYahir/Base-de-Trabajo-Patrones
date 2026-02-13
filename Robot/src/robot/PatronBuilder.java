package robot;

import processing.core.PApplet;

public class PatronBuilder extends PApplet {

    Robot robot;
    Robot robot2;

    public void settings() {
        size(600, 400);
    }

    public void setup() {

        robot = new Robot(50, 200);
        robot.setColor(255, 0, 0);

        robot2 = new Robot(300, 200);
        robot2.setColor(0, 0, 255);
    }

    public void draw() {

        background(40);

        robot.moverHorizontal(this);
        robot.dibujarRobot(this);
        robot2.dibujarRobot(this);
    }

    public static void main(String[] args) {
        PApplet.main("robot.PatronBuilder");
    }
}
