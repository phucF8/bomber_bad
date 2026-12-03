package ha.gapps.game.badbomb;

import android.graphics.Bitmap;
import android.graphics.Bitmap.Config;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.opengl.GLES20;
import android.opengl.GLUtils;
import java.io.BufferedInputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import core.Tile;
import sprites.Enemy;
import sprites.Enemy1;
import sprites.Enemy2;
import sprites.Enemy3;
import sprites.Enemy4;
import sprites.Enemy5;
import sprites.Enemy6;
import sprites.Enemy7;
import sprites.EnemyPoint;
import sprites.GameInfor;
import sprites.Player;
import sprites.Sprite;
import utilities.ResHandler;
import static android.opengl.GLES10.GL_TEXTURE_2D;
import static android.opengl.GLES11.GL_GENERATE_MIPMAP;
import static android.opengl.GLES20.GL_TRUE;
import static ha.gapps.game.badbomb.GameSetting.*;

/**
 * initLevel+initMap
 * quan ly matrix[][] //mang 2 chieu de quan ly tiles map
 * 
 *
 */
public class MapGame extends Sprite {

	public int[][] map;
	public int[][] mapBonus;
	public Sprite[][] mapSprites;
	public int index;
	private List<EnemyPoint> enemyTankStartPoint = new ArrayList<EnemyPoint>();
//	public Point playerStar;
	public int enemiesNum;	//so tank con live
	public Enemy[] enemies;
	public Player player;
	public GameInfor gameInfor;
	private Bitmap bmBgr0;
	private Bitmap bm = Bitmap.createBitmap(1440, 960, Config.RGB_565);
	private Canvas cbm = new Canvas(bm);
	public Bitmap bmTiles;
	public Bitmap bmEnemy;
	public int width;
	public int height;
	public boolean needUpdateTexture = false;

	public MapGame(GameView gv){
		super(gv);
		bmBgr0 = attachBitmap("bgr.jpg");
		attachBitmap();
		attachFont();
		gameInfor = new GameInfor(gv);
		load();
	}

	public void load(){
		player = new Player(gv);
		loadMap("maps/map"+gv.app.level_select+".txt");
		initMap();
		initEnemies();
		gv.joytic.move = -1;
		gv.joytic.shoot = false;
		needUpdateTexture = true;
	}
	
	public void attachBitmap(){
		bmTiles = attachBitmap("tiles.png");
		bmEnemy = gv.resMng.getBitmap("enemy.png");
	}
	
	private Bitmap attachBitmap(String filename){
		BufferedInputStream buf;
		try {
			buf = new BufferedInputStream( gv.getContext().getAssets().open(filename));
			return BitmapFactory.decodeStream(buf);
		} catch (IOException e) {
			e.printStackTrace();
		}
		return null;
		
	}


	

	

	private void loadMap(String filename){
		ArrayList<String[]> lines = new ArrayList<String[]>();
		Scanner reader;
		try {
			reader = new Scanner(gv.getContext().getAssets().open(filename));
			while (reader.hasNextLine()) {
				String line = reader.nextLine();
				String[] titlesOnLine  = line.split(",");
				lines.add(titlesOnLine);
			}
			width = lines.get(0).length;
			height = lines.size();
			WIDTH_BY_GRID = width*TILE_BY_PIXEL/grid;
			HEIGHT_BY_GRID = height*TILE_BY_PIXEL/grid;

			Rect src = new Rect(0, 0, bmBgr0.getWidth(), bmBgr0.getHeight());
			Rect dst = new Rect(0, 0, width*TILE_BY_PIXEL, height*TILE_BY_PIXEL);
			cbm.drawBitmap(bmBgr0, src,dst, null);
			
			map = new int[WIDTH_BY_GRID][HEIGHT_BY_GRID];
			mapBonus = new int[width][height];
			mapSprites = new Sprite[width][height];
			for (int yTile = 0; yTile < lines.size(); yTile++) {
				String[] line = lines.get(yTile);
				for (int xTile = 0; xTile < line.length; xTile++) {
					int ch = Integer.parseInt(line[xTile]);
					for(int xi=xTile*sizeTile  ;xi<(xTile+1)*sizeTile;xi++)
						for(int yi=yTile*sizeTile;yi<(yTile+1)*sizeTile;yi++){
							map[xi][yi] = ch;
						}
				}
			}
		} catch (IOException e) {
			e.printStackTrace();
		}
		
	}
	
	private void initMap(){
		enemyTankStartPoint.clear();
		Tile tile;
		cbm = new Canvas(bm);
		for(int y=0;y<HEIGHT_BY_GRID;y+=sizeTile){
			for(int x=0;x<WIDTH_BY_GRID;x+=sizeTile){
				if (GameApp.TEST)
					gv.edtTile.maps[x/8][y/8] = map[x][y];
				switch (map[x][y]) {
				case 0:
					tile = new Tile(bmTiles, 6, 0, x*grid, y*grid);
					tile.draw(cbm);
					break;
				case 1:
					tile = new Tile(bmTiles, 0, 0, x*grid, y*grid);
					tile.draw(cbm);
					break;
				case 2:
					tile = new Tile(bmTiles, 1, 0, x*grid, y*grid);
					tile.draw(cbm);
					break;
				case 3:
					tile = new Tile(bmTiles, 2, 0, x*grid, y*grid);
					tile.draw(cbm);
					break;
				case 4:
					if (GameApp.TEST){
						draw(map[x][y], x/8, y/8);
					}
					player.xT = x;
					player.yT = y;
					player.invisible = true;
					for(int i=0;i<sizeTile;i++)
						for(int j=0;j<sizeTile;j++){
							map[x+i][y+j] = -player.id;
						}
					break;
				case 5:
				case 11:
				case 12:
				case 13:
				case 14:
				case 15:
				case 16:
				case 17:
					if (GameApp.TEST){
						draw(map[x][y], x/8, y/8);
					}
					enemyTankStartPoint.add(new EnemyPoint(x, y,map[x][y]));
					map[x][y] = 0;
					break;
				case 6:
					tile = new Tile(bmTiles, 5, 0, x*grid, y*grid);
					tile.draw(cbm);
					break;
				default:
					break;
				}
			}
		}
	}
	
	private void initEnemies(){
		enemiesNum = enemyTankStartPoint.size();
		enemies = new Enemy[enemiesNum];
		for(int i=0;i<enemiesNum;i++){
			EnemyPoint ep = enemyTankStartPoint.get(i);
			switch (ep.type) {
			case 5:
				enemies[i] = new Enemy(gv);
				break;
			case 11:
				enemies[i] = new Enemy1(gv);
				break;
			case 12:
				enemies[i] = new Enemy2(gv);
				break;
			case 13:
				enemies[i] = new Enemy3(gv);
				break;
			case 14:
				enemies[i] = new Enemy4(gv);
				break;
			case 15:
				enemies[i] = new Enemy5(gv);
				break;
			case 16:
				enemies[i] = new Enemy6(gv);
				break;
			case 17:
				enemies[i] = new Enemy7(gv);
				break;
			default:
				break;
			}
			enemies[i].id = i+1;
			enemies[i].setSartPos(ep.point);
		}
	}
	
	public Typeface tf;

	private void attachFont(){
		tf = Typeface.createFromAsset(gv.getContext().getAssets(), "fonts/SuperMario256.ttf");
		tf = Typeface.createFromAsset(gv.getContext().getAssets(), "fonts/SuperMario256.ttf");
	}
	
	public void update(){
		if (needUpdateTexture){
			needUpdateTexture = false;
			texture();
		}
		for(int i=0;i<enemies.length;i++){
			 if (enemies[i]!=null){
				enemies[i].update();
			 }
		}
		player.update();
		gameInfor.update();
	}
	

	public void redraw(int x, int y) {
		Rect src = new Rect(x*grid,y*grid,(x+1)*grid,(y+1)*grid);
		Rect dst = new Rect(x*grid,y*grid,(x+1)*grid,(y+1)*grid);
		cbm.drawBitmap(bmBgr0,src,dst,null);
	}
	
	public void clear(int x,int y){
		for(int i=0;i<8;i++)
			for(int j=0;j<8;j++){
				map[x+i][y+j] = 0;
			}
		Rect src = new Rect(7*32,0,8*32,32);
		Rect dst = new Rect(x*grid,y*grid,x*grid+32,y*grid+32);
		cbm.drawBitmap(bmTiles,src,dst,null);
		needUpdateTexture = true;
	}

	public void drawBonus(int x, int y, int xOrderTile, int yOrderTile) {
		Rect src = new Rect(xOrderTile* TILE_BY_PIXEL,
				yOrderTile* TILE_BY_PIXEL,
				(xOrderTile+1)* TILE_BY_PIXEL,
				(yOrderTile+1)* TILE_BY_PIXEL
				);
		Rect dst = new Rect(x*grid,y*grid,x*grid+32,y*grid+32);
		cbm.drawBitmap(bmTiles,src,dst,null);
	}
	
	public boolean canBomb(int x, int y) {
		return (gv.mtrx.mapSprites[x/8][y/8] == null);
	}
	
	public void draw(int v,int xT,int yT){
		Rect src = new Rect(0,0,32,32);
		Rect dst = new Rect(xT*32,yT*32,(xT+1)*32,(yT+1)*32);
		cbm.drawBitmap(bmBgr0, src, dst, null);
		if (v>0){
			v = v - 1;
			Bitmap bmTiles = ResHandler.GetBitmap("tiles.png");
			int w = bmTiles.getWidth();
			int h = bmTiles.getHeight();
			int iw = w/32;
			int ih = h/32;
			int y = v/iw;
			int x = v%iw;
			src = new Rect(x*32,y*32,(x+1)*32,(y+1)*32);
			dst = new Rect(xT*32,yT*32,(xT+1)*32,(yT+1)*32);
			cbm.drawBitmap(bmTiles, src, dst,null);
		}
	}

	public void setMap(int x, int y, int iD) {
		int xI = x*8;
		int yI = y*8;
		for(int xi=xI;xi<xI+8;xi++)
			for(int yi=yI;yi<yI+8;yi++){
				map[xi][yi] = iD;
			}
		draw(iD, x, y);
	}

    public void forRender() {
		super.forRender();
		player.forRender();
		for(int i=0;i<enemies.length;i++){
			if (enemies[i] != null)
				enemies[i].forRender();
		}
    }

	public void render() {
		super.render();
		player.render();
		for(int i=0;i<enemies.length;i++) {
			if (enemies[i] != null)
				enemies[i].render();
		}
	}

	public void texture() {
		texture = 0;
		GLES20.glActiveTexture(GLES20.GL_TEXTURE0);        // Bind texture to texturename
		GLES20.glBindTexture(GL_TEXTURE_2D, texture);
		GLES20.glTexParameteri(GL_TEXTURE_2D, GLES20.GL_TEXTURE_MIN_FILTER, GLES20.GL_LINEAR);        // Set filtering
		GLES20.glTexParameteri(GL_TEXTURE_2D, GLES20.GL_TEXTURE_MAG_FILTER, GLES20.GL_LINEAR);
		GLES20.glTexParameteri(GL_TEXTURE_2D, GL_GENERATE_MIPMAP, GL_TRUE);
		GLES20.glTexParameteri(GL_TEXTURE_2D, GLES20.GL_TEXTURE_WRAP_S, GLES20.GL_REPEAT);
		GLES20.glTexParameteri(GL_TEXTURE_2D, GLES20.GL_TEXTURE_WRAP_T, GLES20.GL_REPEAT);
		GLES20.glTexParameteri(GL_TEXTURE_2D, GLES20.GL_TEXTURE_WRAP_S, GLES20.GL_CLAMP_TO_EDGE);
		GLES20.glTexParameteri(GL_TEXTURE_2D, GLES20.GL_TEXTURE_WRAP_T, GLES20.GL_CLAMP_TO_EDGE);
		GLUtils.texImage2D(GL_TEXTURE_2D, 0, bm, 0);// Load the bitmap into the bound texture.
		w = bm.getWidth()/4;
		h = bm.getHeight()/4;
		flipy = true;
		if (player!=null)
			player.texture();
		for(int i=0;i<enemies.length;i++)
			if (enemies[i] != null)
				enemies[i].texture();
	}

	@Override
	public void syncXY() {
		x = xT - 4;
		y = yT - 4;
		x += w /2;
		y += h /2;
		player.syncXY();
		for(int i=0;i<enemies.length;i++){
			if (enemies[i]!=null){
				enemies[i].syncXY();
			}
		}
	}
}
