package course;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class MainPanel extends JPanel implements ActionListener {


    private JButton zyrafa1;
    private JButton zyrafa2;
    private JButton zyrafa3;
    private JButton zyrafa4;
    private JButton zyrafa5;
    private JButton zyrafa6;
    private List<Point> diagram1;
    private Zyrafa zyrafa = new Zyrafa();
    private Color color;

    public MainPanel() {

        diagram1 = new ArrayList<>();

        zyrafa1 = new JButton("Żyrafa siatkowana");
        zyrafa1.setBounds(0, 600, 300, 50);
        zyrafa1.addActionListener(this);

        zyrafa2 = new JButton("Żyrafa zachodnioafrykańska");
        zyrafa2.setBounds(0, 650, 300, 50);
        zyrafa2.addActionListener(this);

        zyrafa3 = new JButton("Żyrafa numbijska");
        zyrafa3.setBounds(0, 700, 300, 50);
        zyrafa3.addActionListener(this);

        zyrafa4 = new JButton("Żyrafa kordofańska");
        zyrafa4.setBounds(300, 600, 300, 50);
        zyrafa4.addActionListener(this);

        zyrafa5 = new JButton("Żyrafa angolska");
        zyrafa5.setBounds(300, 650, 300, 50);
        zyrafa5.addActionListener(this);

        zyrafa6 = new JButton("Żyrafa rotszylda");
        zyrafa6.setBounds(300, 700, 300, 50);
        zyrafa6.addActionListener(this);

        setLayout(null);
        add(zyrafa1);
        add(zyrafa2);
        add(zyrafa3);
        add(zyrafa4);
        add(zyrafa5);
        add(zyrafa6);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        Object source = e.getSource();
        if(source == zyrafa1){
            zyrafa.n = 40;
            zyrafa.dokladnosc = 10;
            zyrafa.min = 60;
            diagram1 = zyrafa.getDiagram();
            color = new Color(210, 199, 192);
            setBackground(new Color(122, 70, 45));
            zyrafa.wykonaj();
        }else if(source == zyrafa2){
            zyrafa.n = 55;
            zyrafa.dokladnosc = 13;
            zyrafa.min = 70;
            diagram1 = zyrafa.getDiagram();
            color = new Color(231, 213, 184);
            setBackground(new Color(159, 116, 70));
            zyrafa.wykonaj();
        }else if(source == zyrafa3){
            zyrafa.n = 28;
            zyrafa.dokladnosc = new Random().nextInt(3) + 6;
            zyrafa.min = 90;
            diagram1 = zyrafa.getDiagram();
            color = new Color(230, 213, 176);
            setBackground(new Color(150, 109, 66));
            zyrafa.wykonaj();
        }else if(source == zyrafa4){
            zyrafa.n = 45;
            zyrafa.dokladnosc = 13;
            zyrafa.min = 70;
            diagram1 = zyrafa.getDiagram();
            color = new Color(191, 176, 150);
            setBackground(new Color(140, 115, 83));
            zyrafa.wykonaj();
        }else if(source == zyrafa5){
            zyrafa.n = 40;
            zyrafa.dokladnosc = 11;
            zyrafa.min = 80;
            diagram1 = zyrafa.getDiagram();
            color = new Color(207, 186, 152);
            setBackground(new Color(114, 77, 39));
            zyrafa.wykonaj();
        }else if(source == zyrafa6){
            zyrafa.n = 25;
            zyrafa.dokladnosc = 11;
            zyrafa.min = 80;
            diagram1 = zyrafa.getDiagram();
            color = new Color(234, 202, 169);
            setBackground(new Color(111, 75, 51));
            zyrafa.wykonaj();
        }
        repaint();
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        g.setColor(color);
        for(int i = 0; i<diagram1.size(); i++){
            g.drawOval(diagram1.get(i).x, diagram1.get(i).y, 1, 1);
        }
    }
}