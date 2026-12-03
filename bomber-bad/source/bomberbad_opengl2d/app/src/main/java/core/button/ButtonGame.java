package core.button;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.view.MotionEvent;

import core.sprite.Sprite;
import ha.gapps.game.badbomb.GameView;

public class ButtonGame extends Sprite {

	private String text = "";
	
	public ButtonGame(GameView gv, float x, float y, String text) {
		super(gv);
		this.x = x;
		this.y = y;
		this.text = text;
		this.w = 100;
		this.h = 50;
		//setBitmap(gv.getBitmap("button.png"));
	}
	
	public void setBitmap(Bitmap bmp){
		this.bmp = bmp;
		w = bmp.getWidth();
		h = bmp.getHeight();
		src = new Rect(0, 0, bmp.getWidth(), bmp.getHeight());
		dst.left = (int)(x-w/2);
		dst.right = (int)(x+w/2);
		dst.top = (int)(y-h/2);
		dst.bottom = (int)(y+h/2);
	}
	
	public void setText(String text){
		this.text = text;
	}
	
	
	@Override
	public void draw(Canvas c) {
		if (bmp!=null){
			c.drawBitmap(bmp, src, dst, null);
		}else{
			c.drawRect(x-w/2, y-h/2, x+w/2, y+h/2, pa);
		}
		c.drawText(text, x, y + font_size/3, pa);
	}
	
	@Override
	public void update() {

	}
	
	@Override
	public boolean onTouchEvent(MotionEvent e) {
		float xmouse = e.getX()/gv.RATE;
		float ymouse = e.getY()/gv.RATE;
		return !(xmouse<x-w/2 || xmouse>x+w/2 || ymouse<y-h/2 || ymouse>y+h/2);
	}
	
}
