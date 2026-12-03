package screens;

import ha.gapps.game.badbomb.GameView;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.graphics.Paint.Align;
import android.view.MotionEvent;
import core.screen.Screen;
import res.ResHandler;

public class LevelScreen extends Screen {

	int colNum = 6;
	int rowNum = 4; 
	int grid = 80;
	private Paint pa = new Paint();
	private int level = 1,max_level = 12;
	private Bitmap bmNext,bmBack;
	
	public LevelScreen(GameView gv) {
		super(gv);
		bmNext = ResHandler.GetBitmap("next.png");
		bmBack = ResHandler.GetBitmap("back.png");
		w = 320;
		h = 272;
		src = new Rect(0,0,(int)w,(int)h);
		level = gv.app.level;
		load();
		pa.setARGB(255, 26, 105, 24);
		pa.setTypeface(Typeface.createFromAsset(gv.getContext().getAssets(), "CHERL___.TTF"));
		pa.setTextAlign(Align.CENTER);
		pa.setTextSize(font_size);
	}
	
	public void load(){
//		gv.mtrx.load("map/map"+level+".txt");
//		bmp = gv.mtrx.bmTemp;
	}
	
	@Override
	public void draw(Canvas c) {
		switch (status) {
		case 1:
			c.drawText("READY", 160, 160, pa);
			break;
		default:
			c.drawColor(0xFF94CC45);
			dst.left = 80;
			dst.right = dst.left + (int)w;
			dst.top = 0;
			dst.bottom = dst.top + (int)h;
			c.drawBitmap(bmp, src, dst, null);
			c.drawBitmap(bmBack, 0, 80,null);
			c.drawBitmap(bmNext, 400,80, null);
			c.drawText("level "+level, 240, 160, pa);
//			if (level>gv.app.unlock_level){
//				c.drawText("########", 240, 160, pa);
//			}
			if (!gv.mtrx.isAssetsMap)
				c.drawText("MY MAP", 240, 240, pa);
			break;
		}
	}
	
	float xmouse,ymouse;
	@Override
	public boolean onTouchEvent(MotionEvent e) {
		switch (e.getAction()) {
		case MotionEvent.ACTION_UP:
			switch (status) {
			case 1:
				status = 0;
//				gv.play();
				break;
			default:
				xmouse = e.getX()/GameView.RATE;
				ymouse = e.getY()/GameView.RATE;
				if (xmouse<=80){
					if (level>1){
						level--;
						load();
					}
				}else if (xmouse>=400){
					if (level<max_level){
						level++;
						load();
					}
				}else{
//					if (level<=gv.app.unlock_level ){
//						gv.app.level = level;
//						gv.app.save();
//						gv.msgGame.level = "level "+level;
//						status = 1;
//					}
				}
				break;
			}
			break;
		}
		return true;
	}

	public void setLevel(int level) {
		this.level = level;
	}
	
}
