package game;

import java.awt.*;
import java.awt.event.*;
/**Class: Player
 * DESCRIPTION: Represents the ship in game
 * Handles the keyboard inputs to move the player
 * Rotation, movement, and painting of board
 */
public class Player extends Polygon implements KeyListener, Moveable{
	private boolean forward;
	private boolean left;
	private boolean right;
	private double rot;
	private int speed;
	/** Constructor for player:
	 * @param shape which will make points that make up the ship shape
	 * @param pos which is the intial ship position
	 * @param rot which is the initial rotation of the ship
	 */
	public Player(Point[] shape, Point pos, double rot) {
		super(shape, pos, rot);
		this.rot = rot;
		this.speed = 5;
	}
	// Moves players based on W/A/D and handles rotation updates
	public void move() {
		if(left)
			rot = rot - 5;
		if(right)
			rot = rot + 5;
		if(forward) {
			position.x = position.x + speed * Math.cos(Math.toRadians(rot));
			position.y = position.y + speed * Math.sin(Math.toRadians(rot));
			
		}if(position.x < 0)
			position.x = 800;
		if(position.x > 800) 
			position.x = 0;		
		if(position.y < 0)
			position.y = 600;
		if(position.y > 600) 
			position.y = 0;
		
		rotation = rot;
	}

	/**Paints ship onto screen using
	@param graph which is the graphics object
	*/
	public void paint(Graphics graph) {
		Point[] points = getPoints();
		int[] x = new int[points.length];
		int[] y = new int[points.length];
		
		for(int i = 0 ; i < points.length; i++) {
			x[i] = (int) points[i].x;
			y[i] = (int) points[i].y;
		}
		
		graph.setColor(Color.WHITE);
		graph.drawPolygon(x, y, points.length);

	}
	/**Actions based on which key is pressed */
	public void keyPressed(KeyEvent pressed) {
		if(pressed.getKeyCode() == KeyEvent.VK_W)
			forward = true;
		if(pressed.getKeyCode() == KeyEvent.VK_A)
			left = true;
		if(pressed.getKeyCode() == KeyEvent.VK_D)
			right = true;
	}
	/**Actions based on which key is released */
	public void keyReleased(KeyEvent released) {
		if(released.getKeyCode() == KeyEvent.VK_W)
			forward = false;
		if(released.getKeyCode() == KeyEvent.VK_A)
			left = false;
		if(released.getKeyCode() == KeyEvent.VK_D)
			right = false;
	}
	//Notused
	public void keyTyped(KeyEvent event) {}
	
	
}