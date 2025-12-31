package Character;
import java.awt.image.BufferedImage;

import Game.Constants;


public class Bullet extends Motion  {
	
	public Bullet(int x, int y, BufferedImage sprite) {
		super(x, y, 0.1, sprite);
		this.xvelo = -2; 
		flip();
		disableGrav();
		// setRotation(Math.PI/3);
	}
	
	@Override
	public String toString() {
		return "bullet";
	}
	
	@Override
	public void setActive(double x) {
		this.x = x; 
		this.y = Constants.FLOOR - 50; 
		this.setRotation((int)(Math.random() * 60));
	}
	
	@Override
	public Motion getCopy() {
		return new Bullet(0, 0, this.sprite);
	}

}
