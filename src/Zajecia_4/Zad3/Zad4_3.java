package Zajecia_4.Zad3;

/*
3. Prosta animacja bez użycia wątków

Stwórz interfejs z obszarem rysowania (np. JPanel) i narysuj kilka prostych figur.
Po kliknięciu na figurę, zarejestruj czas od kliknięcia, a po kolejnym kliknięciu przesuń
figurę w nowe położenie z uwzględnieniem czasu, jaki upłynął od poprzedniego kliknięcia.
*/

import javax.swing.*;
import java.awt.*;

public class Zad4_3 extends JFrame {
    public Zad4_3() {
        setTitle("Zadanie 3: Prosta animacja bez użycia wątków");
        setSize(535, 450);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        AnimationPanel animationPanel = new AnimationPanel();
        MouseWorking mouse = new MouseWorking(animationPanel);
        animationPanel.addMouseListener(mouse);

        add(animationPanel, BorderLayout.CENTER);
    }
}