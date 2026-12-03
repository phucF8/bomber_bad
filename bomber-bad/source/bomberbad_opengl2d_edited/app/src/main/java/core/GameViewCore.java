package core;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.view.SurfaceView;

import java.io.BufferedInputStream;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

public class GameViewCore extends SurfaceView {

	public GameViewCore(Context context) {
		super(context);
	}

	Map<String, Bitmap> bmps = new HashMap<String, Bitmap>();
	public Bitmap getBitmap(String filename) {
		Bitmap bm = bmps.get(filename);
		if (bm == null) {
			BufferedInputStream buf;
			try {
				buf = new BufferedInputStream(getContext().getAssets().open(filename));
				bm = BitmapFactory.decodeStream(buf);
			} catch (IOException e) {
				e.printStackTrace();
				return null;
			}
			bmps.put(filename, bm);
		}
		return bm;
	}
}
