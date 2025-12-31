package Character;

import java.awt.image.BufferedImage;

public class FreezeBullet extends SpecialBullet {

	private Cowboy cow;
	
	public FreezeBullet(int x, int y, BufferedImage sprite, Cowboy cow) {
		super(x, y, sprite);
		this.scale = 0.13;
		this.cow = cow; 
	}
	
	@Override public void specialAction() {
		cow.slowMotion();
	}
	
	
	
	@Override
	public Motion getCopy() {
		return new FreezeBullet(0, 0, this.sprite, this.cow);
	}


}
