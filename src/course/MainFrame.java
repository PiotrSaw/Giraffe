package course;

import javax.swing.*;
import java.awt.*;

public class MainFrame extends JFrame {

    public MainFrame(){
        super("Punkty");

        JPanel panel = new MainPanel();
        add(panel);
        setVisible(true);
        setResizable(false);
        setLocation(new Point(800, 20));
        setSize(new Dimension(600, 780));
        setDefaultCloseOperation(EXIT_ON_CLOSE);
    }
}