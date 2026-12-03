package sprites;

import ha.gapps.game.badbomb.GameView;
import joytics.Joytic;
import static ha.gapps.game.badbomb.GameSetting.*;

public class Enemy7 extends Enemy {

	private boolean lock;
	private long t_lock;
	
	public Enemy7(GameView gv) {
		super(gv);
		path = "enemy7.png";
		texture();
	}
	
	@Override
	protected void thingMoveSt() {
		super.thingMoveSt();
	}
	
	@Override
	public void update() {
		super.update();
		if (lock && System.currentTimeMillis() - t_lock >= 1000){
			lock = false;
		}
	}
	
	@Override
	protected void thingMove() {
		super.thingMove();
	}
	
	@Override
	protected boolean canMove(int x,int y){
		if (y<0 || y>=HEIGHT_BY_GRID || x<0 || x>=WIDTH_BY_GRID) return false;
		int v = gv.mtrx.map[x][y]; 
		switch (v) {
		case 1://crash with wall
			breakWall();
			break;
		}
		return  v==0||v==100;
	}
	
	private void breakWall(){
		float xpx = xT *4+16f;
		float ypx = yT *4+16f;
		int xT = (int) (xpx/32);
		int yT = (int) (ypx/32);
		switch (drct) {
		case Joytic.LEFT:
			gv.mtrx.setMap(xT-1, yT, 0);
			break;
		case Joytic.RIGHT:
			gv.mtrx.setMap(xT+1, yT, 0);
			break;
		case Joytic.UP:
			gv.mtrx.setMap(xT, yT-1, 0);
			break;
		case Joytic.DOWN:
			gv.mtrx.setMap(xT, yT+1, 0);
			break;
		}
	}
	
}
