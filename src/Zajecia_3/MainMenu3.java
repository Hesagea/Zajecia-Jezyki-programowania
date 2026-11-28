package Zajecia_3;

import javax.swing.*;
import java.awt.*;

public class MainMenu3 extends JFrame {
    public MainMenu3(){
        setTitle("Lista Zadań - Java Swing");
        setSize(400,500);
        // EXIT_ON_CLOSE oznacza, że zamknięcie tego okna kończy cały program
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null); // wyśrodkowanie okna na ekranie

        JPanel panel = new JPanel();
        // setLayout to zarządca układu
        //GridLayout - tworzy siatkę równych komówek (wiersze, kolumny, odstępy poziomo, odstepy pionowo)
        panel.setLayout(new GridLayout(8, 1,10,10)); // można też ten gridLayout wkleich do definicji panel i daćw nawias przy new JPanel(TUTAJ)
        //setBorder tworzy margines z każdej strony
        panel.setBorder((BorderFactory.createEmptyBorder(20,20,20,20)));

        JButton zad1 = new JButton("Zadanie 1: Zamiania koloru tła");
        zad1.addActionListener(e ->{
            new Zad3_1().setVisible(true);
        });
        panel.add(zad1);

        JButton zad2 = new JButton("Zadanie 2: Notatnik");
        zad2.addActionListener(e ->{
            new Zad3_2().setVisible(true);
        });
        panel.add(zad2);

        String[] nazwyZadan = {
                "Zadanie 3: Lista zakupów",
                "Zadanie 4: Konwerter jednostek",
                "Zadanie 5: Quiz wiedzy ogólnej",
                "Zadanie 6: Kalkulator BMI",
                "Zadanie 7: Szyfrowanie (Cezar / ROT13)",
                "Zadanie 8 i 9: Prosty edytor tekstu"
        };

        for (String nazwa : nazwyZadan) {
            JButton btn = new JButton(nazwa);
            btn.setEnabled(false); // Przycisk wyszarzony, dopóki nie napiszemy klasy
            panel.add(btn);
        }

        add(panel);
    }
}
