package Game;

import java.awt.Graphics;
import java.awt.image.BufferedImage;
import java.util.ArrayList;
import java.util.List;

import Character.Bullet;
import Character.Cowboy;
import Character.Motion;
import Character.SpecialBullet;

public class ObjectGen {
	
	protected Motion[] prefabs = {};
	protected ArrayList<Motion> active = new ArrayList<>();
	
	protected BufferedImage sprite; 
	private int spacing; 
	private int roundSpacing;
	private int start = 0; 
	protected double scale; 
	
	private Cowboy cowboy;
	
	public ObjectGen(Motion[] prefabs, int spacing, Cowboy cowboy) {
		this.spacing = spacing;
		this.roundSpacing = spacing;
		this.prefabs = prefabs; 
		this.cowboy = cowboy;
	}
	
	public void empty() {
		active.clear();
	}
	
	public void setStart(int start) {
		this.start = start; 
	}
	
	public void shoot() {
		
		Bullet bullet = (Bullet)(prefabs[1].getCopy());
		bullet.setX((int)(cowboy.getX() + cowboy.getWidth() + 20));
		bullet.setY((int)(cowboy.getY() + cowboy.getHeight()/2.0));
		
		// set bullet's xvelo to 4
		bullet.setXVelo(4.0);
		bullet.unflip();
		// set rotation so objects hit by player bullets fly at an angle
		bullet.setRotation((int)(Math.random() * -60));
		
		// add a new bullet to active 
		// add at beginning (map generation checking for end)
	    active.add(0, bullet);
	}
	
	// check collisions with player
	// special bullets don't count as game overs
	// they have special actions
	public boolean checkPlayerCollisions() {
		for(Motion obj: active) {
			if (obj.collides(cowboy)) {
				if(obj.toString().equals("special_bullet")) {
					((SpecialBullet)obj).specialAction(); 
				} else {
					return true; 
				}
			}
		}
	
		return false;
	}
	
	private void outOfScreen() {
		List<Motion> toRemove = new ArrayList<Motion>();
		
		for(Motion out: active) {
			if(out.getX() + out.getWidth() <= 0) {
				toRemove.add(out);
			}
		}
		
		active.removeAll(toRemove);
	}
	
	private void checkObjectCollisions() {
		List<Motion> toRemove = new ArrayList<Motion>();
		
		for(Motion forw: active) {
			for (Motion back: active) {

				boolean equal = forw.equals(back);
				boolean leftOfScreen = (forw.getX() < Constants.WIDTH - 100 || 
										back.getX() < Constants.WIDTH - 100);
				// don't worry about tnt stacks for collisions
				boolean stack = (forw.toString().equals("tntStack") || back.toString().equals("tntStack"));
				// also don't handle collision when on same stack
				boolean tntBoth = (forw.toString().equals("tnt") && back.toString().equals("tnt"));
				
				
				
				
				if(!equal && !stack && leftOfScreen){
					
					if(tntBoth) {
						if(Math.abs(forw.getY() - back.getY()) >= 10) {
							continue;
						} 
					}
					
					if(forw.collides(back)) {
						
						Motion hit = forw;
						Motion move = back;
						
						// one hitting is moving from left to right
						if(Math.abs(forw.getXVelo()) < Math.abs(back.getXVelo())) {
							hit = back;
							move = forw;
						}
						
						// move is the object being hit, hit is the object doing the hitting
						move.takeAction(hit);
						
						if(hit.toString().equals("bullet")) {
							toRemove.add(hit);
						}
						
						
					}
				}
			}
		}
		
		active.removeAll(toRemove); 
	}
	

	
	public void update(double xOffset) {
		// System.out.println("ooh");
		for(Motion obj: active) {
			// clouds move with background
			obj.update(xOffset);
		}
		
		// core of physics
		checkObjectCollisions();
		// remove any objects out of screen
		outOfScreen();
		// core of map generation
		addObj();
		
		
	}
	
	private void addObj() {
		Motion mot = prefabs[(int)(Math.random() * prefabs.length)].getCopy();
		
		if(active.isEmpty()) {
			// add a cloud at start
			mot.setActive(this.start);
			if(mot.toString().equals("tntStack")) {
				addExplosives((TNTStack)mot);
			}
			
			
			active.add(mot);
		} else {
			// add from the end until there is empty space
			Motion obj = active.get(active.size() - 1);
			double xPos = obj.getX();
			
			if(xPos + obj.getWidth() + roundSpacing - 300 < Constants.WIDTH) {
				mot.setActive(xPos + roundSpacing);
				if(mot.toString().equals("tntStack")) {
					addExplosives((TNTStack)mot);
				}
				
				active.add(mot);
				// for random spacing
				roundSpacing = randomVal((int)(this.spacing/2.0), this.spacing * 2);
			}
		} 
	}
	
	private void addExplosives(TNTStack stack) {
		for(TNT explosive: stack.getExplosives()) {
			active.add(explosive);
		}
	}
	
	public int randomVal(int min, int max) {
		return (int)(Math.random() * (max - min) + min);
	}
	
	
	public void draw(Graphics g) {
		ArrayList<Motion> activeCopy = new ArrayList<>(active);
		for(Motion mot: activeCopy) {
			mot.render(g);
		}
	}
	
	

	
}
