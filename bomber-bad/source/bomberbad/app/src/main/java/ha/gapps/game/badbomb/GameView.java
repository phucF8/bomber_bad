package ha.gapps.game.badbomb;

import joytics.Joytic;
import maps.LevelMaker;
import moregames.MoreGameButton;
import resources.ResourceManager;
import tiles.TileEditor;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Paint.Style;
import android.graphics.Typeface;
import android.os.Bundle;
import android.os.Handler;
import android.view.MotionEvent;
import android.view.SurfaceHolder;
import android.view.SurfaceView;

import com.google.firebase.analytics.FirebaseAnalytics;

import java.util.ArrayList;
import java.util.List;

public class GameView extends SurfaceView implements SurfaceHolder.Callback  {


	public GameActivity ga;
	public static Context CTX;
	public static float RATE = 1;
	public static int width, height;
	public MapGame mtrx;
	public Paint pa = new Paint();
	public Paint paTitle = new Paint();
	private Paint paCount = new Paint();
	public GameApp app;
	public boolean running = true;
	public Handler handler = new Handler();
	private List<MoreGameButton> moregames = new ArrayList<>();
	public ResourceManager resMng;
	public LevelMaker lvMaker;
	
	private void setFullScreen(){
		width = ga.getWindowManager().getDefaultDisplay().getWidth();
		height = ga.getWindowManager().getDefaultDisplay().getHeight();// - getStatusBarHeight();
		float rateh = height/320f;
		float ratew = width/480f;
		RATE = rateh<ratew?rateh:ratew;
	}
	
	public byte status;
	
	public GameView(GameActivity ga) {
		super(ga);
		this.ga = ga;
		setFullScreen();
		pa.setStyle(Style.STROKE);
		setKeepScreenOn(true);
		CTX = getContext();
		resMng = new ResourceManager(this);
		width =  ga.getWindowManager().getDefaultDisplay().getWidth();
		app = (GameApp) ga.getApplicationContext();
		app.load();
		joytic = new Joytic(this);
		edtTile = new TileEditor(this);
		mtrx = new MapGame(this);
		lvMaker = new LevelMaker(this);
		status = 100;
		pa.setColor(Color.BLACK);
		pa.setStyle(Paint.Style.FILL);
		paTitle.setColor(0xFFBA0000);
		paTitle.setStyle(Paint.Style.FILL);
		paTitle.setTextSize(height/6);
		Typeface tf = Typeface.createFromAsset(getContext().getAssets(), "fonts/SuperMario256.ttf");
		paTitle.setTypeface(tf);
		paCount.setColor(Color.BLACK);
		paCount.setTextAlign(Paint.Align.CENTER);
		paCount.setTextSize(height/3);
		moregameInit();
        loopByThread();
	}

	private void moregameInit(){
		/*moregames.add(new MoreGameButton(this,"basic.game.core.softroadfighter","moregame0.png"));
		moregames.add(new MoreGameButton(this,"funbox.game.contra_cutout","moregame1.png"));
		for(int i=0;i<moregames.size();i++){
			moregames.get(i).x = 60*(i+1);
			moregames.get(i).y = 240;
		}*/
	}

	/**
	 * game loop
	 */
	private void loop(){
		if (running) {
			switch (status) {
				case -1:
				case 0:
					update();
					break;
				case 1:
					break;
			}
			invalidate();
			handler.post(new Runnable() {
				@Override
				public void run() {
					loop();
				}
			});
		}
	}


	public void update() {
		switch (status) {
		case 0:
			mtrx.update();
			break;
		case Byte.MAX_VALUE:
			lvMaker.update();
			break;
		}

	}

	private int hBlack;
	private float cw,ch;

	public void doDraw(Canvas c) {
		c.drawColor(0xFF2B2B2B);
		switch (status) {
		case -100:
		case 0:
			c.save();
			c.scale(RATE, RATE);
			mtrx.drawGame(c);
			joytic.draw(c);
			c.restore();
			break;
		case -1:
		case 1:
		case 100:
			c.save();
			c.scale(RATE, RATE);
			mtrx.drawGame(c);
			mtrx.top_screen.draw(c);
			c.restore();
			cw = c.getWidth();
			ch = c.getHeight();
			hBlack += (ch/3 - hBlack)/10;
			c.drawRect(0, 0, cw, hBlack, pa);
			c.drawRect(0, ch - hBlack, cw, ch, pa);
			drawMoreGame(c);
			if (status == 100)
				c.drawText("BAD BOMB", cw / 16, ch / 9 * 8, paTitle);
			break;
			case Byte.MAX_VALUE:
				c.save();
				c.scale(RATE, RATE);
				mtrx.drawGame(c);
				if (mtrx.isShowTiles)
					joytic.draw(c);
				c.restore();
				break;
		}
	}

	private void drawMoreGame(Canvas c){
		for(int i=0;i<moregames.size();i++){
			MoreGameButton bt = moregames.get(i);
			bt.x = (int)(cw - cw/6*i - cw/12);
			bt.y = (int)(ch/6*5);
			bt.w = (int)(ch/6);
			bt.h = bt.w;
			moregames.get(i).draw(c);
		}
	}

	
	public TileEditor edtTile;
	public Joytic joytic; 
	public boolean onTouchEvent(MotionEvent e) {
		switch (status) {
			case Byte.MAX_VALUE:
				lvMaker.onTouch(e);
				if (mtrx.isShowTiles)
					joytic.touch(e);
				return true;
			case -100:
				edtTile.touch(e);
				return true;
			case 0:
				joytic.touch(e);
				return true;
			default:
				for(int i=0;i<moregames.size();i++){
					moregames.get(i).onTouch(e);
				}
				return mtrx.top_screen.onTouchEvent(e);
			}
	}
	
	
	public void play(){
		ga.admob.bannerhide();
		mtrx.load();
		status = 0;
		hBlack = 0;
		mtrx.isShowTiles = false;
		Bundle b = new Bundle();
		b.putLong("level", app.level_select);
		ga.analytics.logEvent(FirebaseAnalytics.Event.LEVEL_START, b);
	}

	public void win(){
		ga.admob.bannershow();
		ga.admob.interstitialshow(ga);
		status = 1;
		Bundle b = new Bundle();
		b.putLong("level", app.level_select);
		b.putBoolean(FirebaseAnalytics.Param.SUCCESS, true);
		ga.analytics.logEvent(FirebaseAnalytics.Event.LEVEL_END, b);
	}

	public void lose(){
		ga.admob.bannershow();
		ga.admob.interstitialshow(ga);
		status = -1;
		mtrx.top_screen.show();
		Bundle b = new Bundle();
		b.putLong("level", app.level_select);
		b.putBoolean(FirebaseAnalytics.Param.SUCCESS, false);
		ga.analytics.logEvent(FirebaseAnalytics.Event.LEVEL_END, b);
	}

	public void running(boolean b) {
		if (!running) {
			if (b){
				running = b;
				loop();
			}
		}else {
			running = b;
		}
	}










    private GameThread mThread;

    private void loopByThread(){
        getHolder().addCallback(this);
        mThread = new GameThread(this);
        mThread.start();
    }


    @Override
    public void surfaceCreated(SurfaceHolder surfaceHolder) {
        if (!mThread.isAlive()) {
            mThread = new GameThread(this);
            mThread.setRunning(true);
            mThread.start();
        }
    }

    @Override
    public void surfaceChanged(SurfaceHolder surfaceHolder, int i, int i1, int i2) {

    }

    @Override
    public void surfaceDestroyed(SurfaceHolder surfaceHolder) {
        if (mThread.isAlive()) {
            mThread.setRunning(false);
        }
    }

	public void myMap(){
    	lvMaker.xCen = mtrx.player.x;
		lvMaker.yCen = mtrx.player.y;
		status = Byte.MAX_VALUE;
		ga.admob.bannerhide();
		mtrx.load();
		mtrx.showTiles();
		hBlack = 0;
	}

	private class GameThread extends Thread{
        static final long FPS = 24;
        private GameView mySufaceView;
        private SurfaceHolder mHolder;
        private boolean running = false;

        public GameThread(GameView mySufaceView) {
            this.mySufaceView = mySufaceView;
            mHolder = mySufaceView.getHolder();
        }

        public void setRunning(boolean run) {
            running = run;
        }

        @Override
        public void run() {
            long ticksPS = 1000 / FPS;
            long startTime;
            long sleepTime;
            while (running) {
                Canvas c = null;
                startTime = System.currentTimeMillis();
                mySufaceView.update();
                try {
                    c = mHolder.lockCanvas();
                    synchronized (mHolder) {
                        if (c!=null) mySufaceView.doDraw(c);
                    }
                } finally {
                    if (c != null) {
                        mHolder.unlockCanvasAndPost(c);
                    }
                }
                sleepTime = ticksPS - (System.currentTimeMillis() - startTime);
                try {
                    if (sleepTime > 0)
                        sleep(sleepTime);
                } catch (Exception e) {

                }
            }
        }
    }



}
