package sounds;

import java.io.File;
import java.lang.reflect.Field;
import java.util.HashMap;
import java.util.Map;
import android.content.Context;
import android.media.AudioManager;
import android.media.MediaPlayer;
import android.media.SoundPool;
import android.util.Log;
import ha.gapps.game.badbomb.GameApp;
import ha.gapps.game.badbomb.R;

public class Sound {
	
	private static SoundPool soundPool = new SoundPool(5, AudioManager.STREAM_MUSIC, 0);
	private static Map<Integer, Integer> soundIds = new HashMap<Integer, Integer>();
	private static MediaPlayer mPlayer;

	/**
	 * auto load all sound in raw folder
	 */
	public static void INIT(){
		String packname = GameApp.CTX.getPackageName();
		Field[] fields=R.raw.class.getFields();
		for(int count=0; count < fields.length; count++){
			Field field = fields[count];
			if (field.getType().getName().equals("int")) {
				String name = field.getName();
				int id = GameApp.CTX.getResources().getIdentifier(name,"raw",packname);
				try {
					int i = soundPool.load(GameApp.CTX, id, 1);
					soundIds.put(id,i);
				} catch (Exception e) {
					// shortcut: skips non-audio raw resources bundled by libraries (e.g. firebase_common_keep.xml); upgrade to an explicit sound name allow-list if a real sound ever gets skipped this way
					Log.w("Sound", "Skipped non-audio raw resource: " + name, e);
				}
			}
		}
	}

	public static void MAIN(Context ctx,int id,boolean loop){
		mPlayer = MediaPlayer.create(ctx, id);
		mPlayer.setLooping(loop);
	}
	
	public static void PLAY(){
		if (!mPlayer.isPlaying()){
			mPlayer.start();
		}
	}
	
	public static void STOP(){
		if (mPlayer.isPlaying()){
			mPlayer.pause();
		}
	}

	public static void PLAY(int id){
		Integer i = soundIds.get(id);
		soundPool.play(i,1.0f, 1.0f, 1, 0, 1);
	}
	
	
}
