package Zajecia_4.Zad3;

import java.awt.Color;
import java.awt.Point;
import java.awt.geom.RectangularShape;

public class Figura {
    private final RectangularShape ksztalt;
    private final Color kolor;

    public Figura(RectangularShape ksztalt, Color kolor) {
        this.ksztalt = ksztalt;
        this.kolor = kolor;
    }

    public RectangularShape getKsztalt() {
        return ksztalt;
    }

    public Color getKolor() {
        return kolor;
    }

    // sprawdza, czy kliknięto wewnątrz tej figury
    public boolean czyZawiera(Point p) {
        return ksztalt.contains(p);
    }

    // ustawia środek figury/przesywa figure dokładnie w punkcie (srodekX, srodekY)
    public void ustawSrodek(double srodekX, double srodekY) {
        double x = srodekX - ksztalt.getWidth() / 2.0;
        double y = srodekY - ksztalt.getHeight() / 2.0;
        ksztalt.setFrame(x, y, ksztalt.getWidth(), ksztalt.getHeight());
    }
}