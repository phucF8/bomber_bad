package core;

import ha.gapps.game.badbomb.GameView;

import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Paint.Align;
import android.graphics.Paint.Style;
import android.graphics.Typeface;

public class GameCore {
	
	public int step = 8;
	public Paint pa = new Paint();
	public GameView gv = null;
	
	public int font_size = 32;

	public GameCore(GameView gv){
		this.gv = gv;
		pa.setARGB(255, 26, 105, 24);
		pa.setStyle(Style.STROKE);
		pa.setTextAlign(Align.CENTER);
		
		//pa.setTypeface(Typeface.createFromAsset(gv.getContext().getAssets(), "SnackerComic.ttf"));
		pa.setTextSize(font_size);
		
	}
	
}
