package ha.gapps.game.badbomb;

import java.util.Random;

import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Paint.Style;
import android.graphics.Rect;

public class GameSetting {
	
	//protected final boolean debug = false;
	
	public static final int TILE_BY_PIXEL = 32;	//trong game nay khong tinh truong hop grid_width != grid_height;
	public static final int grid = 4;			//nghia la moi o grid la 4 pixel
	public static final int sizeTile = TILE_BY_PIXEL/grid;		//tuc la moi tile se chip 4 step
	
	public Paint pa = new Paint();
	public Paint paClear = new Paint();
	
	
	
	public static int HEIGHT_BY_GRID;	//duoc set trong MapGame.loadMap
	public static int WIDTH_BY_GRID;	//
	
	

	
	protected Random rd = new Random();
	
	public Rect src = new Rect(),dst = new Rect();
	
	public GameSetting(){
		paClear.setColor(Color.WHITE);
		pa.setStyle(Style.FILL_AND_STROKE);
		pa.setTextSize(grid*sizeTile);
	}
	
}
