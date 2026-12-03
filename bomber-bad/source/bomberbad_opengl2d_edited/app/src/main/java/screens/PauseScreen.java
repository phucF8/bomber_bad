package screens;

import ha.gapps.game.badbomb.GameView;
import sprites.GameButton;
import sprites.GameObject;

public class PauseScreen extends Screen {
	private final GameObject gob;
	private final GameButton btPlay;
	private final GameObject gobBlack;

	public PauseScreen(GameView gv) {
		super(gv);
		gobBlack = new GameObject(this,"scr_black.png",120f/2,80f/2,240f/2,160f/2);
		gob = new GameObject(this,"scr_pause.png",120f/2,80f/2,240f/2,160f/2);
		btPlay = new GameButton(this, "top_play.png", 370f/4+50f/4, 160f/4, 50f/2, 50f/2, new GameButton.OnClickListener() {
			@Override
			public void onClick() {
				PauseScreen.this.gv.resume();
			}
		});
	}

	@Override
	public void update() {
		super.update();
		gob.xo = GameView.width/gv.RATEW/2;
		btPlay.xo = GameView.width/gv.RATEW - 12.5f;
		gobBlack.xo = GameView.width/gv.RATEW/2;
		gobBlack.ww = GameView.width/gv.RATEW;

	}
}
