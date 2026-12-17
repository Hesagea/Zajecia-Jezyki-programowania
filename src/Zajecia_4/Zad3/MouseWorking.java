package Zajecia_4.Zad3;

import javax.swing.Timer;
import java.awt.Point;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.ArrayList;
import java.util.Random;

public class MouseWorking extends MouseAdapter {
    private final AnimationPanel panel;
    private final Random random = new Random(); // generator do losowania wolnego miejsca

    private Timer timerStoper;     // odlicza W GÓRĘ po 1. kliknięciu figury
    private Timer timerAnimacji;   // przesuwa figurę i odlicza W DÓŁ do zera po 2. kliknięciu
    private long czasStartuStopera = 0;

    // konstruktor przyjmujący panel rysowania
    public MouseWorking(AnimationPanel panel) {
        this.panel = panel;
    }

    @Override
    public void mousePressed(MouseEvent e) {
        // jeśli figura aktualnie jedzie na wylosowane miejsce, ignorujemy kliknięcia
        if (timerAnimacji != null && timerAnimacji.isRunning()) {
            return;
        }

        // sprawdza, czy kliknięto w którąkolwiek z 5 figur
        Figura kliknietaFigura = null;
        for (Figura f : panel.getFigury()) {
            if (f.czyZawiera(e.getPoint())) {
                kliknietaFigura = f;
                break;
            }
        }

        // jeśli kliknięto w puste tło (poza figurami), nic nie robimy
        if (kliknietaFigura == null) {
            return;
        }

        // sprawdza, czy to DRUGIE kliknięcie w tę samą (już zaznaczoną) figurę
        if (kliknietaFigura == panel.getWybranaFigura()) {
            Point wylosowaneMiejsce = wylosujWolneMiejsce();
            if (wylosowaneMiejsce != null) {
                uruchomRuchIOdliczanieDoZera(kliknietaFigura, wylosowaneMiejsce);
            }
        } else {
            // PIERWSZE kliknięcie w figurę (lub przełączenie na inną figurę)
            wybierzFigureIStartujStoper(kliknietaFigura);
        }
    }

    // zbiera wszystkie wolne pola z 9 dostępnych i losuje jedno z nich
    private Point wylosujWolneMiejsce() {
        ArrayList<Point> wolneMiejsca = new ArrayList<>();
        for (Point miejsce : panel.getMiejsca()) {
            if (panel.czyMiejsceWolne(miejsce)) {
                wolneMiejsca.add(miejsce);
            }
        }

        if (wolneMiejsca.isEmpty()) {
            return null;
        }
        return wolneMiejsca.get(random.nextInt(wolneMiejsca.size()));
    }

    private void wybierzFigureIStartujStoper(Figura f) {
        // zatrzymuje poprzedni stoper, jeśli użytkownik zmienił figurę na inną
        if (timerStoper != null) {
            timerStoper.stop();
        }

        panel.setWybranaFigura(f);
        panel.setTekstStoper("Czas po kliknięciu: 0.00 s");
        panel.setTekstOdliczanie("Czas ruchu do zera: 0.00 s");
        panel.setPodpowiedz("2. Kliknij PONOWNIE tę samą figurę, aby ruszyła w losowe miejsce!");

        czasStartuStopera = System.currentTimeMillis();

        // zegar odświeżający licznik W GÓRĘ co 20 ms
        timerStoper = new Timer(20, e -> {
            long mineloMs = System.currentTimeMillis() - czasStartuStopera;
            panel.setTekstStoper(String.format("Czas po kliknięciu: %.2f s", mineloMs / 1000.0));
            panel.repaint();
        });
        timerStoper.start();
        panel.repaint();
    }

    private void uruchomRuchIOdliczanieDoZera(Figura figura, Point cel) {
        // zatrzymuje stoper liczący w górę — ma finalny czas oczekiwania
        timerStoper.stop();
        long zmierzonyCzasMs = Math.max(100, System.currentTimeMillis() - czasStartuStopera);

        // ustawia niebieski licznik na dokładną wartość końcową
        panel.setTekstStoper(String.format("Czas po kliknięciu: %.2f s", zmierzonyCzasMs / 1000.0));
        panel.setPodpowiedz("Figura przesuwa się na wylosowane pole...");

        double startX = figura.getKsztalt().getCenterX();
        double startY = figura.getKsztalt().getCenterY();
        long startRuchu = System.currentTimeMillis();

        // zegar animacji: przesuwa figurę i odlicza czerwony licznik W DÓŁ do 0.00 s
        timerAnimacji = new Timer(16, e -> {
            long ileTrwaRuch = System.currentTimeMillis() - startRuchu;
            long pozostaloMs = Math.max(0, zmierzonyCzasMs - ileTrwaRuch);

            // aktualizacja prawego licznika (malejącego do zera)
            panel.setTekstOdliczanie(String.format("Czas ruchu do zera: %.2f s", pozostaloMs / 1000.0));

            double postep = (double) ileTrwaRuch / zmierzonyCzasMs;

            if (postep >= 1.0) {
                // koniec ruchu: ustawiamy dokładnie w wylosowanym polu i zerujemy licznik
                figura.ustawSrodek(cel.x, cel.y);
                panel.setTekstOdliczanie("Czas ruchu do zera: 0.00 s");
                panel.setWybranaFigura(null);
                panel.setPodpowiedz("Gotowe! Kliknij dowolną figurę.");
                timerAnimacji.stop();
            } else {
                // pozycja pośrednia figury
                double aktualnyX = startX + (cel.x - startX) * postep;
                double aktualnyY = startY + (cel.y - startY) * postep;
                figura.ustawSrodek(aktualnyX, aktualnyY);
            }

            panel.repaint();
        });
        timerAnimacji.start();
    }
}