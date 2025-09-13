package Audio;

import javax.sound.sampled.*;
import javax.sound.sampled.LineEvent.Type;

import java.net.URL;

public class Audio {
    Clip musicClip;
    URL url[] = new URL[10];

    public Audio() {
        url[0] = getClass().getResource("BackGround_Music_1.wav");
        url[1] = getClass().getResource("BackGround_Music_2.wav");
        url[2] = getClass().getResource("GameOver.wav");
        url[3] = getClass().getResource("BounceOnWall_1.wav");
        url[4] = getClass().getResource("BounceOnWall_2.wav");
        url[5] = getClass().getResource("BoardCollision.wav");
    }

    public void playAudio(int i,boolean music){
        try{
            AudioInputStream ais = AudioSystem.getAudioInputStream(url[i]);
            Clip clip = AudioSystem.getClip();
            if(music){
                musicClip = clip;
            }
            clip.open(ais);
            clip.addLineListener(new LineListener() {
                @Override
                public void update(LineEvent event) {
                    if(event.getType() == Type.STOP){
                        clip.close();
                    }
                }
            });
            ais.close();
            clip.start();
        }
        catch(Exception e){

        }
    }

    public void musicLoop(){
        musicClip.loop(Clip.LOOP_CONTINUOUSLY );
    }

    public void MusicStop(){
        musicClip.stop();
        musicClip.close();;
    }

}
