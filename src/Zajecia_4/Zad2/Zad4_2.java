package Zajecia_4.Zad2;

import javax.swing.*;
import java.awt.*;
/*
2. Interaktywne rysowanie i przesuwanie

Opracuj interfejs z obszarem rysowania (np. JPanel). Pozwól użytkownikowi rysować
na obszarze poprzez przesuwanie myszy. Dodaj obsługę zdarzeń myszy, aby można było
zaznaczać obszar i przesuwać go w dowolnym kierunku za pomocą myszy.
 */
public class Zad4_2 extends JFrame {
    private ActionChoicePanel actionChoicePanel;

    public ActionChoicePanel getActionChoicePanel() {
        return actionChoicePanel;
    }

    public Zad4_2() {
        setTitle("Zadanie 2: Interaktywne rysowanie i przesuwanie");
        setSize(450, 400);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        // PANEL RYSOWANIA
        DrawingPanel drawingPanel = new DrawingPanel();
        MouseWorking mouse = new MouseWorking();
        drawingPanel.addMouseListener(mouse); // obsługuje mousePressed i mouseReleased
        drawingPanel.addMouseMotionListener(mouse); // obsługuje mouseDragged
        add(drawingPanel, BorderLayout.CENTER);

        // PANEL DECYZJI O RODZAJU AKCJI
        actionChoicePanel = new ActionChoicePanel();
        add(actionChoicePanel, BorderLayout.NORTH);
    }
}
