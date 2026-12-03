package ha.gapps.game.badbomb;

import android.app.Activity;
import android.media.AudioManager;
import android.os.Bundle;
import android.view.Window;
import android.view.WindowManager;
import ads.AdmobAds;

public class GameActivity extends Activity {

	private GLSurf glSurfaceView;// Our OpenGL Surfaceview
	public AdmobAds admob;
	
	@Override
	protected void onCreate(Bundle savedInstanceState) {
		super.onCreate(savedInstanceState);
		requestWindowFeature(Window.FEATURE_NO_TITLE);
		setVolumeControlStream(AudioManager.STREAM_MUSIC);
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

	@Override
	public void onBackPressed() {
		switch (glSurfaceView.mRenderer.status){
			case 0:
				glSurfaceView.mRenderer.status = 88;
				break;
			case 1:
			case -1:
				glSurfaceView.mRenderer.status = 99;
				break;
			case 100:
				super.onBackPressed();
				break;
			default:
				glSurfaceView.mRenderer.status = 100;
				break;
		}
	}
}
