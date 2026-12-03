package ha.gapps.game.badbomb;

import android.app.Application;
import android.content.Context;
import android.content.SharedPreferences;

import sounds.Sound;

public class GameApp extends Application {
	
	public static boolean TEST = false;
    public static Context CTX;
    public byte mode;
	public int[][] mtrx;
	public int w,h;
	
	public int level,score;
	public int level_select;
	public byte power,bomb_number;
	private SharedPreferences prefs = null;
	public String hotgameid;

	@Override
	public void onCreate() {
		super.onCreate();
		CTX = getApplicationContext();
		Sound.INIT();
	}
	
	public void save(){
		SharedPreferences.Editor editor = prefs.edit();
		editor.putInt("level", level);
		editor.putInt("score", score);
		editor.putInt("power", power);
		editor.putInt("bomb_number", bomb_number);
		editor.putString("hotgameid", hotgameid);
		editor.commit();
	}
	
	public void load(){
		prefs = getSharedPreferences("matrix.world.bomber_anonymous", MODE_PRIVATE);
		level = prefs.getInt("level", 1);
		level_select = level = 1;
		score = prefs.getInt("score", 0);
		power = (byte)prefs.getInt("power", 1);
		bomb_number = (byte)prefs.getInt("bomb_number", 1);
		hotgameid = prefs.getString("hotgameid", null);
	}
}