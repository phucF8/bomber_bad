package ha.gapps.game.badbomb;

import java.util.Random;

public class GameSetting {
	
	public static final int TILE_BY_PIXEL = 32;	//trong game nay khong tinh truong hop grid_width != grid_height;
	public static final int grid = 4;			//nghia la moi o grid la 4 pixel
	public static final int sizeTile = TILE_BY_PIXEL/grid;		//tuc la moi tile se chip 4 step
	public static int HEIGHT_BY_GRID;	//duoc set trong MapGame.loadMap
	public static int WIDTH_BY_GRID;	//

}
