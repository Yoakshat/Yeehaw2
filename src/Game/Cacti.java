package Game;

import java.awt.image.BufferedImage;
import Character.Motion;

public class Cacti extends Motion{

	public Cacti(double x, double y, BufferedImage sprite) {
		super(x, y, 0.4, sprite);
		setMargin(20);
		// disableGrav();
	}
	
	@Override
	public String toString() {
		return "cacti";
	}
	
	@Override 
	public void setActive(double x) {		
		this.x = x; 
		this.y = Constants.FLOOR - this.height + 7;
	}
	
	@Override
	public Motion getCopy() {
		return new Cacti(0, 0, this.sprite);
	}
	
	

}
