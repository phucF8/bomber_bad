package sprites;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import java.io.BufferedInputStream;
import java.io.IOException;
import ha.gapps.game.badbomb.GameSetting;
import ha.gapps.game.badbomb.GameView;

public abstract class Sprite extends GameSetting {
	public int id;
	public int x,y,drct;	//x y o day ko tinh theo pixel - no tinh theo xgridsmall , ygirdsmall
	public int w,h;
	public int bmX,bmY;
	public int angle;
	public int xframe,yframe;
	public int xframesize,yframesize;
	public int xframestep,yframestep;
	
	
	public boolean invisible = true;
	
	protected GameView gv;
	
	public Sprite(GameView gv) {
		this.gv = gv;
	}
	
	public abstract void draw(GameView c);
	
	public abstract void update();
	
}
