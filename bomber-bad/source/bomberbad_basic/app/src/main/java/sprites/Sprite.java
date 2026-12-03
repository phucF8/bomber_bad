package sprites;

import ha.gapps.game.badbomb.GameSetting;
import ha.gapps.game.badbomb.GameView;
import ha.gapps.game.badbomb.MapGame;

import java.io.BufferedInputStream;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;


import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.util.Log;

public abstract class Sprite extends GameSetting {
	public int id;
	public int x,y,drct;	//x y o day ko tinh theo pixel - no tinh theo xgridsmall , ygirdsmall
	protected int w,h;
	public Bitmap bmp;
	public int angle;
	public int xframe,yframe;
	public int xframesize,yframesize;
	public int xframestep,yframestep;
	
	
	public boolean invisible = true;
	
	protected GameView gv;
	
	public Sprite(GameView gv) {
		this.gv = gv;
	}
	
	protected Bitmap attachBitmap(String bitmapname){
		BufferedInputStream buf;
		try {
			buf = new BufferedInputStream( GameView.CTX.getAssets().open(bitmapname),8192);
			bmp = BitmapFactory.decodeStream(buf);
			return bmp;
		} catch (IOException e) {
			e.printStackTrace();
		}
		return null;
	}
	
	public abstract void draw(Canvas c);
	
	public abstract void update();
	
}
