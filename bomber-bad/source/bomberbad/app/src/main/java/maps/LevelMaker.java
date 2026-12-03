package maps;

import android.os.Environment;
import android.view.MotionEvent;
import android.widget.Toast;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;

import ha.gapps.game.badbomb.GameSetting;
import ha.gapps.game.badbomb.GameView;
import utilities.PermissionUtil;

import static ha.gapps.game.badbomb.GameView.RATE;

public class LevelMaker {

    public int xCen,yCen;
    private GameView gv;
    private float ex,ey;
    private int value;
//    private ImageGame imgSave;
//    private ImageGame imgTiles;

    public LevelMaker(GameView gv){
        this.gv = gv;
//        imgSave = new ImageGame(gv,21);
//        imgTiles = new ImageGame(gv,22);
//        setVisible(false);
    }

    public void update(){
        move();
    }

    protected void move() {
        int drct = gv.joytic.move;
        switch (drct) {
            case 0:// right
                xCen++;
                break;
            case 1:// left
                xCen--;
                break;
            case 2:// down
                yCen++;
                break;
            case 3:// up
                yCen--;
                break;
        }
    }

    public void onTouch(MotionEvent e) {
        ex = e.getX() / RATE;
        ey = e.getY() / RATE;
        if (gv.mtrx.isShowTiles) {
            int xT = (int) ex / GameSetting.TILE_BY_PIXEL;
            int yT = (int) ey / GameSetting.TILE_BY_PIXEL;
            if (e.getAction() == MotionEvent.ACTION_UP){
                if (ey <  GameSetting.TILE_BY_PIXEL*3) {
                    value = yT*8+xT;
                    switch (value){
                        case 22:
                            save();
                            break;
                        case 23:
                            gv.status = 100;
                            gv.mtrx.showMap();
                            break;
                        default:
                            gv.mtrx.showMap();
                            break;
                    }

                }
            }
        }else{
            int xT = (int) (ex + xCen*GameSetting.grid-240)/GameSetting.TILE_BY_PIXEL;
            int yT = (int) (ey + yCen*GameSetting.grid-160)/GameSetting.TILE_BY_PIXEL;
            if (!(xT<0||xT>=30||yT<0||yT>=20)) {
                switch (value){
                    case 6:
                    case 7:
                        gv.mtrx.setMap(xT, yT, 0);
                        break;
                    default:
                        gv.mtrx.setMap(xT, yT, value + 1);
                        break;
                }
            }
            gv.mtrx.drawMap(value, xT, yT);
        }
    }

    public void init(int width, int height) {
//        imgSave.x = (int) (width - imgSave.w/2 + gv.xCamera/RATE*2);
//        imgSave.y = height - imgSave.h/2;
//        imgTiles.x = (int) (imgTiles.w/2+gv.xCamera/RATE);
//        imgTiles.y = imgTiles.h/2;
    }

    public void save(){
        saveCache(gv.app.level_select);
        saveSDCard(gv.app.level_select);
    }

    private void saveCache(int level){
        File f = new File(gv.getContext().getCacheDir(),"map"+level+".txt");
        try {
            FileOutputStream fos = new FileOutputStream(f);
            gv.mtrx.save(fos);
            Toast.makeText(gv.getContext(),"MAP "+level+" SAVED TO CACHE",Toast.LENGTH_LONG).show();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private void saveSDCard(int level){
        if (PermissionUtil.CheckPermission(gv.getContext())){
            File dir = new File(Environment.getExternalStorageDirectory(),"BOMBER BAD");
            if (!dir.exists())
                dir.mkdir();
            File f = new File(dir,"map"+level+".txt");
            try {
                FileOutputStream fos = new FileOutputStream(f);
                gv.mtrx.save(fos);
                Toast.makeText(gv.getContext(),"MAP "+level+" SAVED TO "+f.getAbsolutePath(),Toast.LENGTH_LONG).show();
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
    }




}
