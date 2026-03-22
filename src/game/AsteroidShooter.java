package game;

import java.awt.*;
import java.util.ArrayList;
import java.awt.event.*;

class AsteroidShooter extends Game {
    static int counter = 0;

    private Player player;
    private ArrayList<Moveable> asteroids = new ArrayList<>();
    private ArrayList<Moveable> bullets = new ArrayList<>();
    private int gameScore = 0;
    private int lives = 3;
    private boolean gameOver = false;

    /**
     * Inner class HUD
     * Handles drawing score, lives, and game over text
     */
    public class HUD {
        /**
         * Draws the HUD on screen
         * @param brush Graphics object for drawing
         */
        public void paint(Graphics brush) {
            brush.setColor(Color.WHITE);
            brush.drawString("Score: " + gameScore, 20, 20);
            brush.drawString("Lives: " + lives, 20, 40);

            if (gameOver) {
                brush.setColor(Color.RED);
                brush.drawString("GAME OVER! Final Score: " + gameScore, 320, 300);
                brush.drawString("Press R to restart", 340, 320);
            }
        }
    }

    private HUD hud = new HUD();

    public AsteroidShooter() {
        super("Asteroid Shooter", 800, 600);
        this.setFocusable(true);
        this.requestFocus();

        Point[] ship = {new Point(10, 0), new Point(-10, -10), new Point(-10, 10)};
        player = new Player(ship, new Point(400, 300), 0);
        this.addKeyListener(player);
        player.setBullets(bullets);

        spawnAsteroids();

        // Anonymous class for restart key
        this.addKeyListener(new KeyAdapter() {
            public void keyPressed(KeyEvent e) {
                if (e.getKeyCode() == KeyEvent.VK_R && gameOver) {
                    gameScore = 0;
                    lives = 3;
                    gameOver = false;
                    asteroids.clear();
                    bullets.clear();
                    player.position.x = 400;
                    player.position.y = 300;
                    player.rotation = 0;
                    spawnAsteroids();
                }
            }
        });
    }

    private void spawnAsteroids() {
        for (int i = 0; i < 5; i++) {
            Point[] asteroidShape = {
                new Point(0, 0),
                new Point(40, 15),
                new Point(50, 50),
                new Point(10, 45)
            };
            Point randomPos = new Point(Math.random() * 800, Math.random() * 600);
            asteroids.add(new Asteroids(asteroidShape, randomPos, 0));
        }
    }

    public void paint(Graphics brush) {
        brush.setColor(Color.BLACK);
        brush.fillRect(0, 0, width, height);

        if (gameOver) {
            hud.paint(brush);
            return;
        }

        // Move everything
        player.move();
        bullets.forEach(b -> b.move());
        asteroids.forEach(a -> a.move());

        // Remove dead bullets
        bullets.removeIf(b -> ((Player.Bullet) b).isDead());

        // Bullet-asteroid collisions
        ArrayList<Moveable> bulletsToRemove = new ArrayList<>();
        ArrayList<Moveable> asteroidsToRemove = new ArrayList<>();

        for (Moveable b : bullets) {
            for (Moveable a : asteroids) {
                if (((Polygon) b).collides((Polygon) a)) {
                    bulletsToRemove.add(b);
                    asteroidsToRemove.add(a);
                    gameScore += 10;
                }
            }
        }

        bullets.removeAll(bulletsToRemove);
        asteroids.removeAll(asteroidsToRemove);

        // Player-asteroid collision = lose a life
        for (Moveable m : asteroids) {
            if (player.collides((Polygon) m)) {
                lives--;
                player.position.x = 400;
                player.position.y = 300;
                player.rotation = 0;
                if (lives <= 0) {
                    gameOver = true;
                }
                break;
            }
        }

        // Respawn asteroids if all destroyed
        if (asteroids.isEmpty()) {
            spawnAsteroids();
        }

        // Draw everything
        for (Moveable m : asteroids) {
            ((Asteroids) m).paint(brush);
        }
        for (Moveable m : bullets) {
            ((Player.Bullet) m).paint(brush);
        }
        player.paint(brush);

        hud.paint(brush);
    }

    public static void main(String[] args) {
        AsteroidShooter a = new AsteroidShooter();
        a.repaint();
    }
}