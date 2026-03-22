package game;

import java.awt.*;

/**
 * CLASS: Asteroid
 * Represents an asteroid that moves in a random direction
 */
public class Asteroids extends Polygon implements Moveable {
    private double speed;
    private double direction;

    /**
     * Constructor for Asteroid
     * @param shape array of Points defining the asteroid shape
     * @param pos starting position
     * @param rot starting rotation
     */
    public Asteroids(Point[] shape, Point pos, double rot) {
        super(shape, pos, rot);
        this.speed = 1 + Math.random() * 3;
        this.direction = Math.random() * 360;
    }

    /**
     * Moves the asteroid in its random direction
     * Wraps around the screen edges
     */
    public void move() {
        position.x += speed * Math.cos(Math.toRadians(direction));
        position.y += speed * Math.sin(Math.toRadians(direction));

        // Wrap around screen
        if (position.x < 0) position.x = 800;
        if (position.x > 800) position.x = 0;
        if (position.y < 0) position.y = 600;
        if (position.y > 600) position.y = 0;

        // Slowly rotate for visual effect
        rotation += 1;
    }

    /**
     * Paints the asteroid on screen
     * @param brush Graphics object used for drawing
     */
    public void paint(Graphics brush) {
        Point[] points = getPoints();
        int[] x = new int[points.length];
        int[] y = new int[points.length];

        for (int i = 0; i < points.length; i++) {
            x[i] = (int) points[i].x;
            y[i] = (int) points[i].y;
        }

        brush.setColor(Color.GRAY);
        brush.fillPolygon(x, y, points.length);
    }
}