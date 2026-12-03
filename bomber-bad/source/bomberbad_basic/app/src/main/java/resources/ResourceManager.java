package resources;

import ha.gapps.game.badbomb.GameView;

import java.io.BufferedInputStream;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;

public class ResourceManager {
	
	Map<String, Bitmap> bmps = new HashMap<String, Bitmap>();
	
	private GameView gv;
	
	public ResourceManager(GameView gv) {
		this.gv = gv; 
	}
	
	public Bitmap getBitmap(String filename) {
		Bitmap bm = bmps.get(filename);
		if (bm == null){
			bm = attachBitmap(filename);
			bmps.put(filename, bm);
		}
		return bm;
	}
	
	private Bitmap attachBitmap(String bitmapname){
		BufferedInputStream buf;
		try {
			buf = new BufferedInputStream( gv.getContext().getAssets().open(bitmapname));
			return BitmapFactory.decodeStream(buf);
		} catch (IOException e) {
			e.printStackTrace();
			return null;
		}
	}
	
}
