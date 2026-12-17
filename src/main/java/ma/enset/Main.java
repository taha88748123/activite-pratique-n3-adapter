package ma.enset;

import ma.enset.adapter.VGAHDMIAdapter;
import ma.enset.adapter.VGAHDMIAdapterH;
import ma.enset.computer.Ecran;
import ma.enset.computer.SuperVP;
import ma.enset.computer.TV;
import ma.enset.computer.UniteCentrale;
import ma.enset.computer.VideoProjecteur;

public class Main {

    public static void main(String[] args) {
        UniteCentrale uc = new UniteCentrale();

        // 1. Ecran VGA natif
        uc.setVga(new Ecran());
        uc.print("Bonjour");

        // 2. Videoprojecteur VGA natif
        uc.setVga(new VideoProjecteur());
        uc.print("Bonjour");

        // 3. TV HDMI via l'adaptateur par composition
        VGAHDMIAdapter adapter = new VGAHDMIAdapter();
        adapter.setHdmi(new TV());
        uc.setVga(adapter);
        uc.print("Bonjour");

        // 4. SuperVP hybride en VGA direct
        uc.setVga(new SuperVP());
        uc.print("Bonjour");

        // 5. Le meme adaptateur peut recevoir un autre peripherique HDMI
        adapter.setHdmi(new SuperVP());
        uc.setVga(adapter);
        uc.print("SuperVP via adaptateur");

        // 6. Adaptateur par heritage
        VGAHDMIAdapterH adapterH = new VGAHDMIAdapterH();
        uc.setVga(adapterH);
        uc.print("Test adaptateur par heritage");
    }
}
