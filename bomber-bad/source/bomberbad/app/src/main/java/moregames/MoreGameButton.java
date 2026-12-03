package moregames;

import android.content.Intent;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Rect;
import android.net.Uri;
import android.view.MotionEvent;

import ha.gapps.game.badbomb.GameView;
import res.ResHandler;
import sprites.Sprite;

/**
 * Created by nguyen hong phuc on 6/1/2018.
 */

public class MoreGameButton extends Sprite {

    private String googlePlayLink;
    private boolean press;
    private Rect dst = new Rect();

    public MoreGameButton(GameView gv,String googlePlayLink,String bmName) {
        super(gv);
        w = 32;
        h = 32;
        pa.setColor(Color.RED);
        this.googlePlayLink = googlePlayLink;
        bmp = ResHandler.GetBitmap(bmName);
    }

    @Override
    public void draw(Canvas c) {
        c.save();
        c.translate(x,y);
        if (press) {
            //c.drawRect(-w*1.1f/2,-h*1.1f/2,w*1.1f/2,h*1.1f/2,pa);
            dst.left = (int) (-w * 1.1f / 2);
            dst.top = (int)(-h*1.1f/2);
            dst.right = (int) (w * 1.1f / 2);
            dst.bottom = (int)(h*1.1f/2);
            c.drawBitmap(bmp, null, dst, null);
        }else {
            //c.drawRect(-w/2,-h/2,w/2,h/2,pa);
            dst.left = (int) (-w/2);
            dst.top = (int) (-h/2);
            dst.right = (int) (w/2);
            dst.bottom = (int) (h/2);
            c.drawBitmap(bmp, null, dst, null);
        }
        c.restore();
    }

    @Override
    public void update() {

    }

    public void onTouch(MotionEvent e){
        if (e.getAction() == MotionEvent.ACTION_DOWN) {
            float ex = e.getX();
            float ey = e.getY();
            if (!(ex < x - w / 2 || ex > x + w / 2 || ey < y - h / 2 || ey > y + h / 2)) {
                press = true;
                try {
                    gv.getContext().startActivity(new Intent(Intent.ACTION_VIEW, Uri.parse("market //details?id=" + googlePlayLink)));
                } catch (android.content.ActivityNotFoundException anfe) {
                    gv.getContext().startActivity(new Intent(Intent.ACTION_VIEW, Uri.parse("https://play.google.com/store/apps/details?id=" + googlePlayLink)));
                }
            } else {
                press = false;
            }
        }else if (e.getAction() == MotionEvent.ACTION_UP){
            press = false;
        }
    }

}
