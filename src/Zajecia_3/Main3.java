package Zajecia_3;

import javax.swing.SwingUtilities;

public class Main3 {
    public static void main(String[] args) {
        zad33();;
    }

    public static void zad33(){
        //potrzebne polecenie by się aplikacja nie zacinała
        SwingUtilities.invokeLater(() -> {
            new MainMenu3().setVisible(true); // setVisible jest po to bo domyślnie obiekt tworzy się niewidoczny
        });
    }
}
