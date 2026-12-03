package core.matrix;

import android.graphics.Bitmap;
import android.graphics.Bitmap.Config;
import android.graphics.Canvas;
import android.graphics.Rect;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Random;
import java.util.Scanner;
import core.sprite.Sprite;
import ha.gapps.game.badbomb.GameView;
import utilities.ResHandler;


public class MatrixGame extends Sprite {

	public int w,h;
	public byte[][] mtrx = null;
	public Bitmap bmTemp,bmTiles,bmRandom;
	
	public MatrixGame(GameView gv) {
		super(gv);
		bmp = ResHandler.GetBitmap("bgr.jpg");
		bmTiles = ResHandler.GetBitmap("tiles.png");
		bmRandom = ResHandler.GetBitmap("random.png");
		src = new Rect(0, 0, bmRandom.getWidth(), bmRandom.getHeight());
	}
	
	public void load(String filename) {
			ArrayList<String[]> lines = new ArrayList<String[]>();
			Scanner reader;
			try {
				reader = new Scanner(gv.getContext().getAssets().open(filename));
				while (reader.hasNextLine()) {
					String line = reader.nextLine();
					String[] titlesOnLine  = line.split(",");
					lines.add(titlesOnLine);
				}
				w = lines.get(0).length;
				h = lines.size();
				mtrx = new byte[w][h];
				for (int y = 0; y < h; y++) {
					String[] line = lines.get(y);
					for (int x = 0; x < line.length; x++) {
						mtrx[x][y] = Byte.parseByte(line[x]);
					}
				}
				draw_map();
			} catch (IOException e) {
				e.printStackTrace();
			}
			//gv.bonus.random();
	}
	
	Canvas cbmp;
	private void draw_map(){
		bmTemp = bmp.copy(Config.RGB_565, true);
		cbmp = new Canvas(bmTemp);
		drawRandom(cbmp);
		for(int y=0;y<h;y++){
			for(int x=0;x<w;x++){
				if (mtrx[x][y]!=0){
					draw_tile(x, y);
				}
			}
		}
	}
	
	Random rd = new Random();
	private void drawRandom(Canvas c){
		int grid = 64;
		for(int i=0;i<5;i++)
			for(int j=0;j<5;j++){
				dst.left = i*grid + rd.nextInt(grid);
				dst.right = dst.left + rd.nextInt(16);
				dst.top = j*grid + rd.nextInt(grid);
				dst.bottom = dst.top + rd.nextInt(16);
				c.drawBitmap(bmRandom, src, dst, null);
			}
	}
	
	public void draw_tile(int x,int y){
		int w = bmTiles.getWidth()/step;
		Rect src,dst;
		int xt = (mtrx[x][y]-1)%w;
		int yt = (mtrx[x][y]-1)/w;
		src = new Rect(xt*step,yt*step,(xt+1)*step,(yt+1)*step);
		dst = new Rect(x*step,y*step,(x+1)*step,(y+1)*step);
		cbmp.drawBitmap(bmTiles, src, dst,null);
	}
	
	@Override
	public void draw(Canvas c) {
		c.drawBitmap(bmTemp, x, y,null);
	}	
	
}
