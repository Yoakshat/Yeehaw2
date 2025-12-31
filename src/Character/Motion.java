package Character;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.image.BufferedImage;

import Game.Constants;

public class Motion {
	
	protected double x; 
	protected double y; 
	protected double xvelo = 0; 
	protected double yvelo = 0; 
	private double rotation = 0;
	private int margin = 0;
	
	private double grv = 0.1;
	private boolean flip = false;
	private double xOffset = 2;
	
	protected boolean onGround = true; 
	protected BufferedImage sprite; 
	
	protected int width; 
	protected int height; 
	
	protected Collision hitBox;
	
	protected boolean highlight = false; 
	
	public double scale; 

	private boolean collidable = true; 
	private int direction = -1; 
	
	private boolean friction = false;
	
	private boolean justHit = false;

	// stops from continually hitting each other (dirty physics)
	private int hitFrames = 0; 
	private int waitHit = 300;
	
	public Motion(double x, double y, double scale, BufferedImage sprite) {
		
		this.x = x; 
		this.y = y;
		this.scale = scale;
		
		this.sprite = sprite;
		if(sprite != null) {
			this.width = (int)(sprite.getWidth() * scale);
			this.height = (int)(sprite.getHeight() * scale);
		}
		
		this.hitBox = new Collision(x, y, width, height);
		
	}
	
	public void setMargin(int margin) {
		this.margin = margin;
	}
	
	public double getXVelo() {
		return this.xvelo;
	}
	
	public void setRotation(double rotation) {
		this.rotation = rotation;
	}
	
	public double getRotation() {
		return this.rotation;
	}
	
	public void disableCollisions() {
		collidable = false;
	}
	
	@Override
	public String toString() {
		return "motion";
	}
	
	private void updateHit() {
		if(justHit) {
			// frames
			hitFrames++; 
			if(hitFrames >= waitHit) {
				justHit = false; 
				hitFrames = 0; 
			}
		}
	}
	
	
	
    public boolean equals(Motion o) {
    	// System.out.println("am i being used");
		return (o.getX() == x && o.getY() == y);
    }
	
	public Motion getCopy() {
		return null;
	}
	
	public double getX() {
		return this.x;
	}
	
	public void setX(double x) {
		this.x = x;
	}
	
	public double getY() {
		return this.y;
	}
	
	public void setY(double y) {
		this.y = y;
	}
	
	public void setXVelo(double xvelo) {
		this.xvelo = xvelo;
	}
	
	public double getYVelo() {
		return this.yvelo;
	}
	
	public int getWidth() {
		return this.width;
	}
	
	public int getHeight() {
		return this.height;
	}
	
	public void highlight() {
		highlight = true;
	}
	
	public void flip(){
		flip = true;
	}
	
	public void unflip() {
		flip = false;
	}
	
	public boolean collides(Motion other) {
		
		if(!collidable) {
			return false; 
		}
		
		return (this.hitBox.boxInside(other.getHitbox()) || other.getHitbox().boxInside(this.hitBox));
	}
	
	public void noBackMove() {
		xOffset = 0;
	}
	
	public void disableGrav() {
		grv = 0;
	}
	
	public void enableGrav() {
		grv = 0.1;
	}
	
	protected void updateHitbox() {
		// update for rotation
		this.hitBox = new Collision(x + margin, y + margin, width - 2*margin, height - 2*margin);
	}
	
	private void activateFriction() {
		// friction code
		boolean condition = (xvelo <= 0);
		if(direction == -1) {
			condition = (xvelo >= 0); 
		}
	
		if(!condition) {
			xvelo -= direction * 0.01; 
		} else {
			xvelo = 0;
			friction = false;
		}
	}

	public void takeAction(Motion obj) {


		// if not already just hit
		if(!justHit) {
			justHit = true; 

			
			direction = 1;
			if(obj.getXVelo() < 0) {
				direction = -1; 
			}
			
			// depends on the other object's rotation
			double hitDegrees = Math.toRadians(obj.getRotation());
			
			this.xvelo = 1.5 * obj.getXVelo() * Math.abs(Math.cos(hitDegrees));
			if(obj.toString().equals("bullet") || (obj.getXVelo() > 0 && obj.getYVelo() > 0)){
				this.yvelo = -6 * Math.abs(Math.sin(hitDegrees));
			}

			this.xvelo = Math.min(this.xvelo, 4.0);

			System.out.println("xvelo: " + this.xvelo);
			
		}
	}
	
	public void update(double off) {
		
		
		updateHit();
		
		if(friction) {
			activateFriction();
		}
		
		// if flying, rotate
		if(!onGround && grv != 0) {
			rotation += 1; 
		}
		
		this.xOffset = off;
		
		yvelo += grv; 
		groundCheck();
		
		
		// if on ground and velocity pointing down 
		if(onGround && yvelo >= 0) {
			// if there is still xvelo
			if(Math.abs(xvelo) > 0) {
				// activate friction 
				friction = true;
			}
			
			yvelo = 0;
		}
		
		
		// xOffset: move with background
		this.x += xvelo - xOffset; 
		this.y += yvelo; 
		
		updateHitbox();
	}
	
	
	public void setActive(double x) {
		System.out.println("Now active!");
	}
	
	
	
	public void groundCheck() {
		if(this.y + height >= Constants.FLOOR) {
			onGround = true;
		} else {
			onGround = false; 
		}
	}
	
	// draw floor for now
	public void drawFloor(Graphics g) {
		g.drawLine(0, Constants.FLOOR, 5000, Constants.FLOOR);
	}
	
	public void render(Graphics g) {
		BufferedImage rotated = rotate(rotation);
		
		if(flip) {
			rotated = rotate(rotation + 180);
		}
		
		g.drawImage(rotated, (int)(x), (int)(y), (int)(rotated.getWidth() * this.scale), (int)(rotated.getHeight() * this.scale), null);
		// for debugging with collisions
		// hitBox.drawHitbox(g);
		
			
	}
	
	public BufferedImage rotate(Double angle) {
	    double sin = Math.abs(Math.sin(Math.toRadians(angle))),
	           cos = Math.abs(Math.cos(Math.toRadians(angle)));
	    int w = sprite.getWidth();
	    int h = sprite.getHeight();
	    int neww = (int) Math.floor(w*cos + h*sin),
	        newh = (int) Math.floor(h*cos + w*sin);
	    BufferedImage rotated = new BufferedImage(neww, newh, sprite.getType());
	    Graphics2D graphic = rotated.createGraphics();
	    graphic.translate((neww-w)/2, (newh-h)/2);
	    graphic.rotate(Math.toRadians(angle), w/2, h/2);
	    graphic.drawRenderedImage(sprite, null);
	    graphic.dispose();
	    return rotated;
	}
	
	public Collision getHitbox() {
		return this.hitBox;
	}
	
}
