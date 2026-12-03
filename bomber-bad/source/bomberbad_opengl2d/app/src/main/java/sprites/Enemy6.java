package sprites;

import ha.gapps.game.badbomb.GameView;

public class Enemy6 extends Enemy {

	private boolean lock;
	private long t_lock;
	
	public Enemy6(GameView gv) {
		super(gv);
//		bmp = gv.resMng.getBitmap("enemy6.png");
		tupdate = 80;
		bmX = 11;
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
		for (int i = 0; i < w; i++) {
			if (gv.mtrx.map[x + i][y] == 0)
				gv.mtrx.map[x + i][y] = -id;
			if (gv.mtrx.map[x + i][y + h] < 0)
				gv.mtrx.map[x + i][y + h] = 0;
		}
	}
	@Override
	protected void clearD(){
		for (int i = 0; i < w; i++) {
			if (gv.mtrx.map[x + i][y - 1]<0)
				gv.mtrx.map[x + i][y - 1] = 0;
			if (gv.mtrx.map[x + i][y + h - 1]==0)
				gv.mtrx.map[x + i][y + h - 1] =  -id;
		}
	}
	@Override
	protected void clearR(){
		for (int i = 0; i < h; i++) {
			if (gv.mtrx.map[x + w - 1][y + i]==0)
				gv.mtrx.map[x + w - 1][y + i] = -id;
			if (gv.mtrx.map[x - 1][y + i]<0)
				gv.mtrx.map[x - 1][y + i] = 0;
		}
	}
	@Override
	protected void clearL(){
		for (int i = 0; i < h; i++) {
			if (gv.mtrx.map[x][y + i]==0)
				gv.mtrx.map[x][y + i] = -id;
			if (gv.mtrx.map[x + w][y + i]<0)
				gv.mtrx.map[x + w][y + i] = 0;
		}
	}
}
