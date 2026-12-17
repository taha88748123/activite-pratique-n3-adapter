package ma.enset.adapter;

import ma.enset.computer.TV;
import ma.enset.computer.VGA;

import java.nio.charset.StandardCharsets;

/**
 * Adaptateur de classe (par heritage) : herite de l'adaptee TV et implemente
 * l'interface cible VGA. Couplage fort avec la classe concrete TV.
 */
public class VGAHDMIAdapterH extends TV implements VGA {

    @Override
    public void print(String message) {
        System.out.println("........................... Adapter (heritage) .....................");
        byte[] data = message.getBytes(StandardCharsets.UTF_8);
        super.view(data);
        System.out.println("........................... Adapter (heritage) .....................");
    }
}
