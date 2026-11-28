package Zajecia_3;

import javax.swing.*;
import java.awt.*;
/*
Stwórz interfejs GUI z JFrame, który zawiera komponenty: JTextField, JButton i JPanel.
Użytkownik powinien móc wprowadzić nazwę koloru w JTextField, a po kliknięciu przycisku,
kolor tła JPanel powinien zmieniać się na podstawie wprowadzonej nazwy koloru (np. "czerwony",
"zielony", "niebieski"). Upewnij się, że interfejs reaguje na nieprawidłowe nazwy kolorów
i informuje użytkownika o błędzie.
*/
public class Zad3_1 extends JFrame{

    private JTextField colourplace;
    private JPanel panelBackground;

    public Zad3_1(){
        setTitle("Zadanie 1: Zamiana koloru");
        setSize(450, 350);
        // DISPOSE_ON_CLOSE zamyka TYLKO to okno, zostawie MainMenu otwarte
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        // PANEL ZAPYTANIA
        JPanel panelQuestion = new JPanel(new FlowLayout());
        JLabel ask = new JLabel("Wpisz kolor:");
        panelQuestion.add(ask);
        colourplace = new JTextField(15);
        JButton changeButton = new JButton("Zmień kolor");

        panelQuestion.add(ask);
        panelQuestion.add(colourplace);
        panelQuestion.add(changeButton);
        add(panelQuestion, BorderLayout.NORTH);

        // reakcja na kliknięcie przycisku
        changeButton.addActionListener(e -> backgroundColourChange());

        // dodatkowe - wciśnięcie klawisza ENTER w polu tekstowym też zadziała
        colourplace.addActionListener(e -> backgroundColourChange());

        // PANEL KOLORU TŁA
        panelBackground = new JPanel();
        panelBackground.setBackground(Color.lightGray); //kolor na start
        add(panelBackground, BorderLayout.CENTER);
    }

    private void backgroundColourChange(){
        // pobieranie tekstu, usuwanie zbednych spacji - trim, zamiana na małe litery - toLowerCase
        String colourText = colourplace.getText().trim().toLowerCase();

        switch ((colourText)){
            case "czerwony":
                panelBackground.setBackground(Color.red);
                break;
            case "niebieski":
                panelBackground.setBackground(Color.blue);
                break;
            case "zielony":
                panelBackground.setBackground(Color.green);
                break;
            case "żółty":
                panelBackground.setBackground(Color.yellow);
                break;
            case "pomarańczowy":
                panelBackground.setBackground(Color.orange);
                break;
            case "różowy":
                panelBackground.setBackground(Color.pink);
                break;
            case "biały":
                panelBackground.setBackground(Color.white);
                break;
            case "czarny":
                panelBackground.setBackground(Color.black);
                break;
            default:
                // jeśli wpisano coś innego, wyświetlamy komunikat o błędzie
                // JOptionPane.showMessageDialog( – wywołuje statyczną metodę wyświetlającą gotowe okienko komunikatu
                JOptionPane.showMessageDialog(
                        this, // wskazanie okna nadrzędnego nad któym pojawi się okno blądu
                        // treść komunikatu
                        "Nieznana nazwa koloru: \"" + colourText + "\".\nSpróbuj wpisać np.: czerwony, zielony, niebieski, żółty, czarny.",
                        "Błąd koloru", //tytuł komunikatu
                        JOptionPane.ERROR_MESSAGE // da ikonke blądu
                );
                break;
        }
    }

}
