package joytics;

import ha.gapps.game.badbomb.GameView;
import res.ResHandler;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Paint.Style;
import android.util.Log;
import android.view.MotionEvent;

public class Joytic {
	
	public static final int LEFT = 1;
	public static final int RIGHT = 0;
	public static final byte UP = 3;
	public static final byte DOWN = 2;
	
	public static final byte LEFTUP = 3;
	public static final byte RIGHTDOWN = -4;
	public static final byte RIGHTUP = 4;
	public static final byte LEFTDOWN = -3;
	
	public byte move = -1;
	public boolean shoot;
	public boolean attack;
	
	private Paint pa = new Paint();
	{
		pa.setColor(Color.BLUE);
		pa.setStyle(Style.STROKE);
	}
	private Bitmap bmMove,bmShoot;//,bmM;
	private GameView gv;
	private float xm,ym;
	
	public Joytic(GameView gv){
		this.gv = gv;
		bmMove = ResHandler.GetBitmap("move.png");
		bmShoot = ResHandler.GetBitmap("shoot.png");
//		bmM = gv.getBitmap("move.png");
		xmove = 64;
		ymove = (int) (GameView.height/GameView.RATE - 64);
		xshoot = (int) (GameView.width/GameView.RATE - 48);
		yshoot = (int) (GameView.height/GameView.RATE - 48);
	}
	
	public void draw(Canvas c){
		c.drawBitmap(bmMove, xmove - 64,ymove - 64,null);
		c.drawBitmap(bmShoot, xshoot - 64,yshoot - 64,null);
	}
	
	private int xmove = 64,xshoot;
	private int ymove = 320-64,yshoot;
	
	private float xe,ye;

	
	
	private float x,y,x1,y1;
	public boolean touch(MotionEvent e){
		x=0;y=-1;x1=-1;y1=-1;
		int count = e.getPointerCount();
		if (count > 1){
			x = e.getX(0)/GameView.RATE;
			y = e.getY(0)/GameView.RATE;
			x1 = e.getX(1)/GameView.RATE;
			y1 = e.getY(1)/GameView.RATE;
		}else{
			x = e.getX()/GameView.RATE;
			y = e.getY()/GameView.RATE;
			x1=-1;
		}
		if (y<GameView.height/2/GameView.RATE)
			return true;
		switch (e.getAction()) {
		case MotionEvent.ACTION_DOWN:
		case MotionEvent.ACTION_POINTER_1_DOWN:
			if (x<GameView.width/2/GameView.RATE){
				controllMoving(x, y);
			}else{
				shoot = true;
			}
			break;
		case MotionEvent.ACTION_POINTER_2_DOWN:
			if (x1>GameView.width/2/GameView.RATE){
				shoot = true;
			}else{
				controllMoving(x1, y1);
			}
			break;
		case MotionEvent.ACTION_POINTER_1_UP:
			if (x<GameView.width/2/GameView.RATE){
				move = -1;
			}else{
				shoot = false;
			}
			break;
		case MotionEvent.ACTION_POINTER_2_UP:
			if (x1>GameView.width/2/GameView.RATE){
				shoot = false;
			}else{
				move = -1;
			}
			break;
		case MotionEvent.ACTION_UP:
			shoot = false;
			move = -1;
			break;
		case MotionEvent.ACTION_MOVE:
			if (x<GameView.width/2/GameView.RATE){
				controllMoving(x, y);
			}else{
				shoot = true;
			}
			if (count>1){
				if (x1<GameView.width/2/GameView.RATE){
					controllMoving(x1, y1);
				}else{
					shoot = true;
				}
			}
			break;
		}
		return true;
	}
	
	
	float xmov;
	float ymov;
	
	private void controllMoving(float x,float y){
		xmov = x;
		ymov = y;
		float dx = x - xmove;
		float dy = y - ymove;
		if (Math.abs(dx)>Math.abs(dy)){
			if (dx>0){
				move = 0;
			}else{
				move = 1;
			}
		}else{
			if (dy>0){
				move = 2;
			}else{
				move = 3;
			}
		}
	}
}
