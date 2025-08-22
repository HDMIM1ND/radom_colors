import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.Random;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {


        jframe_windows();

    }

    public  static  void  jframe_windows(){

        JFrame jFrame = new JFrame();
        jFrame.setLocationRelativeTo(null);
        jFrame.setVisible(true);
        jFrame.setExtendedState(JFrame.MAXIMIZED_BOTH);
        jFrame.setResizable(false);

        ActionListener action = new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                Random random  = new Random();
                Color color = new Color(random.nextInt()*255);
                jFrame.getContentPane().setBackground(color);

            }
        };
        Timer t = new Timer(900, action);
        t.setRepeats(true);
        t.start();









    }


}
