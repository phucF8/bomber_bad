package core.sprite;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.view.MotionEvent;

import core.GameCore;
import ha.gapps.game.badbomb.GameView;

public class Sprite extends GameCore {
	
	public float x,y;
	public float w,h;
	public float angle;
	
	public Bitmap bmp;
	public Rect src,dst = new Rect();
	
	public Sprite(GameView gv) {
		super(gv);
	}
	
	public void draw(Canvas c){
		
	}
	
	public void update(){
		
	}
	
	public boolean onTouchEvent(MotionEvent e){
		return false;
	}
	
	public void reset(){
		
	}
}
