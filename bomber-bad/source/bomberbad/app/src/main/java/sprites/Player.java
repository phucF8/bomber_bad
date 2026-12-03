package sprites;

import ha.gapps.game.badbomb.GameView;

import java.util.ArrayList;
import java.util.List;

import ha.gapps.game.badbomb.R;
import joytics.Joytic;


import sounds.Sound;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.Log;

public class Player extends Enemy {

	public int live;
	private Paint paPlayer = new Paint();
	public List<Bomb> bombs;
	int xStart,yStart;
	private int iMoveChoose;

	public Player(GameView gv) {
		super(gv);
		bmp = gv.resMng.getBitmap("player.png");
		xframestep = 5;
		yframestep = 5;
		xframesize = bmp.getWidth()/xframestep;
		yframesize = bmp.getHeight()/yframestep;
		drct = -1;
		id = -100;
		bombs = new ArrayList<Bomb>();
		for(int i=0;i<gv.app.bomb_number;i++){
			bombs.add(new Bomb(gv));	
		}
	}
	


	@Override
	public void update() {
		if (!invisible) return;
		Log.i("BadBomb","gv="+gv+"\tmtrx="+gv.mtrx);
		if (gv.mtrx.map[x+3][y+2]<0 || 
				gv.mtrx.map[x+w-3][y+h-2]<0 || 
				gv.mtrx.map[x+3][y+h-2]<0||
				gv.mtrx.map[x+w-3][y+2]<0){
			exp();
		}
		if (System.currentTimeMillis()-t>20){
			drct = gv.joytic.move;
			if (drct>=0 && drct<4){
				switch (drct) {
				case Joytic.RIGHT://RIGHT
					yframe = 3;
					break;
				case Joytic.LEFT://LEFT
					yframe = 2;
					break;
				case Joytic.DOWN://DOWN
					yframe = 0;
					break;
				case Joytic.UP://UP
					yframe = 1;
					break;
				}
				xframe++;
				iMoveChoose = 1;
				move();
			}else{
				xframe =0;
			}
			if (gv.joytic.shoot){
				shoot();
				gv.joytic.shoot = false;
			}
			t = System.currentTimeMillis();
			for(Bomb bomb : bombs)
				bomb.update();
		}
		
	}
	
	public void shoot(){
		for(Bomb bomb : bombs){
			if (bomb.status == 0){
				int xtmp = Math.round((float)x/sizeTile)*sizeTile;
				int ytmp = Math.round((float)y/sizeTile)*sizeTile;
				if (gv.mtrx.canBomb(xtmp,ytmp)){
					bomb.x = xtmp;
					bomb.y = ytmp;
					bomb.status = 1;
					bomb.time = Bomb.TIME_EXP;
					bomb.reset();
					gv.mtrx.mapSprites[xtmp/8][ytmp/8] = bomb;
					return;
				}
			}
		}
		
		
	}
	
	@Override
	public void draw(Canvas c){
		src.left = xframe*xframesize;
		src.top = yframe*yframesize;
		src.right = src.left+xframesize;
		src.bottom = src.top+yframesize;
		if (xframe>=xframestep-1) xframe = 1;
		dst.left = (int) ((x)*grid);
		dst.top = (int) ((y)*grid);
		dst.right = (int) (dst.left+sizeTile*grid);
		dst.bottom = (int) (dst.top+sizeTile*grid);
		c.drawBitmap(bmp, src,dst, paPlayer);
		for(Bomb bomb : bombs){
			bomb.draw(c);
		}
		
		
	}

	@Override
	protected void exp() {
		live--;
		if (live<0){
			Sound.PLAY(R.raw.player_die);
			gv.app.power = 1;
			gv.app.bomb_number = 1;
			gv.app.save();
			destroy();
			invisible = false;
			gv.lose();
		}
	}

	public void setStartPos(int xTileSmalle,int yTileSmalle){
		x = xStart = xTileSmalle;
		y = yStart = yTileSmalle;
	}
	
	private boolean isBonus(int x, int y) {
		x = x/8;
		y = y/8;
		int v = gv.mtrx.mapBonus[x][y];
		switch (v) {
		case 9:
			Sound.PLAY(R.raw.bonus);
			gv.mtrx.clear(x*8, y*8);
			gv.mtrx.mapBonus[x][y] = 0;
			powerUp();
			return true;
		case 10:
			Sound.PLAY(R.raw.bonus);
			gv.mtrx.clear(x*8, y*8);
			 gv.mtrx.mapBonus[x][y] = 0;
			bombNumUp();
			return true;
		}
		return false;
	}
	
	protected boolean canMove(int x, int y) {
		if (y<0 || y>=HEIGHT_BY_GRID || x<0 || x>=WIDTH_BY_GRID) return false;
		int v = gv.mtrx.map[x][y]; 
		boolean isBonus = isBonus(x,y);
		return  v<=0 || isBonus || v==200;
	}
	
	@Override
	protected void moveD() {
		if (iMoveChoose<0) return;
		angle = 180;
		y++;
		iMoveChoose--;
		for (int i = 0; i < w; i++) {
			if (!canMove(x+i,y+h-1)) {
				y--;
				if (canMove(x,y+h)){
					moveL();
				}else if (canMove(x+w-1,y+h)){
					moveR();
				}
				return;
			}
		}
		for (int i = 0; i < w; i++) {
			gv.mtrx.map[x + i][y] = -id;
			gv.mtrx.map[x + i][y - 1] = 0;
			gv.mtrx.map[x + i][y + h - 1] = -id;
		}
	}

	@Override
	protected void moveU() {
		if (iMoveChoose<0) return;
		angle = 0;
		y--;
		iMoveChoose--;
		for (int i = 0; i < w; i++) {
			if (!canMove(x+i, y)) {
				y++;
				if (canMove(x,y-1)){
					moveL();
				}else if (canMove(x+w-1,y-1)){
					moveR();
				}
				return;
			}
		}
		for (int i = 0; i < h; i++) {
			gv.mtrx.map[x + i][y] = -id;
			gv.mtrx.map[x + i][y + w - 1] = -id;
			gv.mtrx.map[x + i][y + w] = 0;
		}
	}

	@Override
	protected void moveR() {
		if (iMoveChoose<0) return;
		angle = 90;
		x++;
		iMoveChoose--;
		for (int i = 0; i < h; i++) {
			if (!canMove(x + w - 1,y + i)) {
				x--;
				if (canMove(x + w,y)){
					moveU();
				}else if (canMove(x + w,y+h-1)){
					moveD();
				}
				return;
			}
		}
		for (int i = 0; i < w; i++) {
			gv.mtrx.map[x][y + i] = -id;
			gv.mtrx.map[x + h - 1][y + i] = -id;
			gv.mtrx.map[x - 1][y + i] = 0;
		}
	}

	@Override
	protected void moveL() {
		if (iMoveChoose<0) return;
		angle = -90;
		x--;
		iMoveChoose--;
		for (int i = 0; i < w; i++) {
			if (!canMove(x,y + i)) {
				x++;
				if (canMove(x-1,y)){
					moveU();
				}else if (canMove(x-1,y+h-1)){
					moveD();
				}
				return;
			}
		}
		for (int i = 0; i < w; i++) {
			gv.mtrx.map[x][y + i] = -id;
			gv.mtrx.map[x + h - 1][y + i] = -id;
			gv.mtrx.map[x + h][y + i] = 0;
		}
	}

	public void powerUp(){
		gv.app.power++;
		gv.app.save();
	}

	public void bombNumUp() {
		gv.app.bomb_number++;
		gv.app.save();
		bombs.add(new Bomb(gv));
	}
	
	
	
}
