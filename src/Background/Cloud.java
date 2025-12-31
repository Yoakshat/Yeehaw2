package Background;

import java.awt.image.BufferedImage;

import Character.Motion;
import Game.Constants;

public class Cloud extends Motion {
	
	public Cloud(double x, double y, BufferedImage sprite) {
		super(x, y, 0.4, sprite);
		disableGrav();
	}
	
	@Override
	public void setActive(double x) {
		int maxHeight = (int)(Constants.HEIGHT * 1.0/6);
		this.y = (int)(Math.random() * maxHeight);
		this.x = x;
	}
	
	@Override
	public Motion getCopy() {
		return new Cloud(0, 0, this.sprite);
	}

}
