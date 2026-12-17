package ma.enset.computer;

import java.nio.charset.StandardCharsets;

/**
 * Peripherique hybride compatible VGA et HDMI.
 */
public class SuperVP implements VGA, HDMI {

    @Override
    public void view(byte[] data) {
        String message = new String(data, StandardCharsets.UTF_8);
        System.out.println("******************* Super VP HDMI ******************************");
        System.out.println(message);
        System.out.println("********************** Super VP HDMI ***************************");
    }

    @Override
    public void print(String message) {
        System.out.println("******************* Super VP VGA ******************************");
        System.out.println(message);
        System.out.println("********************** Super VP VGA ***************************");
    }
}
