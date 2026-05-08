import javax.swing.*;
import java.awt.event.*;

public class LogicaGioco {

    // Variabili di gioco
    private int punti = 0;
    private int colpi = 7;
    private int tempo = 20;
    private boolean inRicarica = false;

    private InterfacciaGioco ui;
    private Bersaglio bersaglio;

    public LogicaGioco(JFrame frame, InterfacciaGioco ui) {

        this.ui = ui;

        // Crea bersaglio
        bersaglio = new Bersaglio();
        bersaglio.setLocation(400, 300);
        frame.add(bersaglio);
        // Aggiorna ui
        frame.repaint();

        // Quando colpisci il bersaglio: ti assegna 10 punti
        bersaglio.aggiungiAscoltatore(e -> {
            if (!inRicarica) {
                punti=punti+10;
                aggiornaPunti();

                // Sposta il bersaglio in posizione casuale
                bersaglio.muoviCasualmente(700, 500);
            }
        });

        // Movimento mouse (mirino + direzione pistola)
        frame.addMouseMotionListener(new MouseMotionAdapter() {
            public void mouseMoved(MouseEvent e) {

                // Muove mirino 
                ui.getMirino().setLocation(e.getX() - 25, e.getY() - 25);

                // Aggiorna direzione pistola essendo che con il cambiamento della posizione del mouse cambia anche immagine
                ui.getArma().aggiornaDirezione(e.getX(), frame.getWidth());
            }
        });

        // Click mouse = sparo
        frame.addMouseListener(new MouseAdapter() {
            public void mousePressed(MouseEvent e) {
                spara();
            }
        });

        // Avvia timer di gioco
        avviaTimer();
    }

    // Gestione sparo
    private void spara() {

        // Se in ricarica non spara
        if (inRicarica) return;

        colpi--;
        aggiornaProiettili();

        // Cambia immagine pistola
        ui.getArma().spara();

        // Se finisci i colpi → ricarica
        if (colpi <= 0) {
            avviaRicarica();
        }
    }

    // RICARICA: timer di 1.5 secondi per ricaricare, e poi ritorneranno a 7
    private void avviaRicarica() {

        inRicarica = true;
        ui.getRicarica().setVisible(true);

        new Timer(1500, e -> {
            colpi = 7;
            inRicarica = false;
            aggiornaProiettili();
            ui.getRicarica().setVisible(false);
            ((Timer)e.getSource()).stop();
        }).start();
    }

    // TIMER: timer di 1 secondo per decrementare il tempo da 20 a 0 che finisce il gioco
    private void avviaTimer() {

        Timer t = new Timer(1000, null);

        t.addActionListener(e -> {
            tempo--;
            aggiornaTempo();

            if (tempo <= 0) {
                t.stop();
                System.exit(0);
            }
        });

        t.start();
    }

    // Aggiornamenti UI: si dovrannoa aggiornare cosi si vedra nell interfaccia
    private void aggiornaPunti() {
        ui.getPunti().setText("Punti: " + punti);
    }

    private void aggiornaProiettili() {
        ui.getProiettili().setText("Proiettili: " + colpi);
    }

    private void aggiornaTempo() {
        ui.getTempo().setText("Tempo: " + tempo);
    }
}