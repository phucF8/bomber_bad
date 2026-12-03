package utilities;

import android.graphics.Color;

/**
 * Created by nguyen hong phuc on 3/29/2018.
 */

public class MyColor {

    public static final int ParseColor(String str){
        try {
            return Color.parseColor(str);
        }catch (Exception e){
            return Color.BLACK;
        }
    }

}
