package sprites;

import screens.Screen;

public class GameButton extends GameObject {

    private OnClickListener onClickListener;

    public GameButton(Screen screen, String path, float x, float y, float w, float h, OnClickListener onClickListener) {
        super(screen, path, x, y, w, h);
        this.onClickListener = onClickListener;
    }

    public void isOnClick(float ex,float ey){
        if (!(ex<xo- w /2 || ex>xo+ w /2 || ey<yo- h /2 || ey>yo+ h /2)){
            if (onClickListener!=null) {
                w = 2*ww;
                h = 2*hh;
                onClickListener.onClick();
            }
        }
    }

    public interface OnClickListener{
        void onClick();
    }

}
