import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class BtnHandler implements ActionListener {


    @Override
    public void actionPerformed(ActionEvent e) {
        //JOptionPane.showMessageDialog(null,"Hello! Fazeel");
        if(e.getActionCommand().equals("Right")) {
            for (int i = 0; i < 10; i++) {
                refGui.fr.setLocation(refGui.fr.getLocation().x+10,refGui.fr.getLocation().y);
            }
        }
        else if(e.getActionCommand().equals("Left")) {
            for (int i = 0; i < 10; i++) {
                refGui.fr.setLocation(refGui.fr.getLocation().x-10,refGui.fr.getLocation().y);
            }
        }
    }
    MyGUI refGui;
    BtnHandler(MyGUI gui) {
        refGui = gui;
    }
}
