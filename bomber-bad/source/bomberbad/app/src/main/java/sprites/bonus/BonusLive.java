package sprites.bonus;

import ha.gapps.game.badbomb.GameView;
import android.graphics.Rect;

public class BonusLive extends Bonus {

	public BonusLive(GameView gv, float x, float y) {
		super(gv,x,y);
		bmp = gv.resMng.getBitmap("bonus_power.png");
		w = h = 8;
		src = new Rect(0,0,32,32);
	}
	
	

}
