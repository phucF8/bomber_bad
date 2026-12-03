package sprites;

import ha.gapps.game.badbomb.GameView;
import ha.gapps.game.badbomb.R;
import sounds.Sound;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Rect;

public class Bomb extends Bullet {

	public int time;
	public static final byte TIME_EXP = 3;
	
	public static final byte BONUS_EXP = 9;
	public static final byte BONUS_NUM = 10;
	public static final byte OUTMAP = Byte.MAX_VALUE;
	
	
	Bitmap exp;
	public byte status;
	private int dxframe = 1;
	private long tdraw,tupdate;

	public Bomb(GameView gv) {
		super(gv);
		bmp = gv.resMng.getBitmap("bomb.png");
		src = new Rect(0,0,32,32);
		dst = new Rect();
		exp = gv.resMng.getBitmap("bomb_exp.png");
		xframestep = 4;
		yframestep = 4;
		xframesize = exp.getWidth()/xframestep;
		yframesize = exp.getHeight()/yframestep;
		
		src = new Rect(0, 0, bmp.getWidth(), bmp.getHeight());
		id = 101;
	}
	
	private void moveInBomb(){
		boolean found = false;
		for(int i=0;i<8;i++)
			for(int j=0;j<8;j++){
				if (gv.mtrx.map[x+i][y+j] == 100 || gv.mtrx.map[x+i][y+j] == 500){
					gv.mtrx.map[x+i][y+j] = 500;
					found = true;
				}else
					gv.mtrx.map[x+i][y+j] = 200;
			}
					
		if (!found)
			for(int i=0;i<8;i++)
				for(int j=0;j<8;j++){
					gv.mtrx.map[x+i][y+j] = id;
				}
		
	}
	
	public void exp(){
		gv.mtrx.mapSprites[x/8][y/8] = null;
		Sound.PLAY(R.raw.bomb_exp);
		status = 2;
		calcMaxMinRang();
		yframe = 0;
	}
	
	public void update() {
		switch (status) {
		case 1://trang thai bomb dang chuan bi no
			moveInBomb();
			if (System.currentTimeMillis()-tupdate>1000){
				tupdate = System.currentTimeMillis(); 
				time--;
				if (time<=0){
					exp();
				}
			}
			if (System.currentTimeMillis()-tdraw>100){
				tdraw = System.currentTimeMillis();
				if (xframe >= 3){
					xframe = 3;
					dxframe = -1;
				}else if (xframe <= 0) {
					xframe = 0;
					dxframe = 1;
				}
				xframe+=dxframe;
			}
			break;
		case 2://trang thai bomb dang no
			for(int xi=xMin+2;xi<xMax-2;xi++){
				expEnemy(xi, y);
				expEnemy(xi, y+7);
				killPlayer(xi,y+3-yframe-1);
				killPlayer(xi, y+4+yframe+1);
				if (gv.mtrx.mapSprites[xi/8][y/8]!=null){
					((Bomb)gv.mtrx.mapSprites[xi/8][y/8]).exp();
				}
			}
			for(int yi=yMin+2;yi<yMax-2;yi++){
				expEnemy(x, yi);
				expEnemy(x+7, yi);
				killPlayer(x+3-yframe-1,yi);
				killPlayer(x+4+yframe+1, yi);
				if (gv.mtrx.mapSprites[x/8][yi/8]!=null){
					((Bomb)gv.mtrx.mapSprites[x/8][yi/8]).exp();
				}
			}
			if (System.currentTimeMillis()-tupdate>100){
				tupdate = System.currentTimeMillis();
				yframe++;
				if (yframe>2){
					status = 3;
					yframe = 0;
				}
			}
			break;
		case 3://trang thai bomb dang no
			clear();
			for(int xi=xMin;xi<xMax;xi++){
				expBrick(xi, y);
			}
			for(int yi=yMin;yi<yMax;yi++){
				expBrick(x, yi);
			}

			status = 0;
			break;
		}
	}
	
	private void killPlayer(int x, int y) {
		if (gv.mtrx.map[x][y] == 100||gv.mtrx.map[x][y] == 500)
			gv.mtrx.player.exp();
	}


	private void calcMaxMinRang() {
		xMin = xMax = x;
		yMin = yMax = y;
		for(int p=0;p<=gv.app.power;p++) {
			xMax+=8;
			int v = crashMap(xMax, y);
			if (p == gv.app.power || v == OUTMAP || v == 2){
				xMax-=1;
				break;
			}else if (v == 1){
				xMax+=7;
				break;
			}
		}
		for(int p=0;p<gv.app.power;p++) {
			xMin-=8;
			int v = crashMap(xMin,y);
			if (v == OUTMAP || v == 2){
				xMin+=8;
				break;
			}else if (v == 1){
				break;
			}
		}
		for(int p=0;p<=gv.app.power;p++) {
			yMax+=8;
			int v = crashMap(x, yMax);
			if (p == gv.app.power || v == OUTMAP || v == 2){
				yMax-=1;
				break;
			}else if (v == 1){
				yMax+=7;
				break;
			}
		}
		for(int p=0;p<gv.app.power;p++) {
			yMin-=8;
			int v = crashMap(x, yMin);
			if (v == OUTMAP || v == 2){
				yMin+=8;
				break;
			}else if (v == 1){
				break;
			}
		}
	}

	private void expBrick(int x,int y){
		if (gv.mtrx.map[x][y] == 1){ 
			if (rd.nextInt(100)<10){
				gv.mtrx.clear(x, y);
				int bn = rd.nextInt(2);
				gv.mtrx.mapBonus[x/8][y/8] = bn+9;
				gv.mtrx.drawBonus(x, y,bn,1);
			}else{
				gv.mtrx.clear(x, y);
			}
		}
	}
	
	protected void expEnemy(int x,int y) {
		int v = gv.mtrx.map[x][y];
		if (v < 0) {
			gv.mtrx.enemies[-v - 1].exp();
		}
	}
	
	private int xMin,xMax,yMin,yMax;
	
	@Override
	public void draw(Canvas c) {
		switch (status) {
		case 1:
			src.left = xframe*32;
			src.right = src.left + 32;
			src.top = 0;
			src.bottom = 32;
			dst.left = x*grid;
			dst.top = y*grid;
			dst.right = dst.left + 32;
			dst.bottom = dst.top + 32;
			c.drawBitmap(bmp, src, dst, null);
			break;
		case 2:
			if (x>xMin)
				drawLeftExp(c);
			if (x<xMax)
				drawRightExp(c);
			if (yMin<y)
				drawTopExp(c);
			if (yMax>y)
				drawBottomExp(c);
			drawHorrExp(c);
			drawVerrExp(c);
			drawCenterExp(c);
			break;
		}
	}
	
	
	private void drawVerrExp(Canvas c) {
		for(int xi = xMin+8;xi<xMax-8;xi+=8){
			src.left = 32;
			src.right = src.left+32;
			src.top = yframe*32;
			src.bottom = src.top + 32;
			dst.left = xi*grid;
			dst.right = dst.left + 32;
			dst.top = y*grid;
			dst.bottom = dst.top + 32;
			c.drawBitmap(exp, src,dst, null);
		}
	}

	private void drawHorrExp(Canvas c) {
		for(int yi = yMin+8;yi<yMax-8;yi+=8){
			src.left = 32;
			src.right = src.left+32;
			src.top = yframe*32;
			src.bottom = src.top + 32;
			dst.left = x*grid+32;
			dst.right = dst.left + 32;
			dst.top = yi*grid;
			dst.bottom = dst.top + 32;
			c.save();
			c.rotate(90,dst.left, dst.top);
			c.drawBitmap(exp, src,dst, null);
			c.restore();
		}
	}

	private void drawCenterExp(Canvas c) {
		src.left = 64;
		src.right = src.left+32;
		src.top = yframe*32;
		src.bottom = src.top + 32;
		dst.left = x*grid;
		dst.right = dst.left + 32;
		dst.top = y*grid;
		dst.bottom = dst.top + 32;
		c.drawBitmap(exp, src,dst, null);
	}

	private void drawBottomExp(Canvas c) {
		src.left = 0;
		src.right = src.left+32;
		src.top = yframe*32;
		src.bottom = src.top + 32;
		dst.left = x*grid;
		dst.right = dst.left + 32;
		dst.top = yMax*grid;
		dst.bottom = dst.top + 32;
		c.save();
		c.rotate(-90,dst.left, dst.top);
		c.drawBitmap(exp, src,dst, null);
		c.restore();
		
	}

	private void drawTopExp(Canvas c) {
		src.left = 0;
		src.right = src.left+32;
		src.top = yframe*32;
		src.bottom = src.top + 32;
		dst.left = x*grid+32;
		dst.right = dst.left + 32;
		dst.top = yMin*grid;
		dst.bottom = dst.top + 32;
		c.save();
		c.rotate(90,dst.left, dst.top);
		c.drawBitmap(exp, src,dst, null);
		c.restore();
	}

	private void drawRightExp(Canvas c) {
		src.left = 0;
		src.right = src.left+32;
		src.top = yframe*32;
		src.bottom = src.top + 32;
		dst.left = xMax*grid;
		dst.right = dst.left + 32;
		dst.top = y*grid;
		dst.bottom = dst.top + 32;
		
		c.save();
		c.rotate(180,dst.left, dst.top+16);
		c.drawBitmap(exp, src,dst, null);
		c.restore();
	}

	private void drawLeftExp(Canvas c) {
		src.left = 0;
		src.right = src.left+32;
		src.top = yframe*32;
		src.bottom = src.top + 32;
		dst.left = xMin*grid;
		dst.right = dst.left + 32;
		dst.top = y*grid;
		dst.bottom = dst.top + 32;
		c.drawBitmap(exp, src,dst, null);
	}

	@Override
	protected void expTank() {
		int v = gv.mtrx.map[x][y];
		if (v < 0) {
			gv.mtrx.enemies[-v - 1].exp();
		}
	}
	
	/**
	 * tra ve true neu gap stone hoac het map 
	 */
	public int crashMap(int x,int y){
		if (x<0 || y<0 || x>=WIDTH_BY_GRID || y>=HEIGHT_BY_GRID) 
			return OUTMAP;
		else 
			return gv.mtrx.map[x][y];
	}

	public void reset() {
		xMin = xMax = x; 
		yMin = yMax = y;
	}
	
	public void clear(){
		for(int i=0;i<8;i++)
			for(int j=0;j<8;j++){
				gv.mtrx.map[x+i][y+j] = 0;
			}
	}
	
	

}
