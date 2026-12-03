package sprites;

import ha.gapps.game.badbomb.GameView;

public class GameObject extends Sprite {

    public float xo,yo;
    public float ww,hh;

    public GameObject(GroupSprite parent,String path,float x,float y,float w,float h) {
        super(parent,path);
        xo = x;
        yo = y;
        ww = this.w = w;
        hh = this.h = h;
    }

    @Override
    public void update() {
        //x = gv.xCamera/GameView.RATEW + GameView.width/GameView.RATEW - 16;
        x = gv.xCamera/GameView.RATEW + xo;
        y = gv.yCamera/GameView.RATEH + yo;
        w += (ww - w)/10;
        h += (hh - h)/10;
    }

}
