package maingame;

import java.awt.Rectangle;
import java.awt.event.KeyEvent;
import javax.swing.ImageIcon;
import javax.swing.JLabel;

public class HeroModel extends JLabel {

    private JLabel hero;
    private Rectangle heroPosition;
    private int currentFrame = 1;
    private final int totalFrames = 3;
    private int topBlock;
    private int leftBlock;
    private int bottomBlock;
    private int rightBlock;

    public HeroModel(JLabel hero) {

        this.hero = hero;
        hero.setIcon(new ImageIcon(getClass().getResource("jestRight1_.png")));
        hero.setBounds(-10, 41, 90, 130); 
        heroPosition = hero.getBounds();     

    }

    public JLabel getHero() {
        return hero;
    }

    public Rectangle getHeroPosition() {
        return heroPosition;
    }

    public void setHeroPosition(Rectangle heroPosition, KeyEvent evt, AttackListener<Boolean> listener) {
        this.heroPosition = heroPosition;

        switch (evt.getKeyChar()) {

            case 'a': {

                if (heroPosition.x != leftBlock) {
                    heroPosition.x -= 10;
                }
                currentFrame++;
                if (currentFrame > totalFrames) {
                    currentFrame = 1;
                }
                String framePath = "jestLeft" + currentFrame + "_.png";
                hero.setIcon(new ImageIcon(getClass().getResource(framePath)));
//                System.out.println(hero.getBounds());
                break;
            }
            case 'd': {
                if (heroPosition.x != rightBlock) {
                    heroPosition.x += 10;
                }

                currentFrame++;
                if (currentFrame > totalFrames) {
                    currentFrame = 1;
                }
                String framePath = "jestRight" + currentFrame + "_.png";
                hero.setIcon(new ImageIcon(getClass().getResource(framePath)));
//                System.out.println(hero.getBounds());
                break;
            }

            case 's': {

                if (heroPosition.y != bottomBlock) {
                    heroPosition.y += 10;
                }

                currentFrame++;
                if (currentFrame > totalFrames) {
                    currentFrame = 1;
                }
                String framePath = "jestRight" + currentFrame + "_.png";
                hero.setIcon(new ImageIcon(getClass().getResource(framePath)));
//                System.out.println(hero.getBounds());
                break;
            }
            case 'w': {
                if (heroPosition.y != topBlock) {
                    heroPosition.y -= 10;
                }

                currentFrame++;
                if (currentFrame > totalFrames) {
                    currentFrame = 1;
                }
                String framePath = "jestRight" + currentFrame + "_.png";
                hero.setIcon(new ImageIcon(getClass().getResource(framePath)));
//                System.out.println(hero.getBounds());
                break;
            }

            case ' ': {
                listener.heroAttack(Boolean.TRUE);
                break;
            }
            default: {
            }
        }
        hero.setBounds(heroPosition);
    }

    public int getTopBlock() {
        return topBlock;
    }

    public void setTopBlock(int topBlock) {
        this.topBlock = topBlock;
    }

    public int getLeftBlock() {
        return leftBlock;
    }

    public void setLeftBlock(int leftBlock) {
        this.leftBlock = leftBlock;
    }

    public int getBottomBlock() {
        return bottomBlock;
    }

    public void setBottomBlock(int bottomBlock) {
        this.bottomBlock = bottomBlock;
    }

    public int getRightBlock() {
        return rightBlock;
    }

    public void setRightBlock(int rightBlock) {
        this.rightBlock = rightBlock;
    }

}
