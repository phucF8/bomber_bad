package ha.gapps.game.badbomb;

import ads.AdmobAds;
import tiles.TileEditor;
import android.app.Activity;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;

public class GameActivity extends Activity {

	View helperWnd;
	private GameView gv;
	public AdmobAds admob;

	@Override
	public void onCreate(Bundle savedInstanceState) {
		super.onCreate(savedInstanceState);
		requestWindowFeature(Window.FEATURE_NO_TITLE);
		this.getWindow().setFlags(WindowManager.LayoutParams.FLAG_FULLSCREEN
								| WindowManager.LayoutParams.FLAG_KEEP_SCREEN_ON
								| WindowManager.LayoutParams.SCREEN_ORIENTATION_CHANGED,
								WindowManager.LayoutParams.FLAG_FULLSCREEN);
		setContentView(gv = new GameView(this));
		admob = new AdmobAds(this);
//		BannerAdsI();
//		InterstitialAds();
	}

	@Override
	protected void onDestroy() {
		super.onDestroy();
		gv.handler.removeCallbacksAndMessages(null);
	}

	@Override
	protected void onPause() {
		super.onPause();
		gv.running(false);
	}

	@Override
	protected void onResume() {
		super.onResume();
		gv.running(true);
	}


}
