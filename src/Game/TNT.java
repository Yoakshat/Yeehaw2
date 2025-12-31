package Game;

import java.awt.image.BufferedImage;

import Character.Motion;

public class TNT extends Motion {

	public TNT(double x, double y, BufferedImage sprite) {
		super(x, y, 0.4, sprite);
		disableGrav();
	}
	
	public void active(double x, int idx) {
		this.x = x; 
		int boxHeight = this.getHeight() - 7;
		this.y = Constants.FLOOR - boxHeight * idx;
	}
	
	@Override
	public Motion getCopy() {
		return new TNT(0, 0, this.sprite);
	}
	
	@Override 
	public String toString() {
		return "tnt";
	}

}