package sprites;

import android.graphics.Point;

public class EnemyPoint {
	
	public Point point;
	public int type;
	
	public EnemyPoint(int x, int y, int type){
		this.point = new Point(x,y);
		this.type = type;
	}
	
}
