package sprites.effects;

import java.util.ArrayList;
import java.util.List;
import ha.gapps.game.badbomb.GameView;
import sprites.GroupSprite;
import sprites.Sprite;

public class TextGame extends GroupSprite {

    public String str;
    public List<CharacterSprite> characters = new ArrayList<>();
    private float fontSize;
    private int align;
    public float xo,yo;//la x y tinh tu xCamera,yCamera - bi tinh lai trong qua trinh update

    public TextGame(GroupSprite parent,int length,float fontSize) {
        super(parent);
        this.fontSize = fontSize;
        w = length*fontSize;
        h = fontSize;
        for(int i=0;i<length;i++) {
            characters.add(new CharacterSprite(this, ' ', fontSize));
        }
    }

    public void setAlign(int align){
        this.align = align;
    }

    public void update(){
        x = gv.xCamera/ GameView.RATEW + xo;
        y = gv.yCamera/GameView.RATEH + yo;
        switch (align){
            case 0:
                updateRig();
                break;
            case 1:
//                updateLef();
                break;
            case 2:
                updateCen();
                break;
        }

    }

    private void updateRig() {
        int j = 0;
        for (int i = characters.size() - 1; i >= 0; i--) {
            characters.get(i).x = x - j * fontSize - fontSize / 2;
            characters.get(i).y = y;
            j++;
        }
    }

    private void updateCen(){
        int j = 0;
        for (int i = characters.size() - 1; i >= 0; i--) {
            characters.get(i).x = x - j * fontSize - fontSize / 2+w/2;
            characters.get(i).y = y;
            j++;
        }
    }

    public void setText(String str) {
        if (!str.equals(this.str)) {
            this.str = str;
            for(int i=0;i<characters.size();i++){
                characters.get(i).setCharacter(' ');
            }
            int i=0,j=0;
            switch (align){
                case 2:
                    i = (characters.size() - str.length())/2;
                    break;
                case 0:
                    i = characters.size() - str.length();
                    break;
            }
            for (; i < characters.size() && j<str.length(); i++) {
                characters.get(i).setCharacter(str.charAt(j));
                j++;
            }

        }
    }

}
