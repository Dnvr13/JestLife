package maingame;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.*;

public class MonsterAnimation extends JLabel {

    private JLabel monster;
    private Timer timer;
    private int currentFrame = 1;
    private final int totalFrames = 3;
    private String monsterIcon;
    private int animateDelay = 100;

//    Monster with default delay 
    public MonsterAnimation() {

        timer = new Timer(animateDelay, new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {                
                currentFrame++;
                if (currentFrame > totalFrames) {
                    currentFrame = 1;
                }
                String framePath = monsterIcon + currentFrame + ".png";
                monster.setIcon(new ImageIcon(getClass().getResource(framePath)));
            }
        });
    }

//    Monster with custom delay
    public MonsterAnimation(int delay) {

        timer = new Timer(delay, new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {                
                currentFrame++;
                if (currentFrame > totalFrames) {
                    currentFrame = 1;
                }
                String framePath = monsterIcon + currentFrame + ".png";
                monster.setIcon(new ImageIcon(getClass().getResource(framePath)));
            }
        });
    }

    public JLabel getMonster() {
        return monster;
    }

    public void setMonster(int x, int y, int width, int height, String monsterIcon,JLabel monster) {
        this.monster = monster;
        this.monsterIcon = monsterIcon;
        monster.setIcon(new ImageIcon(getClass().getResource(monsterIcon + currentFrame + ".png")));
        monster.setBounds(x, y, width, height);
    }

    public void start() {
        timer.start();
    }

    public void stop() {
        timer.stop();
    }

}
