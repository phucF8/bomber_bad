package sprites.bombs;

import ha.gapps.game.badbomb.GameView;
import sprites.Sprite;

public class BombExp extends Sprite {
    public BombExp(GameView gv) {
        super(gv);
        path = "bomb_exp.png";
        textureU = 3;
        textureV = 3;
        texture();
        w = 8;
        h = 8;
    }

    @Override
    public void update() {

    }
}
