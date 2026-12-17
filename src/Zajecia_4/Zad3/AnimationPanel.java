package Zajecia_4.Zad3;

import javax.swing.*;
import java.awt.*;
import java.awt.geom.Ellipse2D;
import java.awt.geom.Rectangle2D;
import java.awt.geom.RoundRectangle2D;
import java.util.ArrayList;

public class AnimationPanel extends JPanel {
    private final ArrayList<Point> miejsca = new ArrayList<>(); // 9 pól (środki)
    private final ArrayList<Figura> figury = new ArrayList<>(); // 5 figur
    private Figura wybranaFigura = null;

    // Teksty dwóch liczników wyświetlanych obok siebie u góry ekranu
    private String tekstStoper = "Czas po kliknięciu: 0.00 s";
    private String tekstOdliczanie = "Czas ruchu do zera: 0.00 s";
    private String podpowiedz = "1. Kliknij jedną z 5 figur";

    public AnimationPanel() {
        setBackground(Color.WHITE);

        // tworzenie 9 miejsc w siatce 3x3 (3 kolumny x 3 wiersze)
        int[] kolumnyX = {110, 260, 410};
        int[] wierszeY = {135, 245, 355};
        for (int y : wierszeY) {
            for (int x : kolumnyX) {
                miejsca.add(new Point(x, y));
            }
        }

        // tworzenia 5 figur i ustawiamy je na pierwszych 5 miejscach (indeksy 0..4)
        figury.add(new Figura(new Ellipse2D.Double(0, 0, 62, 62), new Color(66, 133, 244)));
        figury.add(new Figura(new Rectangle2D.Double(0, 0, 62, 62), new Color(234, 67, 53)));
        figury.add(new Figura(new RoundRectangle2D.Double(0, 0, 62, 62, 22, 22), new Color(52, 168, 83)));
        figury.add(new Figura(new Ellipse2D.Double(0, 0, 62, 62), new Color(251, 188, 5)));
        figury.add(new Figura(new RoundRectangle2D.Double(0, 0, 62, 62, 22, 22), new Color(156, 39, 176)));

        for (int i = 0; i < figury.size(); i++) {
            Point p = miejsca.get(i);
            figury.get(i).ustawSrodek(p.x, p.y);
        }
    }

    public ArrayList<Point> getMiejsca() {
        return miejsca;
    }

    public ArrayList<Figura> getFigury() {
        return figury;
    }

    public Figura getWybranaFigura() {
        return wybranaFigura;
    }

    public void setWybranaFigura(Figura wybranaFigura) {
        this.wybranaFigura = wybranaFigura;
    }

    public void setTekstStoper(String tekstStoper) {
        this.tekstStoper = tekstStoper;
    }

    public void setTekstOdliczanie(String tekstOdliczanie) {
        this.tekstOdliczanie = tekstOdliczanie;
    }

    public void setPodpowiedz(String podpowiedz) {
        this.podpowiedz = podpowiedz;
    }

    // Sprawdza, czy na danym polu nie stoi już inna figura
    public boolean czyMiejsceWolne(Point miejsce) {
        for (Figura f : figury) {
            double odleglosc = Point.distance(
                    f.getKsztalt().getCenterX(),
                    f.getKsztalt().getCenterY(),
                    miejsce.x,
                    miejsce.y
            );
            if (odleglosc < 5) {
                return false; // pole jest już zajęte
            }
        }
        return true;
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2 = (Graphics2D) g;
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        // --- GÓRNY PASEK Z DWOMA LICZNIKAMI OBOK SIEBIE ---
        g2.setFont(new Font("SansSerif", Font.BOLD, 14));
        g2.setColor(new Color(30, 100, 200)); // niebieski: licznik rosnący
        g2.drawString(tekstStoper, 25, 30);

        g2.setColor(new Color(200, 50, 50));  // czerwony: licznik malejący do 0
        g2.drawString(tekstOdliczanie, 265, 30);

        g2.setFont(new Font("SansSerif", Font.PLAIN, 12));
        g2.setColor(Color.DARK_GRAY);
        g2.drawString(podpowiedz, 25, 55);

        // --- RYSOWANIE 9 MIEJSC (SZARE PRZERYWANE POLA) ---
        Stroke przerywana = new BasicStroke(1.5f, BasicStroke.CAP_BUTT, BasicStroke.JOIN_BEVEL, 0, new float[]{5}, 0);
        g2.setStroke(przerywana);
        g2.setColor(Color.LIGHT_GRAY);

        for (Point m : miejsca) {
            // Rysujemy pole 80x80 wyśrodkowane wokół punktu m
            g2.drawRoundRect(m.x - 40, m.y - 40, 80, 80, 15, 15);
        }

        // --- RYSOWANIE 5 FIGUR ---
        for (Figura f : figury) {
            g2.setColor(f.getKolor());
            g2.fill(f.getKsztalt());

            // Czarna obwódka wokół aktualnie wybranej figury
            if (f == wybranaFigura) {
                g2.setColor(Color.BLACK);
                g2.setStroke(new BasicStroke(3));
                g2.draw(f.getKsztalt());
            }
        }
    }
}