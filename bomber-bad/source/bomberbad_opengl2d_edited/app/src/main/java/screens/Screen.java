package screens;

import android.view.MotionEvent;
import ha.gapps.game.badbomb.GameView;
import sprites.GameButton;
import sprites.GroupSprite;
import sprites.Sprite;

public class Screen extends GroupSprite {

	public Screen(GameView gv){
		super(gv);
		gv.screens.add(this);
	}





	public void touch(MotionEvent e) {
		float ex = e.getX()/gv.RATEW;
		float ey = (gv.height - e.getY())/gv.RATEH;
		for(int i = 0; i< sprites.size(); i++){
			Sprite obj = sprites.get(i);
			if (obj instanceof GameButton){
				((GameButton) obj).isOnClick(ex,ey);
			}
		}
	}
}
