package ha.gapps.game.badbomb;

import java.io.BufferedInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

import joytics.Joytic;
import res.ResHandler;
import screens.TopScreen;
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
import android.graphics.Bitmap;
import android.graphics.Bitmap.Config;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Paint.Align;
import android.graphics.Point;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.os.Environment;
import android.util.Log;
import core.Tile;

/**
 * initLevel+initMap
 * quan ly matrix[][] //mang 2 chieu de quan ly tiles map
 * 
 *
 */
public class MapGame extends GameSetting {

public int[][] map;
	public int[][] mapBonus;
	
	public Sprite[][] mapSprites;
	
	private List<EnemyPoint> enemyTankStartPoint = new ArrayList<EnemyPoint>();
//	public Point playerStar;
	public int enemiesNum;	//so tank con live
	public Enemy[] enemies;
	public Player player;
	public GameInfor gameInfor;
	private Bitmap bmBgr0;
	private Bitmap bmBgr = Bitmap.createBitmap(1440, 960, Config.RGB_565);
	private	Canvas cbmp = new Canvas(bmBgr);
	public Bitmap bmTiles;
	public Bitmap bmEnemy;
	
	
	public GameView gv;
	
	public MapGame(GameView gv){
		this.gv = gv;
		bmBgr0 = attachBitmap("bgr.jpg");
		attachBitmap();
		attachFont();
		top_screen = new TopScreen(gv);
		gameInfor = new GameInfor(gv);
		load();
		
	}
	
	public void load(){
		player = new Player(gv);
		if (GameApp.TEST){
			openFromSdcard("map"+gv.app.level_select+".txt");
		}else{
			loadMap("maps/map"+gv.app.level_select+".txt");
		}
		initMap();
		initEnemies();
		gv.joytic.move = -1;
		gv.joytic.shoot = false;
	}
	
	public void attachBitmap(){
		bmTiles = attachBitmap("tiles.png");
		bmEnemy = gv.resMng.getBitmap("enemy.png");
	}
	
	private Bitmap attachBitmap(String filename){
		BufferedInputStream buf;
		try {
			buf = new BufferedInputStream( GameView.CTX.getAssets().open(filename));
			return BitmapFactory.decodeStream(buf);
		} catch (IOException e) {
			e.printStackTrace();
		}
		return null;
		
	}
	
	public void openFromSdcard(String filename){
		File sdCard = Environment.getExternalStorageDirectory();
		File dir = new File (sdCard.getAbsolutePath() + "/bomberbad");
		File f = new File(dir, filename);
		if (!f.exists()){
			int width = 30;
			int height = 20;
			WIDTH_BY_GRID = width*TILE_BY_PIXEL/grid;
			HEIGHT_BY_GRID = height*TILE_BY_PIXEL/grid;

			src = new Rect(0, 0, bmBgr0.getWidth(), bmBgr0.getHeight());
			dst = new Rect(0, 0, width*TILE_BY_PIXEL, height*TILE_BY_PIXEL);
			cbmp.drawBitmap(bmBgr0, src,dst, null);
			map = new int[WIDTH_BY_GRID][HEIGHT_BY_GRID];
			mapBonus = new int[width][height];
			mapSprites = new Sprite[width][height];
		}else{
			try {
				this.open(new FileInputStream(f));
			} catch (FileNotFoundException e) {
				e.printStackTrace();
			}
		}
		
	}
	
	private void open(InputStream in){
		ArrayList<String[]> lines = new ArrayList<String[]>();
		Scanner reader;
		reader = new Scanner(in);
		while (reader.hasNextLine()) {
			String line = reader.nextLine();
			String[] titlesOnLine = line.split(",");
			lines.add(titlesOnLine);
		}
		int width = lines.get(0).length;
		int height = lines.size();
		WIDTH_BY_GRID = width*TILE_BY_PIXEL/grid;
		HEIGHT_BY_GRID = height*TILE_BY_PIXEL/grid;

		src = new Rect(0, 0, bmBgr0.getWidth(), bmBgr0.getHeight());
		dst = new Rect(0, 0, width*TILE_BY_PIXEL, height*TILE_BY_PIXEL);
		cbmp.drawBitmap(bmBgr0, src,dst, null);
		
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
	}
	
	private void loadMapTestMap(){
			int width = gv.app.w;
			int height = gv.app.h;
			WIDTH_BY_GRID = width*TILE_BY_PIXEL/grid;
			HEIGHT_BY_GRID = height*TILE_BY_PIXEL/grid;
			
			
			src = new Rect(0, 0, bmBgr0.getWidth(), bmBgr0.getHeight());
			dst = new Rect(0, 0, width*TILE_BY_PIXEL, height*TILE_BY_PIXEL);
			cbmp.drawBitmap(bmBgr0, src,dst, null);
			
			
			map = new int[WIDTH_BY_GRID][HEIGHT_BY_GRID];
			mapBonus = new int[width][height];
			mapSprites = new Sprite[width][height];
			for (int yTile = 0; yTile < height; yTile++) {
				for (int xTile = 0; xTile < width; xTile++) {
					int ch = gv.app.mtrx[xTile][yTile];
					for(int xi=xTile*sizeTile  ;xi<(xTile+1)*sizeTile;xi++)
						for(int yi=yTile*sizeTile;yi<(yTile+1)*sizeTile;yi++){
							map[xi][yi] = ch;
						}
				}
			}
		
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
			int width = lines.get(0).length;
			int height = lines.size();
			WIDTH_BY_GRID = width*TILE_BY_PIXEL/grid;
			HEIGHT_BY_GRID = height*TILE_BY_PIXEL/grid;

			src = new Rect(0, 0, bmBgr0.getWidth(), bmBgr0.getHeight());
			dst = new Rect(0, 0, width*TILE_BY_PIXEL, height*TILE_BY_PIXEL);
			cbmp.drawBitmap(bmBgr0, src,dst, null);
			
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
		cbmp = new Canvas(bmBgr);
		for(int y=0;y<HEIGHT_BY_GRID;y+=sizeTile){
			for(int x=0;x<WIDTH_BY_GRID;x+=sizeTile){
				if (GameApp.TEST)
					gv.edtTile.maps[x/8][y/8] = map[x][y];
				switch (map[x][y]) {
				case 0:
					tile = new Tile(bmTiles, 6, 0, x*grid, y*grid);
					tile.draw(cbmp);
					break;
				case 1:
					tile = new Tile(bmTiles, 0, 0, x*grid, y*grid);
					tile.draw(cbmp);
					break;
				case 2:
					tile = new Tile(bmTiles, 1, 0, x*grid, y*grid);
					tile.draw(cbmp);
					break;
				case 3:
					tile = new Tile(bmTiles, 2, 0, x*grid, y*grid);
					tile.draw(cbmp);
					break;
				case 4:
					if (GameApp.TEST){
						draw(map[x][y], x/8, y/8);
					}
					player.x = x;
					player.y = y;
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
					tile.draw(cbmp);
					break;
				default:
					cbmp.drawText(map[y][x]+"",y*grid+grid/2, x*grid+grid*sizeTile, pa);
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
	public Paint paFontSmal;
	public Paint paFontSmalShadown;
	
	private void attachFont(){
		tf = Typeface.createFromAsset(gv.getContext().getAssets(), "fonts/SuperMario256.ttf");
		pa.setTypeface(tf);
		pa.setTextAlign(Align.CENTER);
		pa.setTextSize(40);
		pa.setColor(Color.RED);
		
		paFontSmal = new Paint();
		tf = Typeface.createFromAsset(gv.getContext().getAssets(), "fonts/SuperMario256.ttf");
		paFontSmal.setTypeface(tf);
		paFontSmal.setTextAlign(Align.CENTER);
		paFontSmal.setTextSize(20);
		paFontSmal.setColor(0xFF28AEE3);
		paFontSmalShadown = new Paint();
		paFontSmalShadown.setTypeface(paFontSmal.getTypeface());
		paFontSmalShadown.setTextSize(paFontSmal.getTextSize());
		paFontSmalShadown.setColor(0XFFFFFDFE);
		paFontSmalShadown.setTextAlign(paFontSmal.getTextAlign());
		
		
	}
	
	public TopScreen top_screen = null;

	void drawGame(Canvas c){
		c.save();
		c.translate(240-player.x*GameSetting.grid, 160-player.y*GameSetting.grid);
		c.drawBitmap(bmBgr, 0, 0, null);
		for(int i=0;i<enemies.length;i++){
			if (enemies[i]!=null){
				enemies[i].draw(c);
			}
		}
		player.draw(c);
		c.restore();
		gameInfor.draw(c);
	}
	
	double dt,t,tTank = System.currentTimeMillis();
	public void update(){
		for(int i=0;i<enemies.length;i++){
			 if (enemies[i]!=null){
				enemies[i].update();
			 }
		}
		 player.update();
	}
	

	public void redraw(int x, int y) {
		Rect src = new Rect(x*grid,y*grid,(x+1)*grid,(y+1)*grid);
		Rect dst = new Rect(x*grid,y*grid,(x+1)*grid,(y+1)*grid);
		cbmp.drawBitmap(bmBgr0,src,dst,null);
	}
	
	public void clear(int x,int y){
		for(int i=0;i<8;i++)
			for(int j=0;j<8;j++){
				map[x+i][y+j] = 0;
			}
		Rect src = new Rect(7*32,0,8*32,32);
		Rect dst = new Rect(x*grid,y*grid,x*grid+32,y*grid+32);
		cbmp.drawBitmap(bmTiles,src,dst,null);
	}
	
	public void redrawBug(int x,int y){
		cbmp.drawRect(x*grid,y*grid,(x+1)*grid,(y+1)*grid,pa);
	}

	public void drawBonus(int x, int y, int xOrderTile, int yOrderTile) {
		Rect src = new Rect(xOrderTile*GameSetting.TILE_BY_PIXEL,
				yOrderTile*GameSetting.TILE_BY_PIXEL,
				(xOrderTile+1)*GameSetting.TILE_BY_PIXEL,
				(yOrderTile+1)*GameSetting.TILE_BY_PIXEL
				);
		Rect dst = new Rect(x*grid,y*grid,x*grid+32,y*grid+32);
		cbmp.drawBitmap(bmTiles,src,dst,null);
	}
	
	public boolean canBomb(int x, int y) {
		return (gv.mtrx.mapSprites[x/8][y/8] == null);
	}
	
	public void draw(int v,int xT,int yT){
		Rect src = new Rect(0,0,32,32);
		Rect dst = new Rect(xT*32,yT*32,(xT+1)*32,(yT+1)*32);
		cbmp.drawBitmap(bmBgr0, src, dst, null);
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
			cbmp.drawBitmap(bmTiles, src, dst,null);
	//		if (GameApp.map_editor)
	//			c.drawText(String.valueOf(v+1), xT*gird+gird/2, yT*gird+gird/2, paTxt);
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
}
