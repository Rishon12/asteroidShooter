package game;

/*
CLASS: YourGameNameoids
DESCRIPTION: Extending Game, YourGameName is all in the paint method.
NOTE: This class is the metaphorical "main method" of your program,
      it is your control center.

*/
import java.awt.*;
import java.util.ArrayList;

import java.awt.event.*;

class YourGameName extends Game {
	static int counter = 0;
	
	private Player player;
	
	private ArrayList<Moveable> asteroids = new ArrayList<>();
	private ArrayList<Moveable> bullets = new ArrayList<>();
	private int gameScore = 0;
	/**Constructor that sets up the asteroid shooter game
	 * uses player, window, and keylistener
	 */
  public YourGameName() {
    super("Asteroid Shooter",800,600);
    this.setFocusable(true);
	this.requestFocus();
	
	//Shooter will be triangle of size 10
	Point[] ship = {new Point(0,-10),new Point(10,10), new Point(-10,10)};
	player = new Player(ship, new Point(400,300), 0);
	this.addKeyListener(player);
  }
  /**paint method will paint the game screen
   * Updates the position of the player, factors in collisions
   * Draws player, bullets, and asteroids
   * uses the Graphics object brush to do so
   */
	public void paint(Graphics brush) {
    	brush.setColor(Color.black);
    	brush.fillRect(0,0,width,height);
    	
    	player.move();
    	
    	asteroids.forEach(a -> a.move());
    	
    	//Collision loop
    	for(int i = 0; i < bullets.size(); i++) {
    		for(int j = 0; j < asteroids.size(); j++) {
    			
    			if(asteroids.get(j) instanceof Polygon && bullets.get(i) instanceof Polygon) {
	    			Polygon a = (Polygon)asteroids.get(j);
	    			Polygon b = (Polygon)bullets.get(i);
	
	    			if(b.collides(a)) {
	    				bullets.remove(i);
	    				asteroids.remove(j);
	    				gameScore = gameScore + 10;
	    				break;
	    			}
    			}
    		}
    	}
    	//If player collides with asteroid
    	for(Moveable m : asteroids) {
    		Polygon a = (Polygon) m;
    		
    		if(player.collides(a)) {
    			brush.drawString("GAME OVER", 350, 300);
    		}
    	}
    	
    	player.paint(brush);
    	
    	brush.drawString("Score: " + gameScore, 20, 20);
    	
    	// sample code for printing message for debugging
    	// counter is incremented and this message printed
    	// each time the canvas is repainted
    	counter++;
    	brush.setColor(Color.white);
    	brush.drawString("Counter is " + counter,10,10);
  }
  
	public static void main (String[] args) {
   		YourGameName a = new YourGameName();
		a.repaint();
  }
}