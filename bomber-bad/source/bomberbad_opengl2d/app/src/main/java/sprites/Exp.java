package sprites;

import android.graphics.Canvas;

import ha.gapps.game.badbomb.GameView;

public class Exp extends Sprite {
	
	public boolean status;
	
	//public Sound sndExp = new Sound();
	
	public Exp(GameView gv) {
		super(gv);
		w = h = sizeTile;
//		attachBitmap("exp.png");
		//sndExp.attachSound("exp.mp3", 0);
//		src.right = bmp.getWidth();
//		src.bottom = bmp.getHeight();
	}
	
	double dt,t = System.currentTimeMillis();
	
	@Override
	public void update() {
		if (!status) return;
		dt = System.currentTimeMillis() - t;
		if (dt>100){
			status = false;
		}
		
	}
	
	@Override
	public void draw(GameView c) {
		if (status){
			dst.left = (int) (x*grid);
			dst.top = (int) (y*grid);
			dst.bottom = (int) (dst.top+sizeTile*grid);
			dst.right = (int) (dst.left+sizeTile*grid);
//			c.drawBitmap(bmp, src,dst, null);
		}
	}
	
	public void setPos(int x,int y){
		this.x = x;
		this.y = y;
		status = true;
		t = System.currentTimeMillis();
		//sndExp.start();
		
	}
	
}
