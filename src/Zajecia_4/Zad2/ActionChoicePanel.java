package Zajecia_4.Zad2;

import javax.swing.*;
import java.awt.*;

public class ActionChoicePanel extends JPanel {
    private final JToggleButton rysujBtn;
    private final JToggleButton zaznaczBtn;

    public ActionChoicePanel() {
        // ustawia przyciski od lewej strony, jak pasek narzędzi w Paincie
        setLayout(new FlowLayout(FlowLayout.LEFT));

        rysujBtn = new JToggleButton("Rysuj", true); // true = wciśnięty na start
        zaznaczBtn = new JToggleButton("Zaznacz");

        // usuwa przerywaną ramkę wokół tekstu po kliknięciu
        rysujBtn.setFocusPainted(false);
        zaznaczBtn.setFocusPainted(false);

        // pilnuje, żeby wciśnięty był zawsze tylko jeden przycisk naraz
        ButtonGroup grupa = new ButtonGroup();
        grupa.add(rysujBtn);
        grupa.add(zaznaczBtn);

        add(rysujBtn);
        add(zaznaczBtn);
    }

    public boolean isTrybZaznaczania() {
        return zaznaczBtn.isSelected();
    }
}