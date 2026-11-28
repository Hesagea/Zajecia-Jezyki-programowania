package Zajecia_3;

import javax.swing.*;
import java.awt.*;
import java.io.*;

/*
Stwórz prostą aplikację notatnika, która umożliwia użytkownikowi pisanie i edycję tekstu.
Zaimplementuj menu z opcjami takimi jak "Nowy", "Otwórz", "Zapisz" i "Zamknij".
Użyj JTextArea do wprowadzania i wyświetlania tekstu. Zadanie polega na obsłudze operacji
na plikach i prostym interfejsie notatnika.
*/
public class Zad3_2 extends JFrame{

    private JTextArea obszarTekstu;

    public Zad3_2(){
        setTitle("Zadanie 2: Notatkik");
        setSize(600,400);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        obszarTekstu = new JTextArea();
        obszarTekstu.setFont(new Font("Monospaced", Font.PLAIN, 14));
        obszarTekstu.setLineWrap(true);
        obszarTekstu.setWrapStyleWord(true);
        // JScrollPane zawija tekst przy brzegu jak się kończy miejsce
        add(new JScrollPane(obszarTekstu), BorderLayout.CENTER);

        JMenuBar pasekMenu = new JMenuBar();
        JMenu plikMenu = new JMenu("Plik");

        JMenuItem nowy = new JMenuItem("Nowy");
        JMenuItem otworz = new JMenuItem("Otwórz");
        JMenuItem zapisz = new JMenuItem("Zapisz");
        JMenuItem zamknij = new JMenuItem("Zamknij");

        nowy.addActionListener(e -> newFile());
        otworz.addActionListener(e -> openFile());
        zapisz.addActionListener(e -> saveFile());
        zamknij.addActionListener(e -> close());

        plikMenu.add(nowy);
        plikMenu.add(otworz);
        plikMenu.add(zapisz);
        plikMenu.add(zamknij);

        pasekMenu.add(plikMenu);
        setJMenuBar(pasekMenu);

    }

    public void newFile(){
        obszarTekstu.setText("");
    }

    private void openFile() {
        JFileChooser wybieracz = new JFileChooser();
        int wybor = wybieracz.showOpenDialog(this);

        if (wybor == JFileChooser.APPROVE_OPTION) {
            File plik = wybieracz.getSelectedFile();

            try (BufferedReader czytnik = new BufferedReader(new FileReader(plik))) {
                StringBuilder calyTekst = new StringBuilder();
                String linia;

                while ((linia = czytnik.readLine()) != null) {
                    calyTekst.append(linia).append("\n");
                }

                obszarTekstu.setText(calyTekst.toString());
            } catch (IOException ex) {
                JOptionPane.showMessageDialog(
                        this,
                        "Nie udało się otworzyć pliku: " + ex.getMessage(),
                        "Błąd",
                        JOptionPane.ERROR_MESSAGE
                );
            }
        }
    }

    private void saveFile() {
        JFileChooser wybieracz = new JFileChooser();
        int wybor = wybieracz.showSaveDialog(this);

        if (wybor == JFileChooser.APPROVE_OPTION) {
            File plik = wybieracz.getSelectedFile();

            try (FileWriter pisarz = new FileWriter(plik)) {
                pisarz.write(obszarTekstu.getText());
            } catch (IOException ex) {
                JOptionPane.showMessageDialog(
                        this,
                        "Nie udało się zapisać pliku: " + ex.getMessage(),
                        "Błąd",
                        JOptionPane.ERROR_MESSAGE
                );
            }
        }
    }

    public void close(){
        dispose();
    }
}
