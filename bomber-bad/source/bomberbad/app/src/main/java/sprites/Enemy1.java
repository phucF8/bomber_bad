package sprites;

import ha.gapps.game.badbomb.GameView;

public class Enemy1 extends Enemy {

	public Enemy1(GameView gv) {
		super(gv);
		bmp = gv.resMng.getBitmap("enemy1.png");
		tupdate = 40;
	}

	@Override
	public void update() {
		if (System.currentTimeMillis() - t>tupdate){
			if (yframe == 1)
				gv.mtrx.enemies[id-1] = null;
			else{
				thingMove();
				move();
			}
			t = System.currentTimeMillis();
		}
	}
	
}
