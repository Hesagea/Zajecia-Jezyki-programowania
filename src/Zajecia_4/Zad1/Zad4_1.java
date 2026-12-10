package Zajecia_4.Zad1;

import javax.swing.*;
import java.awt.*;

/*
1. Obsługa zdarzeń myszy i klawiatury
Stwórz interfejs Swing z obszarem rysowania (np. JPanel) i polem tekstowym.
Po kliknięciu myszą w obszar rysowania, wyświetl współrzędne kliknięcia w polu tekstowym.
Dodaj obsługę zdarzeń klawiatury, tak aby po wciśnięciu klawisza "Enter" tekst w polu
tekstowym został wyczyszczony.
*/
public class Zad4_1 extends JFrame {
    private JTextField coordinates;

    public JTextField getCoordinates(){
        return  coordinates;
    }

    public void setCoordinates(JTextField test){
        this.coordinates = test;
    }

    public Zad4_1(){
        setTitle("Zadanie 1: Obsługa zdarzeń myszy i klawiatury");
        setSize(450, 400);
        // DISPOSE_ON_CLOSE zamyka TYLKO to okno, zostawie MainMenu otwarte
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        // PANEL TEKST WSPÓŁRZĘDNYCH
        JPanel tekst = new JPanel(new GridLayout(2,1));
        JLabel coordinatesText = new JLabel("Współrzędne:");
        setCoordinates(new JTextField());
        getCoordinates().setEditable(false);

        tekst.setBorder((BorderFactory.createEmptyBorder(5,5,5,5)));
        tekst.add(coordinatesText);
        tekst.add(coordinates);

        // PANEL RYSOWANIA
        JPanel drawing = new JPanel();
        drawing.setBackground(Color.WHITE);
        drawing.setBorder(BorderFactory.createLineBorder(Color.GRAY, 1));

        drawing.addMouseListener(new MouseWorking());

        KeyboardWorking key = new KeyboardWorking();
        getCoordinates().addKeyListener(key);

        add(tekst, BorderLayout.SOUTH);
        add(drawing, BorderLayout.CENTER);
    }
}
