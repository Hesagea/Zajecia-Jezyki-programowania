package Zajecia_4.Zad1;

import javax.swing.SwingUtilities;
import java.awt.Component;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;

public class KeyboardWorking extends KeyAdapter{
    public void keyPressed(KeyEvent e){
        if(e.getKeyCode() == KeyEvent.VK_ENTER) {
            // e.getSource() pobiera z obiektu w którym jest deklarowana
            //i zamienia z Object na graficzny rodzja obiektu Component
            Component pressedPanel = (Component) e.getSource();
            // ta klasa nie ma bezpośredniego dostępu więc trzba się tam wkrażć
            Zad4_1 window = (Zad4_1) SwingUtilities.getWindowAncestor((pressedPanel));
            window.getCoordinates().setText("");
        }
    }
}
