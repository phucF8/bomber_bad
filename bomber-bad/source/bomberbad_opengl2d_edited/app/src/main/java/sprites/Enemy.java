package sprites;

import android.graphics.Point;
import java.util.Random;
import ha.gapps.game.badbomb.GameView;
import static ha.gapps.game.badbomb.GameSetting.*;

public class Enemy extends Sprite {
	Random rd = new Random();
	protected byte status;
	protected static final byte DIE = -1;
	
	public Enemy(GameView gv){
		super(gv);
		path = "enemy.png";
		textureU = 1;
		textureV = 2;
		w = 8;
		h = 8;
		texture();
		wT = hT = sizeTile;
		bmX = 5;
	}

	public void draw(GameView c){

	}

	long t;
	int tupdate = 80;
	public void update() {
		if (System.currentTimeMillis() - t>tupdate){
			if (status == DIE)
				gv.mtrx.enemies[id-1] = null;
			else{
				thingMove();
				move();
			}
			t = System.currentTimeMillis();
		}
	}
	
	protected void thingMove(){
		int i = rd.nextInt(500);
		if (i<4){
			drct = i;
		}
	}
	
	protected void thingMoveSt(){
		int i = rd.nextInt(4);
		if (i<4){
			drct = i;
		}
	}

	
	protected void moveD() {
		yT++;
		for (int i = 0; i < wT; i++) {
			if (gv.mtrx.map[xT + i][yT + hT - 4] == 100) {
				gv.mtrx.player.exp();
			}else
			if (!canMove(xT + i, yT + hT - 1)) {
				yT--;
				thingMoveSt();
				return;
			}
		}
		clearD();
	}
	
	protected boolean canMove(int x,int y){
		if (y<0 || y>=HEIGHT_BY_GRID || x<0 || x>=WIDTH_BY_GRID) return false;
		int v = gv.mtrx.map[x][y]; 
		return  v==0||v==100;
	}

	protected boolean checkKillPlayer(int x,int y) {
		return gv.mtrx.map[x][y] > 50 &&  gv.mtrx.map[x][y] <= 100;
	}

	protected void moveU() {
		yT--;
		for (int i = 0; i < hT; i++) {
			if (checkKillPlayer(xT + i, yT +3)) {
				gv.mtrx.player.exp();
			}else
			if (!canMove(xT + i, yT)) {
				yT++;
				thingMoveSt();
				return;
			}
		}
		clearU();
	}

	protected void clearU(){
		for (int i = 0; i < wT; i++) {
			gv.mtrx.map[xT + i][yT] = -id;
			gv.mtrx.map[xT + i][yT + hT] = 0;
		}
	}
	
	protected void clearD(){
		for (int i = 0; i < wT; i++) {
			gv.mtrx.map[xT + i][yT - 1] = 0;
			gv.mtrx.map[xT + i][yT + hT - 1] =  -id;
		}
	}
	
	protected void clearR(){
		for (int i = 0; i < hT; i++) {
			gv.mtrx.map[xT + wT - 1][yT + i] = -id;
			gv.mtrx.map[xT - 1][yT + i] = 0;
		}
	}
	
	protected void clearL(){
		for (int i = 0; i < hT; i++) {
			gv.mtrx.map[xT][yT + i] = -id;
			gv.mtrx.map[xT + wT][yT + i] = 0;
		}
	}
	
	protected void moveR() {
		xT++;
		for (int i = 0; i < hT; i++) {
			if (checkKillPlayer(xT + wT - 4, yT + i)) {
				gv.mtrx.player.exp();
			}else
			if (!canMove(xT + wT - 1, yT + i)) {
				xT--;
				thingMoveSt();
				return;
			}
		}
		clearR();
	}

	protected void moveL() {
		xT--;
		for (int i = 0; i < hT; i++) {
			if (checkKillPlayer(xT +3, yT + i)) {
				gv.mtrx.player.exp();
			}else
			if (!canMove(xT, yT + i)) {
				xT++;
				thingMoveSt();
				return;
			}
		}
		clearL();
	}

	public static final byte RIGHT = 0;
	public static final byte LEFT = 1;
	public static final byte DOWN = 2;
	public static final byte UP = 3;
	
	protected void move() {
		switch (drct) {
		case 0:// right
			moveR();
			break;
		case 1:// left
			moveL();
			break;
		case 2:// down
			moveD();
			break;
		case 3:// up
			moveU();
			break;
		}
	}
	
	protected void exp() {
		gv.mtrx.enemiesNum--;
		if (gv.mtrx.enemiesNum<=0){
			gv.win();
			gv.app.level_select++;
			if (gv.app.level < gv.app.level_select){
				gv.app.level = gv.app.level_select;
				gv.app.save();
			}
			
		}
		yframe++;
		tupdate = 1000;
		destroy();
	}
	
	public void destroy() {
		//gv.mtrx.exp.setPos(x, y);
		for(int i = 0; i< wT; i++)
			for(int j = 0; j< hT; j++)
				gv.mtrx.map[xT +i][yT +j] = 0;
		status = DIE;
	}

	public void setSartPos(Point p) {
		if (gv.mtrx!=null){
			xT = p.x;
			yT = p.y;
			for(int xi = 0; xi< wT; xi++)
				for(int yi = 0; yi< hT; yi++){
					gv.mtrx.map[xT +xi][yT +yi] = -id;
				}
		}
	}

	@Override
	public void syncXY() {
		super.syncXY();
		u = xframe;
		v = yframe;
	}
}
