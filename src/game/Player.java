package game;

import java.awt.*;
import java.util.ArrayList;
import java.awt.event.*;

/**
 * Class: Player
 * Represents the ship in game
 * Handles the keyboard inputs to move the player
 */
public class Player extends Polygon implements KeyListener, Moveable {
    private boolean forward;
    private boolean left;
    private boolean right;
    private int speed;
    private ArrayList<Moveable> bullets;

    /**
     * Inner class Bullet
     * Represents a projectile fired by the player.
     */
    public class Bullet extends Polygon implements Moveable {
        private double speed;
        private double direction;
        private int life;

        /**
         * Constructor for Bullet.
         * @param shape array of Points defining bullet shape
         * @param pos starting position of the bullet
         * @param direction angle the bullet travels in degrees
         */
        public Bullet(Point[] shape, Point pos, double direction) {
            super(shape, pos, 0);
            this.speed = 8;
            this.direction = direction;
            this.life = 50;
        }

        /**
         * Moves the bullet forward in its direction 
         * Decreases bullet lifespan each frame
         */
        public void move() {
            position.x += speed * Math.cos(Math.toRadians(direction));
            position.y += speed * Math.sin(Math.toRadians(direction));
            life--;
        }

        /**
         * Checks if the bullet has expired
         * @return true if bullet life has reached zero
         */
        public boolean isDead() {
            return life <= 0;
        }

        /**
         * Paints the bullet as a polyon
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

            brush.setColor(Color.YELLOW);
            brush.fillPolygon(x, y, points.length);
        }
    }

    /**
     * Constructor for Player
     * @param shape array of Points that make up the ship shape
     * @param pos initial position of the ship
     * @param rot initial rotation of the ship in degrees
     */
    public Player(Point[] shape, Point pos, double rot) {
        super(shape, pos, rot);
        this.speed = 5;
    }

    /**
     * Sets the shared bullet list so the player can add bullets to it
     * @param bullets the shared ArrayList of Moveable bullets
     */
    public void setBullets(ArrayList<Moveable> bullets) {
        this.bullets = bullets;
    }

    /**
     * Moves the player based on keyboard 
     * Rotates left or right if A or D are pressed
     * Moves forward in the direction of rotation if W is held.
     * Wraps around screen edges, kind of like snake
     */
    public void move() {
        if (left)
            rotation = rotation - 5;
        if (right)
            rotation = rotation + 5;
        if (forward) {
            position.x = position.x + speed * Math.cos(Math.toRadians(rotation));
            position.y = position.y + speed * Math.sin(Math.toRadians(rotation));
        }
        if (position.x < 0) position.x = 800;
        if (position.x > 800) position.x = 0;
        if (position.y < 0) position.y = 600;
        if (position.y > 600) position.y = 0;
    }

    /**
     * Paints the ship as a white filled polygon on screen
     * @param graph Graphics object used for drawing
     */
    public void paint(Graphics graph) {
        Point[] points = getPoints();
        int[] x = new int[points.length];
        int[] y = new int[points.length];

        for (int i = 0; i < points.length; i++) {
            x[i] = (int) points[i].x;
            y[i] = (int) points[i].y;
        }

        graph.setColor(Color.WHITE);
        graph.fillPolygon(x, y, points.length);
    }

    /**
     * Handles key press events for movement and shooting
     * W moves forward, A rotates left, D rotates right, Space fires a bullet
     * @param pressed the KeyEvent generated when a key is pressed
     */
    public void keyPressed(KeyEvent pressed) {
        if (pressed.getKeyCode() == KeyEvent.VK_W)
            forward = true;
        if (pressed.getKeyCode() == KeyEvent.VK_A)
            left = true;
        if (pressed.getKeyCode() == KeyEvent.VK_D)
            right = true;

        if (pressed.getKeyCode() == KeyEvent.VK_SPACE) {
            Point[] bulletShape = {
                new Point(0, 0),
                new Point(8, 0),
                new Point(8, 8),
                new Point(0, 8)
            };
            double tipX = position.x + 15 * Math.cos(Math.toRadians(rotation));
            double tipY = position.y + 15 * Math.sin(Math.toRadians(rotation));
            bullets.add(new Bullet(bulletShape, new Point(tipX, tipY), rotation));
        }
    }

    /**
     * Handles key release events to stop movement and rotation
     * @param released the KeyEvent generated when a key is released
     */
    public void keyReleased(KeyEvent released) {
        if (released.getKeyCode() == KeyEvent.VK_W)
            forward = false;
        if (released.getKeyCode() == KeyEvent.VK_A)
            left = false;
        if (released.getKeyCode() == KeyEvent.VK_D)
            right = false;
    }

    public void keyTyped(KeyEvent event) {}
}