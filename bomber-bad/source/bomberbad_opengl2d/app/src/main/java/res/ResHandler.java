package res;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Typeface;

import java.io.BufferedInputStream;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

import ha.gapps.game.badbomb.GameApp;

/**
 * Created by nguyen hong phuc on 5/31/2017.
 */

public class ResHandler {

    private static Map<String, Bitmap> BMPS = new HashMap<String, Bitmap>();	//
    private static Map<String, Typeface> TFS = new HashMap<String, Typeface>();	//

    /**
     * tra ve bitmap from assets
     * @param filename
     * @return
     */
    public static Bitmap GetBitmap(String filename) {
        Bitmap bm = BMPS.get(filename);
        if (bm == null){
            BufferedInputStream buf;
            try {
                buf = new BufferedInputStream(GameApp.CTX.getAssets().open(filename));
                bm = BitmapFactory.decodeStream(buf);
                BMPS.put(filename, bm);
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
        return bm;
    }

    public static Typeface GetTypeface(String filename){
        Typeface tf = TFS.get(filename);
        if (tf == null){
            tf = Typeface.createFromAsset(GameApp.CTX.getAssets(), filename);
            TFS.put(filename, tf);
        }
        return tf;
    }

}
