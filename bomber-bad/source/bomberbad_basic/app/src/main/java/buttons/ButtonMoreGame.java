package buttons;

import ha.gapps.game.badbomb.GameView;
import android.content.Intent;
import android.net.Uri;
import android.view.MotionEvent;
import core.button.ButtonGame;
import res.ResHandler;

public class ButtonMoreGame extends ButtonGame {

	public ButtonMoreGame(GameView gv, float x, float y, String text) {
		super(gv, x, y, "");
		setBitmap(ResHandler.GetBitmap("more_game_button.png"));
	}
	
	@Override
	public boolean onTouchEvent(MotionEvent e) {
		if (super.onTouchEvent(e)){
		    //final String appPackageName = getPackageName(); // getPackageName() from Context or Activity object
	    	try {
	    		gv.getContext().startActivity(new Intent(Intent.ACTION_VIEW, Uri.parse("market //details?id=ha.gapps")));
	    	} catch (android.content.ActivityNotFoundException anfe) {
	    		gv.getContext().startActivity(new Intent(Intent.ACTION_VIEW, Uri.parse("https://play.google.com/store/apps/developer?id=HA+GAPPS")));
	    	}
			return true;
		}else
			return false;
	}

}
