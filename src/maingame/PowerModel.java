package maingame;

import java.awt.Rectangle;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.ImageIcon;
import javax.swing.JLabel;
import javax.swing.Timer;

/**
 *
 * @author Jerson
 */
public class PowerModel extends JLabel {

    private JLabel power;
    private int powerSpeed = 30; 
    private Timer timer;
    private Rectangle powerRec;
    private int block; 
    private JLabel[] enemy;  

    public PowerModel(JLabel power, int block) {
        this.power = power;
        this.block = block;
        power.setIcon(new ImageIcon(getClass().getResource("jestPower.png")));
        power.setBounds(0, 2, 150, 150);
        power.setVisible(false);

        powerRec = power.getBounds();

        timer = new Timer(powerSpeed, new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {

                powerRec.x += 30;
                power.setBounds(powerRec);
                
                
                if (powerRec.x >= block) {
                    timer.stop();
                    System.out.println("STOP");
                }
                
                
                for(int i=0;i<enemy.length;i++){
                    
                    if(powerRec.getBounds().intersects(enemy[i].getBounds())){                        
                        Constant.hits++;              
                        System.out.println(Constant.hits);
                        power.setVisible(false);
                        timer.stop();
                    }
                    
                }
            }
        });
    }

    public JLabel getPower() {
        return power;
    }

    public void setPower(JLabel power) {
        this.power = power;
    }

    public int getPowerSpeed() {
        return powerSpeed;
    }

    public void setPowerSpeed(int powerSpeed) {
        this.powerSpeed = powerSpeed;
    }

    public Timer getTimer() {
        return timer;
    }

    public void setTimer(Timer timer) {
        this.timer = timer;
    }
   

    public Rectangle getPowerRec() {
        return powerRec;
    }

    public void setPowerRec(Rectangle powerRec) {
        this.powerRec = powerRec;
    }

    public JLabel[] getEnemy() {
        return enemy;
    }

    public void setEnemy(JLabel[] enemy) {
        this.enemy = enemy;        
    }
    
    
    

}
