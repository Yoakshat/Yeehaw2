package Character;

import java.awt.image.BufferedImage;

import Background.BlobGoo;

public class GooBullet extends SpecialBullet {

	private BlobGoo goo; 
	
	public GooBullet(int x, int y, BufferedImage sprite, BlobGoo goo) {
		super(x, y, sprite);
		this.scale = 0.18;
		this.goo = goo;
	}
	
	@Override public void specialAction() {
		// if collides with player, what happens
		System.out.println("Tells blob to come on in");
		goo.moveIn();
	}
	
	@Override
	public Motion getCopy() {
		return new GooBullet(0, 0, this.sprite, this.goo);
	}


}
