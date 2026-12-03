package sprites;

import ha.gapps.game.badbomb.GameView;

public class Enemy2 extends Enemy {

	private boolean lock;
	private long t_lock;
	
	public Enemy2(GameView gv) {
		super(gv);
//		bmp = gv.resMng.getBitmap("enemy2.png");
		bmX = 7;
	}
	
	@Override
	protected void exp() {
		if (!lock){
			t_lock = System.currentTimeMillis();
			lock = true;
			yframe++;
			if (yframe >= 2){
				gv.mtrx.enemiesNum--;
				if (gv.mtrx.enemiesNum<=0){
					gv.win();
					gv.mtrx.top_screen.show();
					gv.app.level_select++;
					if (gv.app.level < gv.app.level_select){
						gv.app.level = gv.app.level_select;
						gv.app.save();
					}
				}
				tupdate = 1000;
				destroy();
			}
		}
	}
	
	@Override
	public void update() {
		super.update();
		if (lock && System.currentTimeMillis() - t_lock >= 1000){
			lock = false;
		}
	}

}
