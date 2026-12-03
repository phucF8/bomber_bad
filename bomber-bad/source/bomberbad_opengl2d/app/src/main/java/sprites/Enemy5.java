package sprites;

import ha.gapps.game.badbomb.GameView;

public class Enemy5 extends Enemy {

	private boolean needSearch = true;
	private boolean lock;
	private long t_lock;
	
	public Enemy5(GameView gv) {
		super(gv);
//		bmp = gv.resMng.getBitmap("enemy5.png");
		tupdate = 40;
		bmX = 10;
	}
	
	@Override
	protected void thingMoveSt() {
		needSearch = false;
		super.thingMoveSt();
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
	
	@Override
	protected void thingMove() {
		if (needSearch){
			if (x == gv.mtrx.player.x){
				if (y < gv.mtrx.player.y){
						drct = DOWN;
				}else{
						drct = UP;
				}
			}else 
				if (gv.mtrx.player.y == y){
				if (x < gv.mtrx.player.x){
						drct = RIGHT;
				}else{
						drct = LEFT;
				}
			}else 
				super.thingMove();
		}else{
			super.thingMove();
			needSearch = true;
		}
	}
}
