import javax.swing.*;
import java.awt.*;

public class GiocoPoligono extends JFrame {

    public GiocoPoligono() {

        // Titolo finestra
        setTitle("Poligono di tiro");

        // Dimensioni finestra
        setSize(800, 600);

        // Chiude il programma alla X
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // Layout manuale (posizionamento con setBounds)
        setLayout(null);

        // Centra la finestra
        setLocationRelativeTo(null);

        // Blocca ridimensionamento
        setResizable(false);

        // Nasconde il cursore (useremo il mirino)
        setCursor(getToolkit().createCustomCursor(
                new ImageIcon(new byte[0]).getImage(),
                new Point(0, 0),
                "invisibile"
        ));

        // Crea interfaccia grafica
        InterfacciaGioco ui = new InterfacciaGioco(this);

        // Avvia la logica del gioco
        new LogicaGioco(this, ui);

        // Mostra finestra
        setVisible(true);
    }

    public static void main(String[] args) {
        new GiocoPoligono();
    }
}

