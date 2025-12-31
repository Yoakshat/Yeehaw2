package Background;

import java.io.File;
import javax.sound.sampled.*;

public class AudioTrack {
	
	private Clip clip;
	
	public AudioTrack(String backgroundMusic) {
		try {
			File background = new File(backgroundMusic); 
			AudioInputStream audioStream = AudioSystem.getAudioInputStream(background); 
			clip = AudioSystem.getClip();
			clip.open(audioStream);
		} catch (Exception e) {
			e.printStackTrace();
		} 
		
	}
	
	public void play() {
		FloatControl gainControl = 
			    (FloatControl) clip.getControl(FloatControl.Type.MASTER_GAIN);
			gainControl.setValue(6.0f);
		clip.start();
		clip.loop(Clip.LOOP_CONTINUOUSLY);
	}
	
	
	public void stop() {
		clip.stop();
	}

}

