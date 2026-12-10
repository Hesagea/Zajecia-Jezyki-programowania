package Zajecia_4;

import javax.swing.SwingUtilities;

public class Main4 {
    public static void main(String[] args) {
        zad33();;
    }

    public static void zad33(){
        //potrzebne polecenie by się aplikacja nie zacinała
        SwingUtilities.invokeLater(() -> {
            new MainMenu4().setVisible(true); // setVisible jest po to bo domyślnie obiekt tworzy się niewidoczny
        });
    }
}
