package utilities;

import android.content.Context;
import android.content.SharedPreferences;

public class IOUtil {
	
	private static SharedPreferences prefs = null;
	
	public static int getInt(Context ctx, String key, int defaultValue){
		if (prefs == null)
			prefs = ctx.getSharedPreferences(ctx.getPackageName(), ctx.MODE_PRIVATE);
		return prefs.getInt(key, defaultValue);
	}

	public static void setInt(Context ctx, String key, int value){
		if (prefs == null)
			prefs = ctx.getSharedPreferences(ctx.getPackageName(), ctx.MODE_PRIVATE);
		SharedPreferences.Editor editor = prefs.edit();
		editor.putInt(key, value);
		editor.commit();
	}
	
}
