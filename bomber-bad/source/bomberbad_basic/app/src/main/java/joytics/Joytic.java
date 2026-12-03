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
	public void touch1(MotionEvent e){
		xe = e.getX()/GameView.RATE;
		ye = e.getY()/GameView.RATE;
		float xe1 = xe;
		float ye1 = ye;
		int count = e.getPointerCount();
		if (count>1){
			xe1 = e.getX(1)/GameView.RATE;
			ye1 = e.getY(1)/GameView.RATE;
		}
		
		
		switch (e.getAction()) {
		case MotionEvent.ACTION_POINTER_1_UP:
			move = -1;
			break;
		case MotionEvent.ACTION_POINTER_2_UP:
			shoot = false;
			break;
		case MotionEvent.ACTION_UP://count = 1; allway
			move = -1;
			break;
		default:
			if (count>1){
				if (xe1>240){
					shoot = true;
				}else{
					move(xe1, ye1);
				}
			}
			
			if (xe>240){
				shoot = true;
			}else{
				move(xe,ye);
				
				
				
				
				
				
				
				
				
				
//				int x = (int) (dx/42);
//				int y = (int) (dy/42);
				
				
				
				
				
				
				
				
				
				
				
				
				
				
				
//				if (y<=-1){
//					if (x<=-1){
//						move = LEFTUP;
//					}else if (x==0){
//						move = UP;
//					}else if (x>=1){
//						move = RIGHTUP;
//					}
//				}else if (y == 0){
//					if (x<=-1){
//						move = LEFT;
//					}else if (x>=1){
//						move = RIGHT;
//					}
//				}else if (y>=1){
//					if (x<=-1){
//						move = LEFTDOWN;
//					}else if (x==0){
//						move = DOWN;
//					}else if (x>=1){
//						move = RIGHTDOWN;
//					}
//				}
			}
			break;
		}
	}
	
//	public void touch(MotionEvent e){
//		float xe = e.getX()/GameView.RATE;
//		float ye = e.getY()/GameView.RATE;
//		float xe1 = xe;
//		float ye1 = ye;
//		int count = e.getPointerCount();
//		if (count>1){
//			xe1 = e.getX(1)/GameView.RATE;
//			ye1 = e.getY(1)/GameView.RATE;
//		}
//		
//		switch (e.getAction()) {
//		case MotionEvent.ACTION_POINTER_1_UP:
//		case MotionEvent.ACTION_POINTER_2_UP:
//		case MotionEvent.ACTION_UP://count = 1; allway
//			move = 0;
//			break;
//		case MotionEvent.ACTION_DOWN:
//			if (xe<240){
//				move(xe,ye);
//			}else{
//				shoot = true;
//			}
//			break;
//		default:
//			if (xe<240){
//				move(xe,ye);
//			}
//			break;
//		}
//	}
	
	private void move(float xe,float ye){
		float dx = xe - xmove;
		float dy = ye - ymove;
		
		//xac dinh goc a
		//xac dinh vx,vy
		//xac dinh luon ani
		//khi dan ban chi can vx vy
		
		double a = Math.toDegrees(Math.atan2(dy, dx));
		int t = (int)(a/22.5);
		Log.v("MyDebug","a = "+t);
		
		switch (t) {
		case -3:
		case -4://UP
		case -5:
			move = UP;
			break;
		case 3:
		case 4://DOWN
		case 5:
			move = DOWN;
			break;
		case -6:
		case -7:
		case 7://LEFT
		case 8:
		case 6:
			move = LEFT;
			break;
		case -1:
		case -2:
		case 0://RIGHT
		case 1:
		case 2:
			move = RIGHT;
			break;
		}
		
//		double cosa = Math.cos(a);
//		double sina = Math.sin(a);
		
		
	}
	
//	private void move(float x,float y){
//		float dx = x - xmove;
//		float dy = y - ymove;
//		float rate = dx/dy;
//		if (rate>0){
//			if (rate>1){
//				if (dx>0){
//					move = RIGHT;
//				}else{
//					move = LEFT;
//				}
//			}else{
//				if (dy>0){
//					move = DOWN;
//				}else{
//					move = UP;
//				}
//			}
//		}else{
//			if (rate<-1){
//				if (dx>0){
//					move = RIGHT;
//				}else{
//					move = LEFT;
//				}
//			}else{
//				if (dy>0){
//					move = DOWN;
//				}else{
//					move = UP;
//				}
//			}
//		}
//	}
	
	
	
	private void touch(int t,int action){
		switch (t) {
		case 0:
			move = LEFT;
			break;
		case 1:
			move = RIGHT;
			break;
		default:
			switch (action) {
			case MotionEvent.ACTION_POINTER_1_DOWN:
			case MotionEvent.ACTION_POINTER_2_DOWN:
			case MotionEvent.ACTION_DOWN:
				shoot = true;
				break;
			}
			break;
		}
	}
	
	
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
