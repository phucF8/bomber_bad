package utilities;

import android.content.Context;
import android.content.pm.PackageManager;
import android.content.pm.PackageManager.NameNotFoundException;

public class PakageUtil {

	public static boolean isPackageInstalled(Context ctx, String packagename) {
	    try {
	    	ctx.getPackageManager().getPackageInfo(packagename, PackageManager.GET_ACTIVITIES);
	        return true;
	    } catch (NameNotFoundException e) {
	        return false;
	    }
	}
	
}
