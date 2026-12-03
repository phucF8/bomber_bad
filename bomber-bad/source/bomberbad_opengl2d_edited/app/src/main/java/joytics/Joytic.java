package joytics;

import android.graphics.Bitmap;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Paint.Style;
import android.view.MotionEvent;
import ha.gapps.game.badbomb.GameView;
import sprites.JoticMove;
import sprites.JoyticShoot;
import sprites.Player;

public class Joytic {
	
	public static final int LEFT = 1;
	public static final int RIGHT = 0;
	public static final byte UP = 3;
	public static final byte DOWN = 2;
	
//	public static final byte LEFTUP = 3;
//	public static final byte RIGHTDOWN = -4;
//	public static final byte RIGHTUP = 4;
//	public static final byte LEFTDOWN = -3;
	
	public byte move = -1;
	public boolean shoot;
//	public boolean attack;
	
	private Paint pa = new Paint();
	{
		pa.setColor(Color.BLUE);
		pa.setStyle(Style.STROKE);
	}
	private Bitmap bmMove,bmShoot;//,bmM;
	private GameView gv;
//	private float xm,ym;
	private JoticMove jtMove;
	private JoyticShoot jtShoot;
	
	public Joytic(GameView gv){
		this.gv = gv;
//		bmMove = ResHandler.GetBitmap("move.png");
//		bmShoot = ResHandler.GetBitmap("shoot.png");
////		bmM = gv.getBitmap("move.png");
//		xmove = 64;
//		ymove = (int) (GameView.height/ GameView.RATEH - 64);
//		xshoot = (int) (GameView.width/ GameView.RATEW - 48);
//		yshoot = (int) (GameView.height/ GameView.RATEH - 48);
		jtMove = new JoticMove(gv);
		jtShoot = new JoyticShoot(gv);
//		jtMove.x = xmove;
//		jtMove.y = ymove;
//		jtShoot.x = xshoot;
//		jtShoot.y = yshoot;
	}
	
//	public void draw(Canvas c){
//	}
	

//	private float xe,ye;
//	public void touch1(MotionEvent e){
//		xe = e.getX()/ GameView.RATEW;
//		ye = e.getY()/ GameView.RATEH;
//		float xe1 = xe;
//		float ye1 = ye;
//		int count = e.getPointerCount();
//		if (count>1){
//			xe1 = e.getX(1)/ GameView.RATEW;
//			ye1 = e.getY(1)/ GameView.RATEH;
//		}
//
//
//		switch (e.getAction()) {
//		case MotionEvent.ACTION_POINTER_1_UP:
//			move = -1;
//			break;
//		case MotionEvent.ACTION_POINTER_2_UP:
//			shoot = false;
//			break;
//		case MotionEvent.ACTION_UP://count = 1; allway
//			move = -1;
//			break;
//		default:
//			if (count>1){
//				if (xe1>240){
//					shoot = true;
//				}else{
//					move(xe1, ye1);
//				}
//			}
//
//			if (xe>240){
//				shoot = true;
//			}else{
//				move(xe,ye);
//			}
//			break;
//		}
//	}
	
//	private void move(float xe,float ye){
//		float dx = xe - xmove;
//		float dy = ye - ymove;
//
//		double a = Math.toDegrees(Math.atan2(dy, dx));
//		int t = (int)(a/22.5);
//
//		switch (t) {
//		case -3:
//		case -4://UP
//		case -5:
//			move = UP;
//			break;
//		case 3:
//		case 4://DOWN
//		case 5:
//			move = DOWN;
//			break;
//		case -6:
//		case -7:
//		case 7://LEFT
//		case 8:
//		case 6:
//			move = LEFT;
//			break;
//		case -1:
//		case -2:
//		case 0://RIGHT
//		case 1:
//		case 2:
//			move = RIGHT;
//			break;
//		}
//
////		double cosa = Math.cos(a);
////		double sina = Math.sin(a);
//
//
//	}
	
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
	
	
	
//	private void touch(int t,int action){
//		switch (t) {
//		case 0:
//			move = LEFT;
//			break;
//		case 1:
//			move = RIGHT;
//			break;
//		default:
//			switch (action) {
//			case MotionEvent.ACTION_POINTER_1_DOWN:
//			case MotionEvent.ACTION_POINTER_2_DOWN:
//			case MotionEvent.ACTION_DOWN:
//				shoot = true;
//				break;
//			}
//			break;
//		}
//	}
	
	
	private float x,y,x1,y1;
	public boolean touch(MotionEvent e){
		x=0;y=-1;x1=-1;y1=-1;
		int count = e.getPointerCount();
		if (count > 1){
			x = e.getX(0);/// GameView.RATE;
			y = e.getY(0);/// GameView.RATE;
			x1 = e.getX(1);// GameView.RATE;
			y1 = e.getY(1);// GameView.RATE;
		}else{
			x = e.getX();// GameView.RATE;
			y = e.getY();// GameView.RATE;
			x1=-1;
		}
		switch (e.getAction()) {
		case MotionEvent.ACTION_DOWN:
		case MotionEvent.ACTION_POINTER_1_DOWN:
			if (x< GameView.width/2){
				controllMoving(x, y);
			}else{
				shoot = true;
			}
			break;
		case MotionEvent.ACTION_POINTER_2_DOWN:
			if (x1> GameView.width/2){
				shoot = true;
			}else{
				controllMoving(x1, y1);
			}
			break;
		case MotionEvent.ACTION_POINTER_1_UP:
			if (x< GameView.width/2){
				move = -1;
			}else{
				shoot = false;
			}
			break;
		case MotionEvent.ACTION_POINTER_2_UP:
			if (x1> GameView.width/2){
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
			if (x< GameView.width/2){
				controllMoving(x, y);
			}else{
				shoot = true;
			}
			if (count>1){
				if (x1< GameView.width/2){
					controllMoving(x1, y1);
				}else{
					shoot = true;
				}
			}
			break;
		}
		return true;
	}
	
	

	private void controllMoving(float x,float y){
		float dx = x - jtMove.xT *GameView.RATEW;
		float dy = GameView.height - y - jtMove.yT *GameView.RATEH;
		if (Math.abs(dx)> Math.abs(dy)){
			if (dx>0){
				move = Player.RIGHT;
			}else{
				move = Player.LEFT;
			}
		}else{
			if (dy<0){
				move = Player.UP;
			}else{
				move = Player.DOWN;
			}
		}
	}


	public int getCount() {
		return jtMove.getCount()+jtShoot.getCount();
	}

	public int index(int index) {
		index = jtMove.index(index)+1;
		index = jtShoot.index(index)+1;
		return index;
	}

	public void forRender() {
		jtMove.forRender();
		jtShoot.forRender();
	}

	public void render() {
		jtMove.render();
		jtShoot.render();
	}

	public void texture() {
		jtMove.texture();
		jtShoot.texture();
	}

	public void update(){
		jtMove.update();
		jtShoot.update();
	}

}
