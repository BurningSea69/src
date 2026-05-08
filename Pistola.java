import javax.swing.*;

public class Pistola extends JLabel {

    // Immagini per le direzioni
    private ImageIcon gunCentro;
    private ImageIcon gunDestra;
    private ImageIcon gunSinistra;
    private ImageIcon sparo;

    public Pistola() {

        // Caricamento immagini
        gunCentro = new ImageIcon(getClass().getResource("/img/gun.png"));
        gunDestra = new ImageIcon(getClass().getResource("/img/gunDx.png"));
        gunSinistra = new ImageIcon(getClass().getResource("/img/gunSx.png"));
        sparo = new ImageIcon(getClass().getResource("/img/shot.png"));

        // Imposta immagine iniziale
        setIcon(gunCentro);

        // Posizione e dimensione
        setBounds(300, 430, 140, 160);
    }

    // Cambia immagine in base alla posizione del mouse
    public void aggiornaDirezione(int mouseX, int larghezzaSchermo) {

        int terzo = larghezzaSchermo / 3;

        if (mouseX < terzo) {
            setIcon(gunSinistra);   // quadrante sinistro
        } else if (mouseX < terzo * 2) {
            setIcon(gunCentro);     // quadrante centrale
        } else {
            setIcon(gunDestra);     // quadrante destro
        }
    }

    // Mostra animazione sparo quando clicchi
    public void spara() {
        setIcon(sparo);
    }
}
