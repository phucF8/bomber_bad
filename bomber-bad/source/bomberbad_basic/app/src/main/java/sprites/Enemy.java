package sprites;

import ha.gapps.game.badbomb.GameView;

import java.util.Random;

import android.graphics.Canvas;
import android.graphics.Point;

public class Enemy extends Sprite {
	Random rd = new Random();
	protected byte status;
	protected static final byte DIE = -1;
	
//	private Sound sndDie;

	public Enemy(GameView gv){
		super(gv);
		w = h = sizeTile;
//		sndDie = new Sound(gv.getContext(), "sounds/enemy_die.mp3");
		bmp = gv.resMng.getBitmap("enemy.png");
		src.right = 32;
		src.bottom = 32;
	}
	
	public void draw(Canvas c){
		if (!invisible) return;
		src.left = xframe*32;
		src.right = src.left + 32;
		src.top = yframe*32;
		src.bottom = src.top+32;
		dst.left = (int) ((x)*grid);
		dst.top = (int) ((y)*grid);
		dst.right = (int) (dst.left+sizeTile*grid);
		dst.bottom = (int) (dst.top+sizeTile*grid);
		c.drawBitmap(bmp, src,dst, pa);
	}
	
	double t;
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
		angle = 180;
		y++;
		for (int i = 0; i < w; i++) {
			if (gv.mtrx.map[x + i][y + h - 4] == 100) {
				gv.mtrx.player.exp();
			}else
			if (!canMove(x + i,y + h - 1)) {
				y--;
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
		angle = 0;
		y--;
		for (int i = 0; i < h; i++) {
			if (checkKillPlayer(x + i,y+3)) {
				gv.mtrx.player.exp();
			}else
			if (!canMove(x + i,y)) {
				y++;
				thingMoveSt();
				return;
			}
		}
		clearU();
	}

	protected void clearU(){
		for (int i = 0; i < w; i++) {
			gv.mtrx.map[x + i][y] = -id;
			gv.mtrx.map[x + i][y + h] = 0;
		}
	}
	
	protected void clearD(){
		for (int i = 0; i < w; i++) {
			gv.mtrx.map[x + i][y - 1] = 0;
			gv.mtrx.map[x + i][y + h - 1] =  -id;
		}
	}
	
	protected void clearR(){
		for (int i = 0; i < h; i++) {
			gv.mtrx.map[x + w - 1][y + i] = -id;
			gv.mtrx.map[x - 1][y + i] = 0;
		}
	}
	
	protected void clearL(){
		for (int i = 0; i < h; i++) {
			gv.mtrx.map[x][y + i] = -id;
			gv.mtrx.map[x + w][y + i] = 0;
		}
	}
	
	protected void moveR() {
		angle = 90;
		x++;
		for (int i = 0; i < h; i++) {
			if (checkKillPlayer(x + w - 4,y + i)) {
				gv.mtrx.player.exp();
			}else
			if (!canMove(x + w - 1,y + i)) {
				x--;
				thingMoveSt();
				return;
			}
		}
		clearR();
	}

	protected void moveL() {
		angle = -90;
		x--;
		for (int i = 0; i < h; i++) {
			if (checkKillPlayer(x+3,y + i)) {
				gv.mtrx.player.exp();
			}else
			if (!canMove(x,y + i)) {
				x++;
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
//		sndDie.start();
		gv.mtrx.enemiesNum--;
//		Log.v("MyDebug"," n = "+gv.mtrx.enemiesNum+"/"+gv.mtrx.enemies.length);
		if (gv.mtrx.enemiesNum<=0){
			gv.win();
			gv.mtrx.top_screen.show();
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
		for(int i=0;i<w;i++)
			for(int j=0;j<h;j++)
				gv.mtrx.map[x+i][y+j] = 0;
		status = DIE;
	}

	public void setSartPos(Point p) {
		if (gv.mtrx!=null){
			x = p.x;
			y = p.y;
			for(int xi = 0;xi<w;xi++)
				for(int yi=0;yi<h;yi++){
					gv.mtrx.map[x+xi][y+yi] = -id;
				}
		}
		
		
	}
	
}
