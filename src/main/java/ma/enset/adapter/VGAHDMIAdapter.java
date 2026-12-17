package ma.enset.adapter;

import ma.enset.computer.HDMI;
import ma.enset.computer.VGA;

import java.nio.charset.StandardCharsets;

/**
 * Adaptateur d'objet (par composition) : implemente l'interface cible VGA et
 * delegue a un objet HDMI en convertissant String -> byte[].
 * Il peut adapter n'importe quelle implementation de HDMI (TV, SuperVP, ...).
 */
public class VGAHDMIAdapter implements VGA {

    private HDMI hdmi;

    public VGAHDMIAdapter() {
    }

    public VGAHDMIAdapter(HDMI hdmi) {
        setHdmi(hdmi);
    }

    public void setHdmi(HDMI hdmi) {
        if (hdmi == null) {
            throw new IllegalArgumentException("Le peripherique HDMI ne peut pas etre nul");
        }
        this.hdmi = hdmi;
    }

    @Override
    public void print(String message) {
        if (hdmi == null) {
            throw new IllegalStateException("Aucun peripherique HDMI branche sur l'adaptateur");
        }
        System.out.println("........................... Adapter .....................");
        byte[] data = message.getBytes(StandardCharsets.UTF_8);
        hdmi.view(data);
        System.out.println("........................... Adapter .....................");
    }
}
