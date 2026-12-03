package sprites;

import android.graphics.Bitmap;
import static ha.gapps.game.badbomb.GameSetting.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import ha.gapps.game.badbomb.GameView;
import ha.gapps.game.badbomb.R;
import sounds.Sound;
import sprites.bombs.BombExp;

public class Bomb extends Bullet {

	public int time;
	public static final byte TIME_EXP = 3;
	public static final byte BONUS_EXP = 9;
	public static final byte BONUS_NUM = 10;
	public static final byte OUTMAP = Byte.MAX_VALUE;
	List<BombExp> bombExp = new ArrayList<>();
	Bitmap exp;
	public byte status;
	private int dxframe = 1;
	private long tdraw,tupdate;
	private int bmXEx,bmYEx;
	private Random rd = new Random();

	public Bomb(GameView gv) {
		super(gv);
		exp = gv.resMng.getBitmap("bomb_exp.png");
		xframestep = 4;
		yframestep = 4;
		xframesize = exp.getWidth()/xframestep;
		yframesize = exp.getHeight()/yframestep;
		wT = hT = 8;
		id = 101;
		bmX = 1;
		bmY = 4;
		bmXEx = 8;
		bmYEx = 3;
		path = "bomb.png";
		textureU = 4;
		textureV = 1;
		texture();
		w = 8;
		h = 8;
	}
	
	private void moveInBomb(){
		boolean found = false;
		for(int i=0;i<8;i++)
			for(int j=0;j<8;j++){
				if (gv.mtrx.map[xT +i][yT +j] == 100 || gv.mtrx.map[xT +i][yT +j] == 500){
					gv.mtrx.map[xT +i][yT +j] = 500;
					found = true;
				}else
					gv.mtrx.map[xT +i][yT +j] = 200;
			}
					
		if (!found)
			for(int i=0;i<8;i++)
				for(int j=0;j<8;j++){
					gv.mtrx.map[xT +i][yT +j] = id;
				}
		
	}
	
	public void exp(){
		gv.mtrx.mapSprites[xT /8][yT /8] = null;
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
				u = xframe;
			}
			break;
		case 2://trang thai bomb dang no
			for(int xi=xMin+2;xi<xMax-2;xi++){
				expEnemy(xi, yT);
				expEnemy(xi, yT +7);
				killPlayer(xi, yT +3-yframe-1);
				killPlayer(xi, yT +4+yframe+1);
				if (gv.mtrx.mapSprites[xi/8][yT /8]!=null){
					((Bomb)gv.mtrx.mapSprites[xi/8][yT /8]).exp();
				}
			}
			for(int yi=yMin+2;yi<yMax-2;yi++){
				expEnemy(xT, yi);
				expEnemy(xT +7, yi);
				killPlayer(xT +3-yframe-1,yi);
				killPlayer(xT +4+yframe+1, yi);
				if (gv.mtrx.mapSprites[xT /8][yi/8]!=null){
					((Bomb)gv.mtrx.mapSprites[xT /8][yi/8]).exp();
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
				expBrick(xi, yT);
			}
			for(int yi=yMin;yi<yMax;yi++){
				expBrick(xT, yi);
			}
			status = 0;
			break;
		}
		preForDraw();
	}
	
	private void killPlayer(int x, int y) {
		if (gv.mtrx.map[x][y] == 100||gv.mtrx.map[x][y] == 500)
			gv.mtrx.player.exp();
	}


	private void calcMaxMinRang() {
		xMin = xMax = xT;
		yMin = yMax = yT;
		for(int p=0;p<=gv.app.power;p++) {
			xMax+=8;
			int v = crashMap(xMax, yT);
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
			int v = crashMap(xMin, yT);
			if (v == OUTMAP || v == 2){
				xMin+=8;
				break;
			}else if (v == 1){
				break;
			}
		}
		for(int p=0;p<=gv.app.power;p++) {
			yMax+=8;
			int v = crashMap(xT, yMax);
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
			int v = crashMap(xT, yMin);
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
				gv.mtrx.needUpdateTexture = true;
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
	
	public void preForDraw() {
		switch (status) {
		case 1:
			break;
		case 2:
			if (xT >xMin)
				drawLeftExp();
			if (xT <xMax)
				drawRightExp();
			if (yMin< yT)
				drawTopExp();
			if (yMax> yT)
				drawBottomExp();
			drawHorrExp();
			drawVerrExp();
			drawCenterExp();
			break;
		}
	}
	
	
	private void drawVerrExp() {
		for(int yi = yMin+8;yi<yMax-8;yi+=8){
			BombExp bExp = new BombExp(gv);
			bExp.xT = xT;
			bExp.yT = yi;
			bExp.u = 1;
			bExp.v = yframe;
			bExp.a = 90;
			bombExp.add(bExp);
		}
	}

	private void drawHorrExp() {
		for(int xi = xMin+8;xi<xMax-8;xi+=8){
			BombExp bExp = new BombExp(gv);
			bExp.xT = xi;
			bExp.yT = yT;
			bExp.u = 1;
			bExp.v = yframe;
			bombExp.add(bExp);
		}

	}

	private void drawCenterExp() {
		BombExp bExp = new BombExp(gv);
		bExp.xT = xT;
		bExp.yT = yT;
		bExp.u = 2;
		bExp.v = yframe;
		bombExp.add(bExp);
	}

	private void drawBottomExp() {
		BombExp bExp = new BombExp(gv);
		bExp.xT = xT;
		bExp.yT = yMax+1-8;
		bExp.a = -90;
		bExp.u = 0;
		bExp.v = yframe;
		bombExp.add(bExp);
	}

	private void drawTopExp() {
		BombExp bExp = new BombExp(gv);
		bExp.xT = xT;
		bExp.yT = yMin;
		bExp.a = 90;
		bExp.u = 0;
		bExp.v = yframe;
		bombExp.add(bExp);
	}

	private void drawRightExp() {
		BombExp bExp = new BombExp(gv);
		bExp.xT = xMax+1-8;
		bExp.yT = yT;
		bExp.a = 180;
		bExp.u = 0;
		bExp.v = yframe;
		bombExp.add(bExp);
	}

	private void drawLeftExp() {
		BombExp bExp = new BombExp(gv);
		bExp.xT = xMin;
		bExp.yT = yT;
		bExp.u = 0;
		bExp.v = yframe;
		bombExp.add(bExp);
	}

	@Override
	protected void expTank() {
		int v = gv.mtrx.map[xT][yT];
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
		xMin = xMax = xT;
		yMin = yMax = yT;
	}
	
	public void clear(){
		for(int i=0;i<8;i++)
			for(int j=0;j<8;j++){
				gv.mtrx.map[xT +i][yT +j] = 0;
			}
	}

	@Override
	public int getCount() {
		switch (status){
			case 1:
				return super.getCount();
			case 2:
				int count = 0;
				for(int i=0;i<bombExp.size();i++){
					count+=bombExp.get(i).getCount();
				}
				return count;
			default:
				return 0;
		}
	}

	@Override
	public int index(int index) {
		switch (status) {
			case 1:
				return super.index(index)+1;
			case 2:
				for (int i = 0; i < bombExp.size(); i++)
					index = bombExp.get(i).index(index) + 1;
				return index;
			default:
				return index;
		}
	}

	@Override
	public void forRender() {
		switch (status){
			case 1:
				super.forRender();
				break;
			case 2:
				for(int i=0;i<bombExp.size();i++){
					bombExp.get(i).forRender();
				}
				break;
			default:

				break;
		}
	}

	@Override
	public void syncXY() {
		switch (status){
			case 2:
				for(int i=0;i<bombExp.size();i++){
					bombExp.get(i).syncXY();
				}
				break;
			default:
				super.syncXY();
				break;
		}


	}

	@Override
	public void render() {
		switch (status){
			case 1:
				super.render();
				break;
			case 2:
				for(int i=0;i<bombExp.size();i++){
					bombExp.get(i).render();
				}
				if (gv.mtrx.player.invisible)
					bombExp.clear();
				break;
			default:
				break;
		}
	}
}
