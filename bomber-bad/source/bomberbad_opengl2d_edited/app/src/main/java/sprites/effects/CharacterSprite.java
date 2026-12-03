package sprites.effects;

import sprites.GameObject;
import sprites.GroupSprite;

public class CharacterSprite extends GameObject {

    public CharacterSprite(GroupSprite textGame, Character c, float size) {
        super(textGame,"font.png",0,0,size,size);
        textureV = 16;
        textureU = 16;
        u = c% textureU;
        v = c/ textureU;
    }

    public void setCharacter(char c) {
        u = c% textureU;
        v = c/ textureU;
    }

    public void destroy() {
        parent.sprites.remove(this);
    }

}
