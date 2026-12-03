package tiles;

import ha.gapps.game.badbomb.GameSetting;
import ha.gapps.game.badbomb.GameView;

import java.io.DataOutputStream;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import android.view.MotionEvent;

public class TileEditor {

	public static boolean STATUS = false;
	public static int ID;
	public int wT = 30,hT = 20;
	public int[][] maps = new int[wT][hT];

	private GameView gv;
	
	public TileEditor(GameView gv){
		this.gv = gv;
	}
	
	public void touch(MotionEvent e) {
		float xe = e.getX()/GameView.RATE;
		float ye = e.getY()/GameView.RATE;
		xe = xe + gv.mtrx.player.x*4 - 240;
		ye = ye + gv.mtrx.player.y*4 - 160;
		int x = (int) (xe/32);
		int y = (int) (ye/32);
		switch (ID) {
		case -3:
			gv.mtrx.player.x = x*8;
			gv.mtrx.player.y = y*8;
			break;
		default:
			gv.mtrx.setMap(x, y, ID);
			maps[x][y] = (byte) ID;
			break;
		}
		
	}
	
	public void save(){
		String filename = "bomberbad/map"+gv.app.level_select+".txt";
		File f = null;
		//SDcard is available
        f=new File("/sdcard/"+filename);
        if (!f.exists()){
        	try {
				f.createNewFile();
			} catch (IOException e) {
				e.printStackTrace();
			}
        }
        
        try {
			FileOutputStream fos = new FileOutputStream(f);
			DataOutputStream dos = new DataOutputStream(fos);
			for(int y=0;y<hT;y++){
				String str = "";
				for(int x=0;x<wT;x++){
					str+=maps[x][y]+",";
				}
				str+="\r\n";
				dos.writeBytes(str);
			}
			dos.flush();
			dos.close();
		} catch (FileNotFoundException fe) {
			System.out.println("FileNotFoundException : " + fe);
		} catch (IOException ioe) {
			System.out.println("IOException : " + ioe);
		}
	}

}
