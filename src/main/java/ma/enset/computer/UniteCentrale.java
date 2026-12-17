package ma.enset.computer;

/**
 * Client : il ne connait que l'interface VGA (couplage faible, DIP).
 */
public class UniteCentrale {

    private VGA vga;

    public void print(String message) {
        if (vga == null) {
            throw new IllegalStateException("Aucun peripherique VGA branche");
        }
        System.out.println("*************************************");
        vga.print(message);
        System.out.println("*************************************");
    }

    public void setVga(VGA vga) {
        this.vga = vga;
    }
}
