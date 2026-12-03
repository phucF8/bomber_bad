package sprites;

import ha.gapps.game.badbomb.GameView;

public class Enemy3 extends Enemy {

	private boolean lock;
	private long t_lock;
	
	public Enemy3(GameView gv) {
		super(gv);
//		bmp = gv.resMng.getBitmap("enemy3.png");
		tupdate = 40;
		bmX = 8;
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
