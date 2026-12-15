package Zajecia_4.Zad2;

import javax.swing.SwingUtilities;
import java.awt.Point;
import java.awt.Rectangle;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.ArrayList;

public class MouseWorking extends MouseAdapter {
    private int startX, startY;
    private int ostatniX, ostatniY;
    private boolean przesuwanie = false; // czy ma tworzyć nowe zaznaczenie czy nie (bo już jest)
    private ArrayList<Point> zaznaczonePunkty = new ArrayList<>();

    @Override
    public void mousePressed(MouseEvent e) {
        DrawingPanel panel = (DrawingPanel) e.getSource();
        Zad4_2 okno = (Zad4_2) SwingUtilities.getWindowAncestor(panel);

        if (!okno.getActionChoicePanel().isTrybZaznaczania()) {
            // ukrywa stare zaznaczenie i zaczynamy nową kreskę
            panel.setZaznaczenie(null);
            ArrayList<Point> nowaKreska = new ArrayList<>();
            nowaKreska.add(e.getPoint());
            panel.getKreski().add(nowaKreska);
        } else {
            // TRYB ZAZNACZANIA I PRZESUWANIA
            Rectangle obecne = panel.getZaznaczenie();
            // obecne.contains(e.getPoint()) - czy kursor jest wewnątrz prostokąta podczas kliknięcia
            if (obecne != null && obecne.contains(e.getPoint())) {
                przesuwanie = true;
                ostatniX = e.getX();
                ostatniY = e.getY();
                zaznaczonePunkty.clear();

                // nowa lista, do której trafią kreski pocięte na osobne fragmenty (wewnętrzne i zewnętrzne)
                ArrayList<ArrayList<Point>> podzieloneKreski = new ArrayList<>();

                for (ArrayList<Point> kreska : panel.getKreski()) {
                    // jeśli jakaś kreska jest pusta (ma 0 punktów), przeskakuje do następnej
                    if (kreska.isEmpty()) continue;

                    // zaczyna zbierać pierwszy ciągły fragment danej kreski
                    ArrayList<Point> aktualnyFragment = new ArrayList<>();
                    // sprawdza, czy pierwszy punkt kreski leży w środku czy na zewnątrz prostokąta
                    boolean poprzedniWSrodku = obecne.contains(kreska.get(0));

                    for (Point p : kreska) {
                        boolean terazWSrodku = obecne.contains(p);

                        // jeśli kreska przekroczyła granicę prostokąta (weszła do środka lub wyszła na zewnątrz),
                        // zamyka dotychczasowy fragment i otwieramy nową, niezależną listę punktów (odcięcie!)
                        if (terazWSrodku != poprzedniWSrodku) {
                            podzieloneKreski.add(aktualnyFragment);
                            aktualnyFragment = new ArrayList<>();
                            poprzedniWSrodku = terazWSrodku;
                        }

                        aktualnyFragment.add(p);

                        // jeśli punkt jest wewnątrz zaznaczenia, zapamiętujemy go do przesuwania
                        if (terazWSrodku) {
                            zaznaczonePunkty.add(p);
                        }
                    }

                    // zapisuje ostatni fragment aktualnie sprawdzanej kreski
                    if (!aktualnyFragment.isEmpty()) {
                        podzieloneKreski.add(aktualnyFragment);
                    }
                }

                // podmienia starych kresek na nową listę z odciętymi fragmentami
                panel.getKreski().clear();
                panel.getKreski().addAll(podzieloneKreski);

            } else {
                // kiedy kliknie poza prostokąt a jest stworzony prostokąt
                przesuwanie = false;
                startX = e.getX();
                startY = e.getY();
                panel.setZaznaczenie(new Rectangle(startX, startY, 0, 0));
            }
        }
        panel.repaint();
    }

    @Override
    public void mouseDragged(MouseEvent e) {
        DrawingPanel panel = (DrawingPanel) e.getSource();
        Zad4_2 okno = (Zad4_2) SwingUtilities.getWindowAncestor(panel);

        if (!okno.getActionChoicePanel().isTrybZaznaczania()) {
            // dopisuje kolejne punkty do ostatniej kreski
            ArrayList<ArrayList<Point>> kreski = panel.getKreski();
            if (!kreski.isEmpty()) {
                kreski.get(kreski.size() - 1).add(e.getPoint());
            }
        } else if (przesuwanie) {
            // przesuwa prostokąt oraz złapane w nim punkty o wektor (dx, dy)
            int dx = e.getX() - ostatniX;
            int dy = e.getY() - ostatniY;
            // wbudowana metoda klasy Rectangle, która przesuwa ramkę zaznaczenia o wyliczone dx i dy
            panel.getZaznaczenie().translate(dx, dy);
            for (Point p : zaznaczonePunkty) {
                p.translate(dx, dy);
            }
            ostatniX = e.getX();
            ostatniY = e.getY();
        } else {
            // rozciąga prostokąt zaznaczenia w dowolnym kierunku
            int x = Math.min(startX, e.getX());
            int y = Math.min(startY, e.getY());
            int szer = Math.abs(e.getX() - startX);
            int wys = Math.abs(e.getY() - startY);
            panel.setZaznaczenie(new Rectangle(x, y, szer, wys));
        }
        panel.repaint();
    }
}