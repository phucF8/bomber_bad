package core;


import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Rect;

import ha.gapps.game.badbomb.GameSetting;

public class Tile {
	
	public Rect src,dst;
	public Bitmap bmTiles;
	
	/**
	 * @param xOrderTile : vi tri cua tiles - xet theo phuong ngang
	 * @param yOrderTile : vi tri cua tiles - xet theo phuong dung
	 */
	public Tile(Bitmap bmTiles, int xOrderTile, int yOrderTile, int xPixel, int yPixel) {
		this.bmTiles = bmTiles; 
		src = new Rect(xOrderTile* GameSetting.TILE_BY_PIXEL,
				yOrderTile* GameSetting.TILE_BY_PIXEL,
				(xOrderTile+1)* GameSetting.TILE_BY_PIXEL,
				(yOrderTile+1)* GameSetting.TILE_BY_PIXEL
				);
		dst = new Rect(xPixel,yPixel,xPixel+ GameSetting.TILE_BY_PIXEL,yPixel+ GameSetting.TILE_BY_PIXEL);
	}
	
	public void draw(Canvas c){
		c.drawBitmap(bmTiles, src, dst, null);
	}
	
}
