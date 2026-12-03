package sprites;

import ha.gapps.game.badbomb.GameView;
import static ha.gapps.game.badbomb.GameSetting.*;

public class Enemy6 extends Enemy {

	private boolean lock;
	private long t_lock;
	
	public Enemy6(GameView gv) {
		super(gv);
		path = "enemy6.png";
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
		return  v==0||v==100||v==1;
	}
	@Override
	protected void clearU(){
		for (int i = 0; i < wT; i++) {
			if (gv.mtrx.map[xT + i][yT] == 0)
				gv.mtrx.map[xT + i][yT] = -id;
			if (gv.mtrx.map[xT + i][yT + hT] < 0)
				gv.mtrx.map[xT + i][yT + hT] = 0;
		}
	}
	@Override
	protected void clearD(){
		for (int i = 0; i < wT; i++) {
			if (gv.mtrx.map[xT + i][yT - 1]<0)
				gv.mtrx.map[xT + i][yT - 1] = 0;
			if (gv.mtrx.map[xT + i][yT + hT - 1]==0)
				gv.mtrx.map[xT + i][yT + hT - 1] =  -id;
		}
	}
	@Override
	protected void clearR(){
		for (int i = 0; i < hT; i++) {
			if (gv.mtrx.map[xT + wT - 1][yT + i]==0)
				gv.mtrx.map[xT + wT - 1][yT + i] = -id;
			if (gv.mtrx.map[xT - 1][yT + i]<0)
				gv.mtrx.map[xT - 1][yT + i] = 0;
		}
	}
	@Override
	protected void clearL(){
		for (int i = 0; i < hT; i++) {
			if (gv.mtrx.map[xT][yT + i]==0)
				gv.mtrx.map[xT][yT + i] = -id;
			if (gv.mtrx.map[xT + wT][yT + i]<0)
				gv.mtrx.map[xT + wT][yT + i] = 0;
		}
	}
}
