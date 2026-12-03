package sprites;

import ha.gapps.game.badbomb.GameView;

public class JoticMove extends JoyticSprite {

    public JoticMove(GameView gv) {
        super(gv);
        path = "move.png";
        texture();
        w = 32;
        h = 32;
        xT = 16;
        yT = 16;
    }

    @Override
    public void update() {
        x = gv.xCamera/GameView.RATEW + xT;
        y = gv.yCamera/GameView.RATEH + yT;
    }
}
