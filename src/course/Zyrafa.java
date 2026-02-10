package course;
import java.awt.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

import static java.lang.Math.pow;
import static java.lang.Math.sqrt;

public class Zyrafa {

    private List<Point> diagram;
    private List<Point> punkty;
    public int n; // ilość punktów
    private final int rozmiar = 600;
    public int dokladnosc;
    public int min; // min odległości między punktami

    public Zyrafa(){
        diagram = new ArrayList<>();
        punkty = new ArrayList<>();
    }

    public List<Point> getDiagram(){
        return diagram;
    }

    public void wykonaj(){
        if(!diagram.isEmpty())
            diagram.clear();
        if(!punkty.isEmpty())
            punkty.clear();
        losuj();
        rysuj();
    }

    private void losuj(){
        Random rand = new Random();

        while(punkty.size() < n){
            int x = rand.nextInt(rozmiar);
            int y = rand.nextInt(rozmiar);

            Point p = new Point(x, y);
            boolean b = true;

            for(int i = 0; i<punkty.size(); i++) {
                if (odleglosc(punkty.get(i), p) < min)
                    b = false;
            }


                if(b)
                    punkty.add(p);

        }
    }


    private double odleglosc(Point p1, Point p2){
        return sqrt(pow(p1.x - p2.x, 2) + pow(p1.y - p2.y, 2));
    }

    private void rysuj(){

        for(int x = 0; x<=rozmiar; x++){
            for(int y = 0; y<=rozmiar; y++){

                List<Double> list = new ArrayList<>();
                Point p = new Point(x, y);

                for(int i = 0; i<punkty.size(); i++){
                    list.add(odleglosc(punkty.get(i), p));
                }
                segregowanie(list);
                if(list.get(1) - list.get(0) <= (double)dokladnosc){
                    diagram.add(p);
                }

            }
        }

    }

    private void segregowanie(List<Double> list){
        List<Double> list2 = new ArrayList<>();
        while(!list.isEmpty()){
            int min = 0;
            for(int i = 1; i<list.size(); i++){
                if(list.get(i) < list.get(min))
                    min = i;
            }

            list2.add(list.get(min));
            list.remove(min);
        }

        list.addAll(list2);
    }
}
