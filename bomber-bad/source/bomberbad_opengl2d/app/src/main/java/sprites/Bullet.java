package sprites;

import android.graphics.Canvas;

import ha.gapps.game.badbomb.GameView;

public class Bullet extends Sprite {

	public boolean status;

	public Bullet(GameView gv) {
		super(gv);
//		attachBitmap("bullet.png");
		src.top = src.left = 0;
		src.bottom = src.right = 4;
	}

	@Override
	public void draw(GameView c) {
		
	}

	public void update() {
		for(int i=0;i<2;i++){
			if (status) {
				crashMap();
				expTank();
			}
		}
	}

	protected void crashMap() {
		switch (drct) {
		case 0:// right
			x++;
			if (x >= WIDTH_BY_GRID) {
				x--;
				status = false;
				return;
			}
			break;
		case 1:// left
			x--;
			if (x < 0) {
				x++;
				status = false;
				return;
			}
			break;
		case 2:// down
			y++;
			if (y >= HEIGHT_BY_GRID) {
				y--;
				status = false;
				return;
			}
			break;
		case 3:// up
			y--;
			if (y < 0) {
				y++;
				status = false;
				return;
			}
			break;
		}

		switch (gv.mtrx.map[x][y]) {
		case 1://brick
//			for(int i=-2;i<=2;i++)
//				for(int j=-2;j<=2;j++){
//					if (matrix[ro+i][co+j] == 1) {
//						matrix[ro+i][co+j] = 0;
//						gv.mtrx.redraw(ro+i, co+j);
//					}
//				}
			
			gv.mtrx.map[x][y] = 0;
			gv.mtrx.redraw(x, y);
			switch (drct) {
			case 0://left
				for (int k = -2; k <= 1; k++) {
					if (gv.mtrx.map[x][y+k] == 1) {
						gv.mtrx.map[x][y+k] = 0;
						gv.mtrx.redraw(x, y+k);
					}
				}
			case 1://right
				for (int k = -2; k <= 1; k++) {
					if (gv.mtrx.map[x][y+k] == 1) {
						gv.mtrx.map[x][y+k] = 0;
						gv.mtrx.redraw(x, y+k);
					}
				}
				break;
			case 2://down
				for (int k = -2; k <= 1; k++) {
					if (gv.mtrx.map[x+k][y] == 1) {
						gv.mtrx.map[x+k][y] = 0;
						gv.mtrx.redraw(x+k, y);
					}
				}
			case 3://up
				for (int k = -2; k <= 1; k++) {
					if (gv.mtrx.map[x+k][y] == 1) {
						gv.mtrx.map[x+k][y] = 0;
						gv.mtrx.redraw(x+k, y);
					}
				}
				break;
			}
			status = false;
			return;
		case 2://stone
			status = false;
			return;
		case 6:
			int xx = x/sizeTile*sizeTile;
			int yy = y/sizeTile*sizeTile;
			for(int i=0;i<sizeTile;i++)
				for(int j=0;j<sizeTile;j++){
					gv.mtrx.redraw(xx+i, yy+j);
				}
			gv.mtrx.gv.status = -1;
			
			break;
		}
	}

	protected void expTank() {
		int v = gv.mtrx.map[x][y];
		if (v == 100) {
			gv.mtrx.player.exp();
			status = false;
		}
	}

}
