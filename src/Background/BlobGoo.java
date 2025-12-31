package Background;

import java.awt.Graphics;
import java.awt.image.BufferedImage;

import Game.Constants;

public class BlobGoo {
	private BufferedImage blob;
	private boolean in;
	private boolean out; 
	private int x; 
	private int gooTick = 0; 
	private int gooFrames = 1000; 
	
	public BlobGoo(BufferedImage blob) {
		this.blob = blob; 
		x = Constants.WIDTH; 
	}
	
	public void reset() {
		x = Constants.WIDTH; 
		in = false; 
		out = false;
	}
	
	public void moveIn() {
		in = true; 
	}
	
	private void moveOut() {
		out = true; 
	}
	
	
	public void draw(Graphics g) {
		g.drawImage(blob, x, 0, 
				(int)(blob.getWidth()*1.5), (int)(blob.getHeight()*1.5), null);
	}
	
	public void update() {
		int end = (int)(Constants.WIDTH - blob.getWidth() * 1.5);
		
		if(in) {
			if(x >= end) {
				x -= 5;
			}
			
			gooTick++; 
			if(gooTick >= gooFrames) {
				gooTick = 0; 
				in = false;
				moveOut();
			}
		}
		
		if(out) {
			if(x <= Constants.WIDTH) {
				x += 2; 
			} else {
				out = false;
			}
		}
	}
	
}
