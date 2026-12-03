package sprites;

import ha.gapps.game.badbomb.GameView;

public class JoyticShoot extends JoyticSprite {

    public JoyticShoot(GameView gv) {
        super(gv);
        path = "shoot.png";
        texture();
        w = 32;
        h = 32;

    }

    @Override
    public void update() {
        x = gv.xCamera/GameView.RATEW + GameView.width/GameView.RATEW - 16;
        y = gv.yCamera/GameView.RATEH + 16;
    }
}
