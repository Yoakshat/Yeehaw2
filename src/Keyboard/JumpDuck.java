 package Keyboard;

import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;

import Character.Cowboy;
import Game.MapGen;

public class JumpDuck implements KeyListener {

	private Cowboy cowboy; 
	private MapGen shooter; 

	public JumpDuck(Cowboy cowboy, MapGen shooter) {
		this.cowboy = cowboy; 
		this.shooter = shooter;
	}

	@Override
	public void keyTyped(KeyEvent e) {
		
	}

	@Override
	public void keyReleased(KeyEvent e) {
		switch (e.getKeyCode()) {
		case KeyEvent.VK_SPACE: 
			cowboy.jump(); 
			break; 
		case KeyEvent.VK_S: 
			shooter.shoot(); 
			break;
		} 
		
	}
	
	// just automate this with every frame
	@Override
	public void keyPressed(KeyEvent e) {
	}
}