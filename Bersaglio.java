import javax.swing.*;
import java.awt.event.*;
import java.util.ArrayList;

public class Bersaglio extends JLabel {

    // Lista di listener per notificare il colpo
    private ArrayList<ActionListener> ascoltatori = new ArrayList<>();

    public Bersaglio() {

        // Carica immagine bersaglio
        ImageIcon icona = new ImageIcon(getClass().getResource("/img/bersaglio.png"));
        setIcon(icona);

        // Posizione e dimensione
        setBounds(400, 300, 100, 100);

        // Click sul bersaglio
        addMouseListener(new MouseAdapter() {
            public void mousePressed(MouseEvent e) {
                notificaColpo();
            }
        });
    }

    // Sposta il bersaglio in posizione casuale
    public void muoviCasualmente(int maxW, int maxH) {
        int x = (int)(Math.random() * (maxW - getWidth()));
        int y = (int)(Math.random() * (maxH - getHeight()));
        setLocation(x, y);
    }

    // Aggiunge un listener per notificare il colpo sul bersaglio
    public void aggiungiAscoltatore(ActionListener l) {
        ascoltatori.add(l);
    }

    // Notifica tutti i listener quando viene colpito
    private void notificaColpo() {
        ActionEvent e = new ActionEvent(this, ActionEvent.ACTION_PERFORMED, "colpito");
        for (ActionListener l : ascoltatori) {
            l.actionPerformed(e);
        }
    }
}