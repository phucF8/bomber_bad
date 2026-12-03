package screens;

import ha.gapps.game.badbomb.GameView;
import sprites.GameButton;
import sprites.GameObject;

public class LoseScreen extends Screen {
	private final GameObject gob;
	private final GameButton btPlay;
	private final GameObject gobBlack;

	public LoseScreen(GameView gv) {
		super(gv);
		gobBlack = new GameObject(this,"scr_black.png",120f/2,80f/2,240f/2,160f/2);
		gob = new GameObject(this,"scr_lose.png",120f/2,80f/2,240f/2,160f/2);
		//new GameObject(this,"top_title.png",1088/2f,750f - 150f / 2,1080f,150f);
		btPlay = new GameButton(this, "top_play.png", 370f/4+50f/4, 160f/4, 50f/2, 50f/2, new GameButton.OnClickListener() {
			@Override
			public void onClick() {
				LoseScreen.this.gv.play();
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
