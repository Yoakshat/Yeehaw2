package Game;

import java.awt.Graphics;
import java.awt.image.BufferedImage;

import Background.Cloud;
import Background.BlobGoo;
import Character.Bullet;
import Character.Motion;
import Character.GooBullet;
import Character.FreezeBullet;

public class MapGen {
	
	private GamePanel panel;
	
	private ObjectGen objGen;
	private ObjectGen cloudGen; 
	private BlobGoo blobGoo;
	
	private double xOffset = 2;
	private double speedUp = 1.0/5000;
	
	private boolean freeze = false; 
	
	public MapGen(GamePanel panel) {
		
		BufferedImage cloud = panel.loadImage("/cloud.png", -1, -1, false);
		BufferedImage cacti = panel.loadImage("/cacti.png", -1, -1, false);
		BufferedImage tnt = panel.loadImage("/TNT.png", 0, 0, false);
		BufferedImage bullet = panel.loadImage("/bullet.png", 0, 0, false);
		BufferedImage gooBullet = panel.loadImage("/goobullet.png", 0, 0, false);
		BufferedImage freezeBullet = panel.loadImage("/freeze.png", 0, 0, false); 
		BufferedImage blobGooImage = panel.loadImage("/blobGoo.png", 0, 0, false);

		
		this.blobGoo = new BlobGoo(blobGooImage);
		Motion[] prefabs = {new Cacti(0, 0, cacti), 
		                    new Bullet(0, 0, bullet), 
		                    new TNTStack(0, 0, tnt), 
						    new GooBullet(0, 0, gooBullet, this.blobGoo), 
					 		new FreezeBullet(0, 0, freezeBullet, panel.getCowboy())};
		Motion[] clouds = {new Cloud(0, 0, cloud)};
		
		this.objGen = new ObjectGen(prefabs, 300, panel.getCowboy());
		objGen.setStart(Constants.WIDTH);
		this.cloudGen = new ObjectGen(clouds, 300, null);
		
		this.panel = panel;
		
	}
	
	public void shoot() {
		objGen.shoot();
	}
	
	public void gameover() {
		panel.gameover(); 
		freeze = true; 
		xOffset = 0; 
	}
	
	public void restart() {
		freeze = false; 
		xOffset = 2;
		objGen.empty();
		cloudGen.empty();
		blobGoo.reset();
	}
	
	
	public void update() {
		if(objGen.checkPlayerCollisions()) {
			gameover();
		}
		
		if(!freeze) {
			xOffset += speedUp;
		}
		
		objGen.update(xOffset);
		cloudGen.update(xOffset);
		blobGoo.update();
	}
	
	public void drawMap(Graphics g) {
		objGen.draw(g);
		cloudGen.draw(g);
		blobGoo.draw(g);  // Draw last so it appears on top
	}
}
