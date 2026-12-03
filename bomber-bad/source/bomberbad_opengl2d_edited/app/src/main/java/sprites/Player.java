package sprites;

import java.util.ArrayList;
import java.util.List;
import ha.gapps.game.badbomb.GameView;
import ha.gapps.game.badbomb.R;
import joytics.Joytic;
import sounds.Sound;

import static ha.gapps.game.badbomb.GameSetting.*;

public class Player extends Enemy {

	public int live;
	public List<Bomb> bombs;
	int xStart,yStart;

	public Player(GameView gv) {
		super(gv);
		bmX = 0;
		xframestep = 5;
		yframestep = 5;
		drct = -1;
		id = -100;
		bombs = new ArrayList<Bomb>();
		for(int i=0;i<gv.app.bomb_number;i++){
			bombs.add(new Bomb(gv));
		}
		init();
		path = "player.png";
		textureU = 5;
		textureV = 5;
		w = 8;
		h = 8;
		texture();
	}
	
	private void init(){
		if (gv.mtrx!=null){
			for (int i = 0; i < wT; i++) {
				for(int j = 0; j< hT; j++){
					gv.mtrx.map[xT =i][yT + j] = -id;
				}
			}
		}
	}

	@Override
	public void update() {
		if (!invisible) return;
		if (gv.mtrx.map[xT +3][yT +2]<0 ||
				gv.mtrx.map[xT + wT -3][yT + hT -2]<0 ||
				gv.mtrx.map[xT +3][yT + hT -2]<0||
				gv.mtrx.map[xT + wT -3][yT +2]<0){
			exp();
		}
		if (System.currentTimeMillis()-t>20) {
			t = System.currentTimeMillis();
			drct = gv.joytic.move;
			if (drct >= 0 && drct < 4) {
				//drct_fc = drct;
				switch (drct) {
					case Joytic.RIGHT://RIGHT
						yframe = 3;
						break;
					case Joytic.LEFT://LEFT
						yframe = 2;
						break;
					case Joytic.DOWN://DOWN
						yframe = 1;
						break;
					case Joytic.UP://UP
						yframe = 0;
						break;
				}
				move();
				nextFrame();
			} else {
				xframe = 0;
			}

			if (gv.joytic.shoot) {
				shoot();
				gv.joytic.shoot = false;
			}
			for (Bomb bomb : bombs)
				bomb.update();
		}
	}

	private long tdraw;
	private void nextFrame(){
		if (System.currentTimeMillis() - tdraw > 40) {
			tdraw = System.currentTimeMillis();
			xframe++;
			if (xframe >= xframestep - 1) xframe = 1;
		}
	}
	
	public void shoot(){
		for(Bomb bomb : bombs){
			if (bomb.status == 0){
				int xtmp = Math.round((float) xT /sizeTile)*sizeTile;
				int ytmp = Math.round((float) yT /sizeTile)*sizeTile;
				if (gv.mtrx.canBomb(xtmp,ytmp)){
					bomb.xT = xtmp;
					bomb.yT = ytmp;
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
	public void draw(GameView c){
		if (xframe>=xframestep-1) xframe = 1;
//		gv.forDrawSprite(this);
		for(Bomb bomb : bombs){
			bomb.preForDraw();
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
		xT = xStart = xTileSmalle;
		yT = yStart = yTileSmalle;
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
//		a = 180;
		yT++;
		for (int i = 0; i < wT; i++) {
			if (!canMove(xT +i, yT + hT -1)) {
				yT--;
				if (canMove(xT, yT + hT)){
					moveL();
				}else if (canMove(xT + wT -1, yT + hT)){
					moveR();
				}
				return;
			}
		}
		for (int i = 0; i < wT; i++) {
			gv.mtrx.map[xT + i][yT] = -id;
			gv.mtrx.map[xT + i][yT - 1] = 0;
			gv.mtrx.map[xT + i][yT + hT - 1] = -id;
		}
	}

	@Override
	protected void moveU() {
//		a = 0;
		yT--;
		for (int i = 0; i < wT; i++) {
			if (!canMove(xT +i, yT)) {
				yT++;
				if (canMove(xT, yT -1)){
					moveL();
				}else if (canMove(xT + wT -1, yT -1)){
					moveR();
				}
				return;
			}
		}
		for (int i = 0; i < hT; i++) {
			gv.mtrx.map[xT + i][yT] = -id;
			gv.mtrx.map[xT + i][yT + wT - 1] = -id;
			gv.mtrx.map[xT + i][yT + wT] = 0;
		}
	}

	@Override
	protected void moveR() {
//		a = 90;
		xT++;
		for (int i = 0; i < hT; i++) {
			if (!canMove(xT + wT - 1, yT + i)) {
				xT--;
				if (canMove(xT + wT, yT)){
					moveU();
				}else if (canMove(xT + wT, yT + hT -1)){
					moveD();
				}
				return;
			}
		}
		for (int i = 0; i < wT; i++) {
			gv.mtrx.map[xT][yT + i] = -id;
			gv.mtrx.map[xT + hT - 1][yT + i] = -id;
			gv.mtrx.map[xT - 1][yT + i] = 0;
		}
	}

	@Override
	protected void moveL() {
//		a = -90;
		xT--;
		for (int i = 0; i < wT; i++) {
			if (!canMove(xT, yT + i)) {
				xT++;
				if (canMove(xT -1, yT)){
					moveU();
				}else if (canMove(xT -1, yT + hT -1)){
					moveD();
				}
				return;
			}
		}
		for (int i = 0; i < wT; i++) {
			gv.mtrx.map[xT][yT + i] = -id;
			gv.mtrx.map[xT + hT - 1][yT + i] = -id;
			gv.mtrx.map[xT + hT][yT + i] = 0;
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

	@Override
	public int getCount() {
		int count = super.getCount();
		for(int i=0;i<bombs.size();i++){
			if (bombs.get(i).status > 0)
				count += bombs.get(i).getCount();
		}
		return count;
	}

	@Override
	public int index(int index) {
		index = super.index(index)+1;
		for(int i=0;i<bombs.size();i++)
			if (bombs.get(i).status > 0)
				index = bombs.get(i).index(index)+1;
		return index;
	}

	@Override
	public void forRender() {
		super.forRender();
		for(int i=0;i<bombs.size();i++)
			if (bombs.get(i).status > 0)
				bombs.get(i).forRender();
	}

	@Override
	public void render() {
		super.render();
		for(int i=0;i<bombs.size();i++)
			if (bombs.get(i).status > 0)
				bombs.get(i).render();

	}

	@Override
	public void syncXY() {
		super.syncXY();
		for(int i=0;i<bombs.size();i++)
			if (bombs.get(i).status > 0)
				bombs.get(i).syncXY();
	}
}
