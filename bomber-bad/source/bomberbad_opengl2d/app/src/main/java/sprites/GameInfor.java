package sprites;

import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Paint.Align;
import android.graphics.Rect;
import android.graphics.Typeface;

import ha.gapps.game.badbomb.GameView;

public class GameInfor extends Sprite {

	private Paint paInfo;
	private Rect srcInf = new Rect(0,0,32,32);
	private Rect dstInf = new Rect();
	
	public GameInfor(GameView gv) {
		super(gv);
		paInfo = new Paint();
		Typeface tf = Typeface.createFromAsset(gv.getContext().getAssets(), "fonts/SuperMario256.ttf");
		paInfo.setTypeface(tf);
		paInfo.setTextAlign(Align.RIGHT);
		paInfo.setTextSize(16);
		paInfo.setColor(Color.YELLOW);
		
	}

	@Override
	public void draw(GameView c) {
//		drawInfoEnemiesNumber(c);
//		drawInfoPower(c);
//		drawInfoBombNumber(c);
	}

	private void drawInfoEnemiesNumber(Canvas c){
		srcInf.left = 0;
		srcInf.right = srcInf.left + 32;
		srcInf.top = 0;
		srcInf.bottom = 32;
		dstInf.left = (int) (GameView.width/GameView.RATE - 16);
		dstInf.right = dstInf.left + 16;
		dstInf.top = 16;
		dstInf.bottom = dstInf.top + 16;
		c.drawText(gv.mtrx.enemiesNum+"", GameView.width/GameView.RATE - 16  , dstInf.bottom, paInfo);
		c.drawBitmap(gv.mtrx.bmEnemy, srcInf , dstInf, null);
	}
	

	
	private void drawInfoPower(Canvas c){
		srcInf.left = 0;
		srcInf.right = srcInf.left + 32;
		srcInf.top = 32;
		srcInf.bottom = srcInf.top + 32;
		dstInf.left = (int) (GameView.width/GameView.RATE - 16);
		dstInf.right = dstInf.left + 16;
		dstInf.top = 0;
		dstInf.bottom = dstInf.top + 16;
		c.drawText(gv.app.power+"", GameView.width/GameView.RATE - 16  , dstInf.bottom, paInfo);
		c.drawBitmap(gv.mtrx.bmTiles, srcInf , dstInf, null);
	}
	
	private void drawInfoBombNumber(Canvas c){
		srcInf.left = 32;
		srcInf.right = srcInf.left + 32;
		srcInf.top = 32;
		srcInf.bottom = srcInf.top + 32;
		dstInf.left = (int) (GameView.width/GameView.RATE - 48);
		dstInf.right = dstInf.left + 16;
		dstInf.top = 0;
		dstInf.bottom = dstInf.top + 16;
		c.drawText(gv.app.bomb_number+"", GameView.width/GameView.RATE - 48  , dstInf.bottom, paInfo);
		c.drawBitmap(gv.mtrx.bmTiles, srcInf , dstInf, null);
	}
	
	@Override
	public void update() {
		
	}
	
	

}
