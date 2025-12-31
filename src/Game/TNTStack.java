package Game;

import java.awt.Graphics;
import java.awt.image.BufferedImage;
import java.util.ArrayList;

import Character.Motion;

public class TNTStack extends Motion {
	
	private ArrayList<TNT> activeExplosives = new ArrayList<>();

	public TNTStack(double x, double y, BufferedImage sprite) {
		super(x, y, 0.4, sprite);
	}
	

	public ArrayList<TNT> getExplosives() {
		return this.activeExplosives;
	}
	
	@Override
	public void setActive(double x) {
		int numBoxes = (int)(Math.random() * 3) + 1;
		
		for(int box = 1; box <= numBoxes; box++) {
			TNT explosive = new TNT(0, 0, sprite);
			explosive.active(x, box);
			activeExplosives.add(explosive);
		}
	}
	
	@Override 
	public Motion getCopy() {
		return new TNTStack(0, 0, sprite);
	}
	
	@Override
	public void update(double off) {
		
		// handle box moving off from bottom 
		// and all tnts falling
		
		for (TNT exp1: activeExplosives) {
			
			boolean coll = false;
			
			for (TNT exp2: activeExplosives) {
				// explosive 1 is above
				if(!exp1.equals(exp2) && exp1.getY() < exp2.getY()) {
					if(exp1.collides(exp2)) {
						coll = true;
					}
				}
			}
			
			if(coll) {
				exp1.disableGrav();
			} else {
				exp1.enableGrav();
			}
		}
		
		
	}
	
	@Override
	public double getX() {
		return activeExplosives.get(0).getX();
	}
	
	@Override
	public void render(Graphics g) {
		// don't do anything
	}
	
	@Override 
	public String toString() {
		return "tntStack";
	}
	
	
	
}
