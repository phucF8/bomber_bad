package ha.gapps.game.badbomb;

import android.opengl.GLSurfaceView;
import android.os.Bundle;
import android.app.Activity;
import android.view.Window;
import android.view.WindowManager;
import android.widget.RelativeLayout;

import ads.AdmobAds;

public class GameActivity extends Activity {

	private GLSurfaceView glSurfaceView;// Our OpenGL Surfaceview
	public AdmobAds admob;
	
	@Override
	protected void onCreate(Bundle savedInstanceState) {
		super.onCreate(savedInstanceState);
		requestWindowFeature(Window.FEATURE_NO_TITLE);
		getWindow().setFlags(WindowManager.LayoutParams.FLAG_FULLSCREEN, WindowManager.LayoutParams.FLAG_FULLSCREEN);// Fullscreen mode
        glSurfaceView = new GLSurf(this);	// We create our Surfaceview for our OpenGL here.
		setContentView(glSurfaceView);				// Set our view.
		admob = new AdmobAds(this);
	}

	@Override
	protected void onStart() {
		super.onStart();
	}

	@Override
	protected void onPause() {
		super.onPause();
		glSurfaceView.onPause();
	}

	@Override
	protected void onResume() {
		super.onResume();
		glSurfaceView.onResume();
	}

}
