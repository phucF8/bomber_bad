package screens;

import ha.gapps.game.badbomb.GameView;
import core.button.ButtonGame;
import core.screen.Screen;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.MotionEvent;

public class TopScreen extends Screen {

	private String title = "BAD BOMB";
	public ButtonGame btStart;
	private Bitmap bmRight,bmLeft;

	private Paint paTitle = new Paint();
	private int font_size = 80;

	public TopScreen(GameView gv) {
		super(gv);
		btStart = new ButtonGame(gv, 290, 158, "START");
		paTitle.setARGB(255, 26, 105, 24);
		paTitle.setTextSize(font_size);
		status = 1;
		bmRight = gv.resMng.getBitmap("right.png");
		bmLeft = gv.resMng.getBitmap("left.png");
		pa.setStyle(Paint.Style.FILL_AND_STROKE);
	}

	@Override
	public void draw(Canvas c) {
		switch (status) {
		case 0:
			c.drawText("level " + gv.app.level_select,GameView.width/GameView.RATE / 2, GameView.height /GameView.RATE/ 2, gv.mtrx.paFontSmal);
			if (System.currentTimeMillis() - t_ready > 500){
				hide();
				gv.play();
			}
			break;
		case 1:
			switch (gv.status) {
			case 0:
				break;
			case -1:
				String str = "try again";
				c.drawText(str, GameView.width/GameView.RATE / 2-1, GameView.height/GameView.RATE / 2+1, gv.mtrx.paFontSmalShadown);
				c.drawText(str, GameView.width/GameView.RATE / 2, GameView.height/GameView.RATE / 2, gv.mtrx.paFontSmal);
				break;
			case 1:
				str = "level " + (gv.app.level_select - 1) + " clear";
				c.drawText(str, GameView.width/GameView.RATE / 2-1, GameView.height/GameView.RATE / 2+1, gv.mtrx.paFontSmalShadown);
				c.drawText(str, GameView.width/GameView.RATE / 2, GameView.height/GameView.RATE / 2, gv.mtrx.paFontSmal);
				break;
			case 100:
				String strlevel = "level " + gv.app.level_select+ (gv.app.level_select > gv.app.level ? " LOCK" : "");
				c.drawText(strlevel,GameView.width/GameView.RATE / 2-1, GameView.height /GameView.RATE/ 2+1, gv.mtrx.paFontSmalShadown);
                c.drawText(strlevel,GameView.width/GameView.RATE / 2, GameView.height /GameView.RATE/ 2, gv.mtrx.paFontSmal);
                c.drawBitmap(bmLeft,GameView.width/GameView.RATE / 8-16, GameView.height /GameView.RATE/ 2-16,null);
				c.drawBitmap(bmRight, GameView.width * 7/GameView.RATE / 8-16, GameView.height/GameView.RATE / 2-16, null);
				if (!gv.mtrx.isAssetsMap) {
					c.drawText("EDIT MAP", GameView.width / GameView.RATE / 2 - 1, GameView.height / GameView.RATE / 2 + 1+48, gv.mtrx.paFontSmalShadown);
					c.drawText("EDIT MAP", GameView.width / GameView.RATE / 2, GameView.height / GameView.RATE / 2+48, gv.mtrx.paFontSmal);
				}
				break;
			}
			break;
		}
	}

	@Override
	public boolean onTouchEvent(MotionEvent e) {
		if (status != 1) return false;
		float xmouse = e.getX();
		float ymouse = e.getY();
		if (e.getAction() == MotionEvent.ACTION_DOWN) {
				if (ymouse < GameView.height/3 || ymouse > GameView.height/3*2)
					return false;
				if (xmouse < GameView.width/3) {
					if (gv.status == 100)
						if (gv.app.level_select > 1) {
							gv.app.level_select--;
						}
				} else if (xmouse > GameView.width/3*2) {
					if (gv.status == 100)
						gv.app.level_select++;
				}else {
					if (!gv.mtrx.isAssetsMap){
						if (ymouse>GameView.height/2){
							gv.myMap();
						}else{
							gv.play();
						}
					}else if (gv.app.level_select<=gv.app.level)
						gv.play();
				}

		}

		return false;
	}

	long t_ready;
	private void showReady(){
		t_ready = System.currentTimeMillis();
		status = 0;
	}

	public void show() {
		status = 1;
	}
	
	public void hide(){
		status = -1;
	}









}
