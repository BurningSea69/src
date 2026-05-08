import javax.swing.*;
import java.awt.*;

public class InterfacciaGioco {

    // Etichette testo
    private JLabel punti;
    private JLabel proiettili;
    private JLabel tempo;

    // Elementi grafici
    private Pistola arma;
    private JLabel ricarica;
    private JLabel mirino;

    public InterfacciaGioco(JFrame frame) {

        // testi nell interfaccia
        punti = creaTesto(frame, "Punti: 0", 20, 20);
        proiettili = creaTesto(frame, "Proiettili: 7", 20, 50);
        tempo = creaTesto(frame, "Tempo: 20", 20, 80);

        // Pistola: si crea ogetto e si aggiunge al frame
        arma = new Pistola();
        frame.add(arma);

        // Icona ricarica: all inizio e false= nascosta poi quando serve diventa true
        ricarica = new JLabel(new ImageIcon(getClass().getResource("/img/ricarica.png")));
        ricarica.setBounds(300, 200, 200, 200);
        ricarica.setVisible(false);
        frame.add(ricarica);

        // Mirino: qua si ridimensiona l immagine e si aggiunge al frame
        ImageIcon iconaMirino = new ImageIcon(getClass().getResource("/img/mirino.png"));
        Image img = iconaMirino.getImage().getScaledInstance(50, 50, Image.SCALE_SMOOTH);

        mirino = new JLabel(new ImageIcon(img));
        mirino.setSize(50, 50);
        frame.add(mirino);
    }

    // Metodo per creare etichette testo
    private JLabel creaTesto(JFrame frame, String testo, int x, int y) {
        JLabel l = new JLabel(testo);
        l.setFont(new Font("Arial", Font.BOLD, 25));
        l.setBounds(x, y, 200, 30);
        l.setForeground(Color.BLACK);
        frame.add(l);
        return l;
    }

    // Getter per accesso dalla logica
    public JLabel getPunti() { return punti; }
    public JLabel getProiettili() { return proiettili; }
    public JLabel getTempo() { return tempo; }
    public Pistola getArma() { return arma; }
    public JLabel getRicarica() { return ricarica; }
    public JLabel getMirino() { return mirino; }
}