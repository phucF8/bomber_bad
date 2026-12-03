package sprites;

import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Paint.Align;
import android.graphics.Typeface;
import android.util.Log;

import ha.gapps.game.badbomb.GameView;
import sprites.effects.TextGame;

public class GameInfor extends Sprite {

	private GameObject gobPower;
	private GameObject gobBomb;
	private GameObject gobEnemy;
	private TextGame txtPower;
	private TextGame txtBomb;
	private TextGame txtEnemy;
	
	public GameInfor(GameView gv) {
		super(gv);
		gobPower = new GameObject(gv.scrPlay,"power.png",GameView.width/gv.RATEWW-2 ,GameView.height/gv.RATEHH - 2,4,4);
		txtPower = new TextGame(gv.scrPlay,2,4);
		txtPower.setText(String.valueOf(gv.app.power));
		txtPower.xo = GameView.width/GameView.RATEW - 4;
		txtPower.yo = GameView.height/GameView.RATEH - 2;

		gobBomb = new GameObject(gv.scrPlay,"bomb_icon.png",GameView.width/GameView.RATEW - txtPower.w - gobPower.w - 4 ,GameView.height/gv.RATEHH - 2,4,4);
		gobEnemy = new GameObject(gv.scrPlay,"enemy_icon.png",GameView.width/gv.RATEWW-2 ,GameView.height/gv.RATEHH-8,4,4);

		txtBomb = new TextGame(gv.scrPlay,2,4);
		txtBomb.setText(String.valueOf(gv.app.bomb_number));
		txtBomb.xo = GameView.width/GameView.RATEW - txtPower.w - 4*2-2;
		txtBomb.yo = GameView.height/GameView.RATEH - 2;

		txtEnemy = new TextGame(gv.scrPlay,2,4);
		txtEnemy.xo = txtPower.xo;
		txtEnemy.yo = gobEnemy.yo;
		if (gv.mtrx!=null)
			txtEnemy.setText(String.valueOf(gv.mtrx.enemiesNum));
	}

	public void update() {
		gobPower.xo = GameView.width/gv.RATEW - 2;
		gobPower.yo = GameView.height/gv.RATEH - 2;
		txtPower.xo = GameView.width/GameView.RATEW - 4;
		txtPower.yo = GameView.height/GameView.RATEH - 2;
		txtPower.setText(String.valueOf(gv.app.power));
		gobBomb.xo = GameView.width/GameView.RATEW - txtPower.w - gobPower.w - 4;
		gobBomb.yo = GameView.height/gv.RATEHH - 2;
		txtBomb.xo = GameView.width/GameView.RATEW - txtPower.w - 4*2-2;
		txtBomb.yo = GameView.height/GameView.RATEH - 2;
		txtBomb.setText(String.valueOf(gv.app.bomb_number));
		gobEnemy.xo = gobPower.xo;
		gobEnemy.yo = GameView.height/gv.RATEHH-8;
		txtEnemy.xo = txtPower.xo;
		txtEnemy.yo = gobEnemy.yo;
		txtEnemy.setText(String.valueOf(gv.mtrx.enemiesNum));

	}
	
	

}
