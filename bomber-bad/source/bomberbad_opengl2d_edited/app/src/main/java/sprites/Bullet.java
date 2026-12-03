package sprites;

import ha.gapps.game.badbomb.GameView;
import static ha.gapps.game.badbomb.GameSetting.*;

public class Bullet extends Sprite {

	public boolean status;

	public Bullet(GameView gv) {
		super(gv);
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
			xT++;
			if (xT >= WIDTH_BY_GRID) {
				xT--;
				status = false;
				return;
			}
			break;
		case 1:// left
			xT--;
			if (xT < 0) {
				xT++;
				status = false;
				return;
			}
			break;
		case 2:// down
			yT++;
			if (yT >= HEIGHT_BY_GRID) {
				yT--;
				status = false;
				return;
			}
			break;
		case 3:// up
			yT--;
			if (yT < 0) {
				yT++;
				status = false;
				return;
			}
			break;
		}

		switch (gv.mtrx.map[xT][yT]) {
		case 1://brick
//			for(int i=-2;i<=2;i++)
//				for(int j=-2;j<=2;j++){
//					if (matrix[ro+i][co+j] == 1) {
//						matrix[ro+i][co+j] = 0;
//						gv.mtrx.redraw(ro+i, co+j);
//					}
//				}
			
			gv.mtrx.map[xT][yT] = 0;
			gv.mtrx.redraw(xT, yT);
			switch (drct) {
			case 0://left
				for (int k = -2; k <= 1; k++) {
					if (gv.mtrx.map[xT][yT +k] == 1) {
						gv.mtrx.map[xT][yT +k] = 0;
						gv.mtrx.redraw(xT, yT +k);
					}
				}
			case 1://right
				for (int k = -2; k <= 1; k++) {
					if (gv.mtrx.map[xT][yT +k] == 1) {
						gv.mtrx.map[xT][yT +k] = 0;
						gv.mtrx.redraw(xT, yT +k);
					}
				}
				break;
			case 2://down
				for (int k = -2; k <= 1; k++) {
					if (gv.mtrx.map[xT +k][yT] == 1) {
						gv.mtrx.map[xT +k][yT] = 0;
						gv.mtrx.redraw(xT +k, yT);
					}
				}
			case 3://up
				for (int k = -2; k <= 1; k++) {
					if (gv.mtrx.map[xT +k][yT] == 1) {
						gv.mtrx.map[xT +k][yT] = 0;
						gv.mtrx.redraw(xT +k, yT);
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
			int xx = xT /sizeTile*sizeTile;
			int yy = yT /sizeTile*sizeTile;
			for(int i=0;i<sizeTile;i++)
				for(int j=0;j<sizeTile;j++){
					gv.mtrx.redraw(xx+i, yy+j);
				}
			gv.mtrx.gv.status = -1;
			
			break;
		}
	}

	protected void expTank() {
		int v = gv.mtrx.map[xT][yT];
		if (v == 100) {
			gv.mtrx.player.exp();
			status = false;
		}
	}

}
