package screens;

import ha.gapps.game.badbomb.GameView;
import ha.gapps.game.badbomb.R;
import sounds.Sound;
import sprites.GameButton;
import sprites.GameObject;
import sprites.effects.CharacterSprite;
import sprites.effects.TextGame;

public class LevelScreen extends Screen {
	private final TextGame txtLevel;
	private final GameButton btNext,btBack,btPlay;
	private final GameObject gobBlack;

//	private final TextGame txtLevel;


	public LevelScreen(final GameView gv) {
		super(gv);
		gobBlack = new GameObject(this,"scr_black.png",120f/2,80f/2,240f/2,160f/2);
		btNext = new GameButton(this, "level_next.png", 370f/4+50f/4, 160f/4, 50f/2, 50f/2, new GameButton.OnClickListener() {
			@Override
			public void onClick() {
				gv.nextLevel();
				txtLevel.setText("LEVEL "+gv.app.level_select);
			}
		});
		btBack = new GameButton(this, "level_back.png", 50f/4, 160f/4, 50f/2, 50f/2, new GameButton.OnClickListener() {
			@Override
			public void onClick() {
				gv.backLevel();
				txtLevel.setText("LEVEL "+gv.app.level_select);
			}
		});
		btPlay = new GameButton(this, "level_play.png", 120f/2,80f/2, 50f/2, 50f/2, new GameButton.OnClickListener() {
			@Override
			public void onClick() {
				if (gv.app.level_select <= gv.app.level) {
					Sound.PLAY(R.raw.true_touch);
					gv.play();
				}else{
					Sound.PLAY(R.raw.failed);
				}
			}
		});
		txtLevel = new TextGame(this,9,8);
		txtLevel.setAlign(2);
		txtLevel.setText("LEVEL "+gv.app.level_select);
		txtLevel.yo = 80f/2;
	}

	@Override
	public void update() {
		super.update();
		btNext.xo = GameView.width/gv.RATEW - 12.5f;
		btBack.xo = 12.5f;
		txtLevel.xo =  GameView.width/gv.RATEW/2;
		btPlay.xo = txtLevel.xo;
		gobBlack.xo = GameView.width/gv.RATEW/2;
		gobBlack.ww = GameView.width/gv.RATEW;
	}
}
