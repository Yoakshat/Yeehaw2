package Character;

import java.awt.Graphics;
import java.awt.image.BufferedImage;

public class Cowboy extends Motion {
	private boolean slow = false; 
	private int slowTicks = 0; 
	private int slowFrames = 300; 

	private double jumpVelo = -6;
	// private Enemy enemy;
	private BufferedImage cowboyFrames; 
	private int animFrame = 0;
	private int runTicks = 0; 
	private int runFrames = 10;
	
	private int jumpCounter = 0;
	// allows for quad jump
	private int maxJumps = 4;
	
	
	public Cowboy(BufferedImage cowboyFrames) {
		super(100, 500, 0.75, null);
		this.cowboyFrames = cowboyFrames;
		this.sprite = getFrame(0);
		// this.enemy = enemy;
		noBackMove();
	}
	
	private BufferedImage getFrame(int idx) {
		this.width = (int)(75 * this.scale);
		this.height = (int)(101 * this.scale);
		
		
		return cowboyFrames.getSubimage(75*idx, 0, 75, 101);
	}
	
	public void update() {
		super.update(0);
		// bulletCollision();
		runningAnim();
		if(onGround) {
			jumpCounter = 0;
		}

		if(slow){
			slowTicks++; 
			if(slowTicks >= slowFrames){
				slow = false; 
				slowTicks = 0;
			}
		}
		
	}
	
	private void runningAnim() {
		
		if(onGround) {
			runTicks++; 
			if(runTicks >= runFrames) {
				animFrame++; 
				if(animFrame == 3) {
					animFrame = 0;
				}
				
				this.sprite = getFrame(animFrame);
				runTicks = 0;
			}
		}
		
	}
	
	@Override 
	public void render(Graphics g) {
		g.drawImage(sprite, (int)(x), (int)(y), (int)(this.width), (int)(this.height), null);
	}
	
	public void jump() {
		if(jumpCounter >= maxJumps - 1) {
			// don't do anything
		} else {
			yvelo = jumpVelo; 
			if(slow){
				yvelo *= 0.5; 
			}
		}
		
		jumpCounter += 1;
	}

	public void slowMotion(){
		slow = true; 
	}
	
	
	
}
