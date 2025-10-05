import javax.swing.*;
import java.awt.*;

public class MyGUI {
// step1
    // define container and GUI resources
    JFrame fr;
    JButton btnClick;
    JButton btnPress;

    BtnHandler hnd;
    // step 2: Create contsructor and call initializaer
    MyGUI() {
        initGui();
    }
    public void initGui()
    {
        //step: 3 init container and set layout
        fr = new JFrame("My GUI");
        hnd = new BtnHandler(this);
        FlowLayout fl = new FlowLayout();
        fr.setLayout(fl);

        fr.setLayout(new FlowLayout());

        //step: 4 init gui comp and dress them
        btnClick = new JButton("Left");
        btnClick.addActionListener(hnd);

        btnPress = new JButton("Right");
        btnPress.addActionListener(hnd);

        //step 5: create handler and attach with comp

        //step: 6 add comp to container
        fr.add(btnClick);
        fr.add(btnPress);
        //step: 7 dress up container .. size location closing behavior etc
        fr.setVisible(true);
        fr.setSize(400,400);
        fr.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

    }
}
