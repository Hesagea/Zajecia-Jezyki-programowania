package Zajecia_4;

import Zajecia_4.Zad1.Zad4_1;
import Zajecia_4.Zad2.Zad4_2;
import Zajecia_4.Zad3.Zad4_3;

import javax.swing.*;
import java.awt.*;

public class MainMenu4 extends JFrame {
    public MainMenu4(){
        setTitle("Lista Zadań - Java Swing");
        setSize(400,500);
        // EXIT_ON_CLOSE oznacza, że zamknięcie tego okna kończy cały program
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null); // wyśrodkowanie okna na ekranie

        JPanel panel = new JPanel();
        // setLayout to zarządca układu
        //GridLayout - tworzy siatkę równych komówek (wiersze, kolumny, odstępy poziomo, odstepy pionowo)
        panel.setLayout(new GridLayout(6, 1,10,10)); // można też ten gridLayout wkleich do definicji panel i daćw nawias przy new JPanel(TUTAJ)
        //setBorder tworzy margines z każdej strony
        panel.setBorder((BorderFactory.createEmptyBorder(20,20,20,20)));

        JButton zad1 = new JButton("Zadanie 1: Obsługa zdarzeń myszy i klawiatury");
        zad1.addActionListener(e ->{
            new Zad4_1().setVisible(true);
        });
        panel.add(zad1);

        JButton zad2 = new JButton("Zadanie 2: Interaktywne rysowanie i przesuwanie");
        zad2.addActionListener(e ->{
            new Zad4_2().setVisible(true);
        });
        panel.add(zad2);

        JButton zad3 = new JButton("Zadanie 3: Prosta animacja bez użycia wątków");
        zad3.addActionListener(e ->{
            new Zad4_3().setVisible(true);
        });
        panel.add(zad3);


        String[] nazwyZadan = {
                "Zadanie 4: Interaktywne rysowanie z użyciem klawiatury",
                "Zadanie 5: Obsługa rzadkich zdarzeń myszy",
                "Zadanie 6: Interaktywne rysowanie z użyciem rzadkich zdarzeń klawiatury",
        };

        for (String nazwa : nazwyZadan) {
            JButton btn = new JButton(nazwa);
            btn.setEnabled(false); // Przycisk wyszarzony, dopóki nie napiszemy klasy
            panel.add(btn);
        }

        add(panel);
    }
}
