package screens;

import ha.gapps.game.badbomb.GameView;
import sprites.GameButton;
import sprites.GameObject;

public class TopScreen extends Screen {

	private GameButton btGame;
	private GameObject gob;
	private GameObject gobBlack;

	public TopScreen(GameView gv) {
		super(gv);
		gobBlack = new GameObject(this,"scr_black.png",120f/2,80f/2,240f/2,160f/2);
		gob = new GameObject(this,"scr_top.png",120f/2,80f/2,240f/2,160f/2);
		//new GameObject(this,"top_title.png",1088/2f,750f - 150f / 2,1080f,150f);
		btGame = new GameButton(this, "top_play.png", 370f/4+50f/4, 160f/4, 50f/2, 50f/2, new GameButton.OnClickListener() {
			@Override
			public void onClick() {
				TopScreen.this.gv.level();
			}
		});
	}

	@Override
	public void update() {
		super.update();
		btGame.xo = GameView.width/gv.RATEW - 12.5f;
		gob.xo = GameView.width/gv.RATEW/2;
		gobBlack.xo = GameView.width/gv.RATEW/2;
		gobBlack.ww = GameView.width/gv.RATEW;
	}
}
