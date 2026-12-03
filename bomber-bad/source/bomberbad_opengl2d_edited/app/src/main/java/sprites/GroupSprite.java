package sprites;

import java.util.ArrayList;
import java.util.List;
import ha.gapps.game.badbomb.GameView;

public class GroupSprite extends Sprite {

    public List<Sprite> sprites = new ArrayList<>();

    public GroupSprite(GameView gv) {
        super(gv);
    }

    public GroupSprite(GroupSprite parent) {
        super(parent.gv);
        parent.sprites.add(this);
    }

    public void texture() {
        for(int i = 0; i< sprites.size(); i++){
            sprites.get(i).texture();
        }
    }

    @Override
    public int getCount() {
        int count = 0;
        for(int i = 0; i< sprites.size(); i++)
            count += sprites.get(i).getCount();
        return count;
    }

    @Override
    public int index(int index) {
        for(int i=0;i<sprites.size();i++){
            index = sprites.get(i).index(index)+1;
        }
        return index;
    }

    @Override
    public void forRender() {
        for(int i=0;i<sprites.size();i++){
            sprites.get(i).forRender();
        }
    }

    @Override
    public void render() {
        for(int i=0;i<sprites.size();i++){
            sprites.get(i).render();
        }
    }

    @Override
    public void update() {
        super.update();
        for(int i=0;i<sprites.size();i++){
            sprites.get(i).update();
        }
    }
}
