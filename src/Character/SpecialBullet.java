package Character;
import java.awt.image.BufferedImage;

import Game.Constants;
import Helper.HelperMethods;

public class SpecialBullet extends Bullet {

	public SpecialBullet(int x, int y, BufferedImage sprite) {
		super(x, y, sprite);
	}
	
	@Override public void setActive(double x) {
		this.x = x; 
		this.y = HelperMethods.minMax(Constants.FLOOR - 250, Constants.FLOOR - 400);
	}
	
	public void specialAction() {
	}

	public String toString(){
		return "special_bullet"; 
	}

}