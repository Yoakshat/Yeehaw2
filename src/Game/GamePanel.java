package Game;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.io.InputStream;

import javax.imageio.ImageIO;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JPanel;

import Background.AudioTrack;
import Character.Cowboy;
import Keyboard.JumpDuck;


public class GamePanel extends JPanel {
	
	// background now moves!
	private Cowboy cowboy;
	private MapGen map;
	private JButton restartButton; 
	private AudioTrack track;
	
	private double score = 0;
	private boolean gameover = false;
	
	public GamePanel() {
		BufferedImage cowboySprite = loadImage("/cowboysmall.png", -1, -1, false);
		
		BufferedImage restart = loadImage("/restart.png", -1, -1, false);
		this.setLayout(null);
		
		int wres = restart.getWidth(); 
		int hres = restart.getHeight();
		this.restartButton = new JButton(new ImageIcon(restart));
		restartButton.setBounds((int)((Constants.WIDTH - wres)/2), 
								(int)((Constants.HEIGHT - hres)/2), 
								wres, 
								hres);
		
		this.track = new AudioTrack("res/homedepot.wav");
		track.play();
		
		
		
		cowboy = new Cowboy(cowboySprite);
		this.map = new MapGen(this);
		
		restartButton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				restart();
				requestFocus();
			}
		});
		
		requestFocus();
		addKeyListener(new JumpDuck(cowboy, map));
	}
	
	public Cowboy getCowboy() {
		return this.cowboy;
	}
	
	public void gameover() {
		this.add(restartButton);
		gameover = true;
		track.stop();
	}
	
	public void restart() {
		this.remove(restartButton);
		map.restart();
		score = 0;
		gameover = false;
		track.play(); 
	}
	
	
	public void paintComponent(Graphics g) {
		super.paintComponent(g);
		
		cowboy.render(g);
		cowboy.drawFloor(g);
		
		map.drawMap(g);
		
		g.setFont(new Font("", Font.BOLD, 60)); 
		g.drawString("Score: " + (int)(score), Constants.WIDTH - 400, 100);
		
		if(!gameover) {
			score += 1.0/20;
		}
		
	}
	
	public BufferedImage loadImage(String path, int width, int height, boolean subimage) {
		InputStream is = getClass().getResourceAsStream(path); 

		try {
			BufferedImage img = ImageIO.read(is); 
			if(subimage) {
				img = img.getSubimage(0, 0, width, height);
			}
			return img;
		} catch (IOException e) {
			e.printStackTrace();
		}
		
		return null;
	}
	
	
	public void update() {
		// shift origin's x-value left
		cowboy.update();
		map.update();
	}

}
