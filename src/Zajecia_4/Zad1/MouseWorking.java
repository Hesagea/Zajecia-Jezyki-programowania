package Zajecia_4.Zad1;

import javax.swing.*;
import java.awt.Component;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

public class MouseWorking extends MouseAdapter {
    @Override // dziedziczy po klasie MouseAdapter ze Swinga
    public void mousePressed(MouseEvent e){
        // e.getSource() pobiera z obiektu w którym jest deklarowana
        //i zamienia z Object na graficzny rodzja obiektu Component
        Component pressedPanel = (Component) e.getSource();
        // ta klasa nie ma bezpośredniego dostępu więc trzba się tam wkrażć
        Zad4_1 window = (Zad4_1) SwingUtilities.getWindowAncestor((pressedPanel));
        window.getCoordinates().setText("X: " + e.getX() + ", Y: " + e.getY());

    }
}
