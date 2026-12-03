package ha.gapps.game.badbomb;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.FloatBuffer;
import java.nio.ShortBuffer;
import java.util.ArrayList;
import java.util.List;
import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.opengles.GL10;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.opengl.GLES20;
import android.opengl.GLUtils;
import android.opengl.GLSurfaceView.Renderer;
import android.opengl.Matrix;
import android.view.MotionEvent;
import joytics.Joytic;
import resources.ResourceManager;
import screens.LevelScreen;
import screens.LoseScreen;
import screens.PauseScreen;
import screens.Screen;
import screens.TopScreen;
import screens.WinScreen;
import sprites.Sprite;
import tiles.TileEditor;
import utilities.ResHandler;

public class GameView implements Renderer {

	public MapGame mtrx;
	public GameApp app;
	public GameActivity ga;
	public byte status;
	public Joytic joytic;
	public TileEditor edtTile;
	public static float RATEW, RATEH;
	public ResourceManager resMng;
	public static int width, height;

	// Our matrices
	private final float[] mtrxProjection = new float[16];
	private final float[] mtrxView = new float[16];
	private final float[] mtrxProjectionAndView = new float[16];
	
	// Geometric variables
	public static float vertices[];
	public static short indices[];
	public static float uvs[];
	public FloatBuffer vertexBuffer;
	public ShortBuffer drawListBuffer;
	public FloatBuffer uvBuffer;
	public Sprite sprite;
	public List<Screen> screens = new ArrayList<>();
    public Screen scrPlay;
    public TopScreen scrTop;
	public LevelScreen scrLevel;
	public LoseScreen scrLose;
	public WinScreen scrWin;
	public PauseScreen scrPause;
	// Our screenresolution
	float	mScreenWidth = 1280;
	float	mScreenHeight = 768;

	// Misc
	Context mContext;
	long mLastTime;
	int mProgram;
	
	public GameView(Context c){
		mContext = c;
		ResHandler.ctx = c;
		mLastTime = System.currentTimeMillis() + 100;
		this.ga = (GameActivity) c;
		resMng = new ResourceManager(this);
		fullscreen();		// Setup our scaling system
		app = (GameApp) ga.getApplicationContext();
		app.load();
		joytic = new Joytic(this);
		edtTile = new TileEditor(this);
		scrPlay = new Screen(this);
		scrTop = new TopScreen(this);
		scrLevel = new LevelScreen(this);
		scrLose = new LoseScreen(this);
		scrWin = new WinScreen(this);
		scrPause = new PauseScreen(this);
		mtrx = new MapGame(this);
		status = 100;
		mtrx.load();
	}
	
	public void onPause()
	{
		/* Do stuff to pause the renderer */
	}
	
	public void onResume()
	{
		/* Do stuff to resume the renderer */
		mLastTime = System.currentTimeMillis();
	}

	public void resume(){
		status = 0;
	}



	public float xCamera,yCamera;

	@Override
	public void onDrawFrame(GL10 unused) {
    	long now = System.currentTimeMillis();// Get the current time
    	if (mLastTime > now) return;// We should make sure we are valid and sane
    	long elapsed = now - mLastTime;// Get the amount of time the last frame took.
		update(unused);// Update our example
		/*switch (status){
			case 0:
				break;
			default:
				xCamera = 0;
				yCamera = 0;
				break;
		}*/

		switch (status){
			case 0:
				//RATEW = RATEH;
				break;
			default:
//				RATEW = RATEWW;
//				RATEH = RATEHH;
				break;
		}

		RATEW = RATEHH;

		float xcen = mtrx.player.xT *RATEW - width/2;
		float ycen = mtrx.player.yT *RATEH - height/2;
		xCamera += (xcen - xCamera)/10;
		yCamera += (ycen - yCamera)/10;

		Matrix.setLookAtM(mtrxView, 0,
                xCamera, yCamera, 1f,
                xCamera, yCamera, 0f,
                0, 1f, 0);	    // Set the camera position (View matrix)
        // Calculate the projection and view transformation
        Matrix.multiplyMM(mtrxProjectionAndView, 0, mtrxProjection, 0, mtrxView, 0);

		render(mtrxProjectionAndView);// Render our example
        mLastTime = now;// Save the current time to see how long it took :).
		
	}
	
	private void render(float[] m) {
		// clear Screen and Depth Buffer, we have set the clear color as black.
        GLES20.glClear(GLES20.GL_COLOR_BUFFER_BIT | GLES20.GL_DEPTH_BUFFER_BIT);
        GLES20.glClearColor(0.0f, 0.0f, 0.0f,0.0f);
		// get handle to vertex shader's vPosition member and add vertices
		int mPositionHandle = GLES20.glGetAttribLocation(riGraphicTools.sp_Image, "vPosition");
		GLES20.glVertexAttribPointer(mPositionHandle, 3, GLES20.GL_FLOAT, false, 0, vertexBuffer);
		GLES20.glEnableVertexAttribArray(mPositionHandle);
		// Get handle to texture coordinates location and load the texture uvs
		int mTexCoordLoc = GLES20.glGetAttribLocation(riGraphicTools.sp_Image, "a_texCoord" );
		GLES20.glVertexAttribPointer ( mTexCoordLoc, 2, GLES20.GL_FLOAT, false, 0, uvBuffer);
		GLES20.glEnableVertexAttribArray ( mTexCoordLoc );
		// Get handle to shape's transformation matrix and add our matrix
		int mtrxhandle = GLES20.glGetUniformLocation(riGraphicTools.sp_Image, "uMVPMatrix");
		GLES20.glUniformMatrix4fv(mtrxhandle, 1, false, m, 0);
		// Get handle to textures locations
		int mSamplerLoc = GLES20.glGetUniformLocation (riGraphicTools.sp_Image, "s_texture" );
		// Set the sampler texture unit to 0, where we have saved the texture.
		GLES20.glUniform1i ( mSamplerLoc, 0);
		render();
		GLES20.glDisableVertexAttribArray(mPositionHandle);
        	
	}

	private void render(){
		switch (status){
			case 0:
				gameRender();
				joytic.render();
				break;
			case -1:
				gameRender();
				scrLose.render();
				break;
			case 2:
				gameRender();
				scrWin.render();
				break;
			case 88:
				gameRender();
				scrPause.render();
				break;
			case 99:
				gameRender();
				scrLevel.render();
				break;
			case 100:
				gameRender();
				scrTop.render();
				break;
		}
	}

	private void gameRender(){
		mtrx.render();
		scrPlay.render();
		//render
	}

	private float xc;

	@Override
	public void onSurfaceChanged(GL10 gl, int width, int height) {
		mScreenWidth = width;		// We need to know the current width and height.
		mScreenHeight = height;
		GLES20.glViewport(0, 0, (int)mScreenWidth, (int)mScreenHeight);// Redo the Viewport, making it fullscreen.
	    for(int i=0;i<16;i++){			// Clear our matrices
	    	mtrxProjection[i] = 0.0f;
	    	mtrxView[i] = 0.0f;
	    	mtrxProjectionAndView[i] = 0.0f;
	    }
		// Setup our screen width and height for normal sprite translation.
	    Matrix.orthoM(mtrxProjection, 0, 0f, mScreenWidth, 0.0f, mScreenHeight, 0, 50);
        Matrix.setLookAtM(mtrxView, 0,
				xc, 0, 1f,
				xc, 0f, 0f,
				0, 1f, 0);	    // Set the camera position (View matrix)
		// Calculate the projection and view transformation
		Matrix.multiplyMM(mtrxProjectionAndView, 0, mtrxProjection, 0, mtrxView, 0);
		fullscreen();        // Setup our scaling system
	}

	@Override
	public void onSurfaceCreated(GL10 gl, EGLConfig config) {
		initImg();		// Create the image information
		ResHandler.TextureAsset(getContext());
		mtrx.texture();
		joytic.texture();
		for(Screen screen:screens)
			screen.texture();
		forDraw(gl);	// Create the triangles
		GLES20.glClearColor(1.0f, 0.0f, 0.0f, 1);// Set the clear color to black
		GLES20.glEnable(GLES20.GL_BLEND);
	    GLES20.glBlendFunc(GLES20.GL_ONE, GLES20.GL_ONE_MINUS_SRC_ALPHA);
	    int vertexShader = riGraphicTools.loadShader(GLES20.GL_VERTEX_SHADER, riGraphicTools.vs_Image);// Create the shaders, images
	    int fragmentShader = riGraphicTools.loadShader(GLES20.GL_FRAGMENT_SHADER, riGraphicTools.fs_Image);
	    riGraphicTools.sp_Image = GLES20.glCreateProgram();             // create empty OpenGL ES Program
	    GLES20.glAttachShader(riGraphicTools.sp_Image, vertexShader);   // add the vertex shader to program
	    GLES20.glAttachShader(riGraphicTools.sp_Image, fragmentShader); // add the fragment shader to program
	    GLES20.glLinkProgram(riGraphicTools.sp_Image);                  // creates OpenGL ES program executables
		GLES20.glUseProgram(riGraphicTools.sp_Image);// Set our shader programm
	}

	public float RATEWW,RATEHH;

	public void fullscreen(){
		// The screen resolutions
		width =  ga.getWindowManager().getDefaultDisplay().getWidth();
		height =  ga.getWindowManager().getDefaultDisplay().getHeight();

		// Orientation is assumed portrait
		RATEWW = RATEW = width / 120f;
		RATEHH = RATEH = height / 80f;
	}
	
	public void processTouchEvent(MotionEvent event){
		switch (status) {
			case -100:
				edtTile.touch(event);
				return;
			case 0:
				joytic.touch(event);
				return;
			case 2:
				if (event.getAction() == MotionEvent.ACTION_UP)
					scrWin.touch(event);
				return;
			case -1:
				if (event.getAction() == MotionEvent.ACTION_UP)
					scrLose.touch(event);
				return;
			case 88:
				if (event.getAction() == MotionEvent.ACTION_UP)
					scrPause.touch(event);
				return;
			case 99:
				if (event.getAction() == MotionEvent.ACTION_UP)
					scrLevel.touch(event);
				return;
			case 100:
				if (event.getAction() == MotionEvent.ACTION_UP)
					scrTop.touch(event);
				return;
			default:

				return;
		}
	}



	public void update(GL10 gl){
		switch (status) {
			case 0:
				mtrx.update();
				joytic.update();
				scrPlay.update();
				break;
			case -1:
				scrLose.update();
				break;
			case 2:
				scrWin.update();
				break;
			case 88:
				scrPause.update();
				break;
			case 99:
				scrLevel.update();
				break;
			case 100:
				scrTop.update();
				break;
		}
		mtrx.syncXY();
		forDraw(gl);
	}


	public void initImg(){
		int[] texturenames = new int[1];// Generate Textures, if more needed, alter these numbers.
		GLES20.glGenTextures(1, texturenames, 0);
		int id = mContext.getResources().getIdentifier("drawable/textureatlas", null, mContext.getPackageName());// Retrieve our image from resources.
		Bitmap bmp = BitmapFactory.decodeResource(mContext.getResources(), id);// Temporary create a bitmap
		GLES20.glActiveTexture(GLES20.GL_TEXTURE0);        // Bind texture to texturename
		GLES20.glBindTexture(GLES20.GL_TEXTURE_2D, texturenames[0]);
		GLES20.glTexParameteri(GLES20.GL_TEXTURE_2D, GLES20.GL_TEXTURE_MIN_FILTER, GLES20.GL_LINEAR);        // Set filtering
		GLES20.glTexParameteri(GLES20.GL_TEXTURE_2D, GLES20.GL_TEXTURE_MAG_FILTER, GLES20.GL_LINEAR);
		GLUtils.texImage2D(GLES20.GL_TEXTURE_2D, 0, bmp, 0);// Load the bitmap into the bound texture.
		bmp.recycle();// We are done using the bitmap so we should recycle it.
	}

	public void forDraw(GL10 gl){
		forCount();
		forIndex();
		forRender();
		forDrawGLbuff();
	}

	private void forCount(){
		int count = 0;
		for(Screen screen:screens){
			count += screen.getCount();
		}
		count += mtrx.getCount();
		for(int i=0;i<mtrx.enemies.length;i++)
			if (mtrx.enemies[i]!=null)
				count += mtrx.enemies[i].getCount();
		count += mtrx.enemies.length;
		count += mtrx.player.getCount();
		count += joytic.getCount();
		vertices = new float[count*4*3];	// Our collection of vertices
		indices = new short[count*6];		// The indices for all textured quads
		uvs = new float[count*4*2];			// count imageobjects times 4 vertices times (u and v)
	}

	private void forIndex(){
		mtrx.index = 0;
		int index = mtrx.player.index(1)+1;
		for(Screen screen:screens){
			index = screen.index(index);
		}
		for(int i=0;i<mtrx.enemies.length;i++) {
			if (mtrx.enemies[i]!=null)
				index = mtrx.enemies[i].index(index) + 1;
		}
		index = joytic.index(index)+1;
	}

	private void forRender(){
		for(Screen screen:screens)
			screen.forRender();
		mtrx.forRender();
		joytic.forRender();
		//for_render
	}

	private void forDrawGLbuff(){
		// The vertex buffer.
		ByteBuffer bb = ByteBuffer.allocateDirect(vertices.length * 4);
		bb.order(ByteOrder.nativeOrder());
		vertexBuffer = bb.asFloatBuffer();
		vertexBuffer.put(vertices);
		vertexBuffer.position(0);
		// initialize byte buffer for the forRender list
		bb = ByteBuffer.allocateDirect(indices.length * 2);
		bb.order(ByteOrder.nativeOrder());
		drawListBuffer = bb.asShortBuffer();
		drawListBuffer.put(indices);
		drawListBuffer.position(0);
		// The texture buffer
		bb = ByteBuffer.allocateDirect(uvs.length * 4);
		bb.order(ByteOrder.nativeOrder());
		uvBuffer = bb.asFloatBuffer();
		uvBuffer.put(uvs);
		uvBuffer.position(0);
	}

	public Context getContext() {
		return ga;
	}

	public void play(){
		ga.admob.bannerhide();
		mtrx.load();
		status = 0;
	}

	public void win(){
		ga.admob.bannershow();
		ga.admob.interstitialshow();
		status = 2;
	}

	public void lose(){
		ga.admob.bannershow();
		ga.admob.interstitialshow();
		status = -1;
	}

	public void level() {
		status = 99;
	}

	public void backLevel() {
		if (app.level_select > 1){
			app.level_select--;
//			mtrx.load();
		}
	}

	public void nextLevel() {
		app.level_select++;
//		mtrx.load();
	}

}
