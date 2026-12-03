package sprites;

import android.graphics.PointF;
import android.graphics.RectF;
import android.opengl.GLES20;
import javax.microedition.khronos.opengles.GL10;
import ha.gapps.game.badbomb.GameView;
import utilities.ResHandler;
import utilities.TextureData;
import static ha.gapps.game.badbomb.GameView.RATEH;
import static ha.gapps.game.badbomb.GameView.RATEW;

public abstract class Sprite{
	public int id;
	public int xT, yT,drct;	//x y o day ko tinh theo pixel - no tinh theo xgridsmall , ygirdsmall
	public int wT, hT;
	public int bmX,bmY;
	public float w, h;
	public float x, y;
	public int a;
	public int xframe,yframe;
	public int xframesize,yframesize;
	public int xframestep,yframestep;
	public boolean flipx;
	public boolean flipy;
	public int texture;
	public int textureU = 1;
	public int textureV = 1;
	public int u,v;
	protected String path;

	public boolean invisible = true;
	
	protected GameView gv;
	protected GroupSprite parent;
	public int index;

	public Sprite(GameView gv) {
		this.gv = gv;
	}

	public Sprite(GameView gv,String path) {
		this.gv = gv;
		this.path = path;
		texture();
	}

	public Sprite(GroupSprite parent) {
		this.gv = parent.gv;
		this.parent = parent;
		parent.sprites.add(this);
	}

	public Sprite(GroupSprite parent,String path) {
		this.gv = parent.gv;
		this.parent = parent;
		parent.sprites.add(this);
		this.path = path;
		texture();
	}
	
	public void update(){

	}

    public int getCount() {
    	return 1;
    }

	public int index(int index) {
		return this.index = index;
	}

    public void forRender() {
		vertices(gv.vertices);
		texturing(gv.uvs);
		indication(gv.indices);
    }

	public void vertices(float[] vertices){
		float offset_x = x;
		float offset_y = y;
		RectF base = new RectF(-w /2*RATEW, h /2*RATEH, w /2*RATEW, -h /2*RATEH);
		// Start with scaling
		//float scale = 1;
		float x1 = base.left * (flipx?-1:1);
		float x2 = base.right * (flipx?-1:1);
		float y1 = base.bottom * (flipy?-1:1);
		float y2 = base.top * (flipy?-1:1);
		// We now detach from our Rect because when rotating,
		// we need the seperate points, so we do so in opengl order
		PointF one = new PointF(x1, y1);
		PointF two = new PointF(x2, y1);
		PointF three = new PointF(x1, y2);
		PointF four = new PointF(x2, y2);
		// We create the sin and cos function once,
		// so we do not have calculate them each time.
		double angle = Math.toRadians(a);
		float s = (float) Math.sin(angle);
		float c = (float) Math.cos(angle);
		// Then we rotate each point
		one.x = x1 * c - y2 * s;
		one.y = x1 * s + y2 * c;
		two.x = x1 * c - y1 * s;
		two.y = x1 * s + y1 * c;
		three.x = x2 * c - y1 * s;
		three.y = x2 * s + y1 * c;
		four.x = x2 * c - y2 * s;
		four.y = x2 * s + y2 * c;

		// Finally we translate the sprite to its correct position.
		offset_x*=RATEW;
		offset_y*=RATEH;
		PointF translation = new PointF(w /2*RATEW, h /2*RATEH);
		translation.x = offset_x;
		translation.y = offset_y;
		one.x += translation.x;
		one.y += translation.y;
		two.x += translation.x;
		two.y += translation.y;
		three.x += translation.x;
		three.y += translation.y;
		four.x += translation.x;
		four.y += translation.y;
		// Create the 2D parts of our 3D vertices, others are default 0.0f
		vertices[(index *12) + 0] = one.x;
		vertices[(index *12) + 1] = one.y;
		vertices[(index *12) + 2] = 0f;

		vertices[(index *12) + 3] = two.x;
		vertices[(index *12) + 4] = two.y;
		vertices[(index *12) + 5] = 0f;

		vertices[(index *12) + 6] = four.x;
		vertices[(index *12) + 7] = four.y;
		vertices[(index *12) + 8] = 0f;

		vertices[(index *12) + 9] = three.x;
		vertices[(index *12) + 10] = three.y;
		vertices[(index *12) + 11] = 0f;
	}

	public void texturing(float[] uvs){
		float dx = 1f/ textureU;
		float dy = 1f/ textureV;
		int w = 1;
		int h = 1;

		uvs[(index *8) + 0] = u*dx;
		uvs[(index *8) + 1] = v*dy;

		uvs[(index *8) + 2] = u*dx;
		uvs[(index *8) + 3] = (v+h)*dy;

		uvs[(index *8) + 4] = (u+w)*dx;
		uvs[(index *8) + 5] = v*dy;

		uvs[(index *8) + 6] = (u+w)*dx;
		uvs[(index *8) + 7] = (v+h)*dy;
	}

	public void indication(short[] indices){
		indices[(index *6) + 0] = (short) (index*4 + 0);
		indices[(index *6) + 1] = (short) (index*4 + 1);
		indices[(index *6) + 2] = (short) (index*4 + 2);
		indices[(index *6) + 3] = (short) (index*4 + 0);
		indices[(index *6) + 4] = (short) (index*4 + 2);
		indices[(index *6) + 5] = (short) (index*4 + 3);
	}

	public void render() {
		GLES20.glBindTexture(GL10.GL_TEXTURE_2D, texture);
		GLES20.glDrawArrays(GLES20.GL_TRIANGLE_STRIP, index*4, 4);
	}

	public void texture() {
		TextureData textureData = ResHandler.getBitmap(path);
		if (textureData!=null) {
			texture = textureData.texture;
			if (w == 0 || h == 0) {
				w = textureData.w;
				h = textureData.h;
			}
		}
	}

	public void syncXY() {
    	x = xT;
    	y = yT;
	}
}
