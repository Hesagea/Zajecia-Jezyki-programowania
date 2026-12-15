package Zajecia_4.Zad2;

import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;

public class DrawingPanel extends JPanel {
    private ArrayList<ArrayList<Point>> kreski = new ArrayList<>();
    // rectangle przechowuje współrzędne 4 wszystkich wierzchołków jest z bibiloteki jave.awt
    private Rectangle zaznaczenie;

    public DrawingPanel() {
        setBackground(Color.WHITE);
    }

    public ArrayList<ArrayList<Point>> getKreski() {
        return kreski;
    }

    public Rectangle getZaznaczenie() {
        return zaznaczenie;
    }

    public void setZaznaczenie(Rectangle zaznaczenie) {
        this.zaznaczenie = zaznaczenie;
    }

    @Override
    // to wbudowana klasa w swingu
    //uruchamia się automatycznie po otwarciu okna oraz przy panel.repaint()
    // Graphics g - to jakby pędzel od systemu
    protected void paintComponent(Graphics g) {
        //czyści ekran przed nowym rysowaniem
        super.paintComponent(g);
        //graphips2d jest lepsze bo może zmieniac grubość lini i by była przerywana
        Graphics2D g2 = (Graphics2D) g;

        // rysowanie wszystkich zapisanych kresek
        g2.setColor(Color.BLACK);
        // ustawienie na 2 pic grubość z 1 domyslnego
        g2.setStroke(new BasicStroke(2));
        for (ArrayList<Point> kreska : kreski) {
            for (int i = 0; i < kreska.size() - 1; i++) {
                Point p1 = kreska.get(i);
                Point p2 = kreska.get(i + 1);
                g2.drawLine(p1.x, p1.y, p2.x, p2.y);
            }
        }

        // rysowanie przerywanego prostokąta zaznaczenia (jeśli istnieje)
        if (zaznaczenie != null) {
            g2.setColor(Color.BLUE);

            Stroke przerywana = new BasicStroke(1, BasicStroke.CAP_BUTT/*ostre zakończenie*/, BasicStroke.JOIN_BEVEL/*ucina rogi w rogach kwadratu*/, 0/*to doczegoś innego więc jest 0*/, new float[]{5}/*wielkosc kreski przrywanej po 5 {kreski,przerwy} jak bysmy chcieli*/, 0/*określa skąd zacząć rysowanie*/);
            //ustawienie pędzla
            g2.setStroke(przerywana);
            //narysowanie zaznaczenia
            g2.draw(zaznaczenie);
        }
    }
}