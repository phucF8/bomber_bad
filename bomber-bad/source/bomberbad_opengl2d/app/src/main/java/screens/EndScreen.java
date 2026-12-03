package screens;

import android.graphics.Canvas;
import android.view.MotionEvent;

import core.button.ButtonGame;
import core.screen.Screen;
import ha.gapps.game.badbomb.GameView;

public class EndScreen extends Screen {

	ButtonGame btContinue,btAgain;
	String win = "WIN WIN";
	String lose = "YOU LOSE";
	
	public EndScreen(GameView gv) {
		super(gv);
		btContinue = new ButtonGame(gv,240,160,"next level");
		btAgain = new ButtonGame(gv,240,btContinue.y+60,"play again");
	}
	
	@Override
	public void draw(Canvas c) {
		if (status == 0){
			if (gv.status == 1){
				c.drawText(win, btContinue.x, btContinue.y - 60, pa);
				btContinue.draw(c);
			}else{
				c.drawText(lose, btContinue.x, btAgain.y - 60, pa);
			}
			btAgain.draw(c);
		}else{
			c.drawText("READY", 160, 160, pa);
		}
		
	}
	
	@Override
	public boolean onTouchEvent(MotionEvent e) {
		if (e.getAction() == MotionEvent.ACTION_UP){
			if (status == 0){
				if (gv.status == 1){
					if (btContinue.onTouchEvent(e)){
						status = 1;
					}
				}
				if (btAgain.onTouchEvent(e)){
					status = 1;
				}
			}else{
//				gv.play();
			}
		}
		return true;
	}

}
