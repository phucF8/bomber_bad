package core.matrix;

import ha.gapps.game.badbomb.GameView;
import core.sprite.Sprite;

public class MatrixSprite extends Sprite {
	
	public int x = 0,y=0;
	public int w=1,h=1;
	public byte direction;
	public static final int UP = 0;
	public static final int DOWN = 2;
	public static final int LEFT = 3;
	public static final int RIGHT = 1;
	
	public MatrixSprite(GameView gv){
		super(gv);
	}
	
}
