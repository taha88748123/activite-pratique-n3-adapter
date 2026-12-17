package ma.enset;

import ma.enset.adapter.VGAHDMIAdapter;
import ma.enset.adapter.VGAHDMIAdapterH;
import ma.enset.computer.HDMI;
import ma.enset.computer.SuperVP;
import ma.enset.computer.TV;
import ma.enset.computer.UniteCentrale;
import ma.enset.computer.VGA;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

class AdapterTest {

    private PrintStream originalOut;
    private ByteArrayOutputStream capture;

    @BeforeEach
    void captureConsole() {
        originalOut = System.out;
        capture = new ByteArrayOutputStream();
        System.setOut(new PrintStream(capture, true, StandardCharsets.UTF_8));
    }

    @AfterEach
    void restoreConsole() {
        System.setOut(originalOut);
    }

    private String sortie() {
        return capture.toString(StandardCharsets.UTF_8);
    }

    @Test
    void adaptateurParCompositionAdapteUneTV() {
        VGAHDMIAdapter adapter = new VGAHDMIAdapter();
        adapter.setHdmi(new TV());

        UniteCentrale uc = new UniteCentrale();
        uc.setVga(adapter);
        uc.print("Bonjour");

        String out = sortie();
        assertTrue(out.contains("Adapter"));
        assertTrue(out.contains("TV"));
        assertTrue(out.contains("Bonjour"));
    }

    @Test
    void adaptateurParCompositionEstPolymorpheSurHDMI() {
        VGAHDMIAdapter adapter = new VGAHDMIAdapter(new SuperVP());
        VGA vga = adapter;
        vga.print("Message");

        String out = sortie();
        assertTrue(out.contains("Super VP HDMI"));
        assertTrue(out.contains("Message"));
    }

    @Test
    void adaptateurParHeritageAdapteTV() {
        VGAHDMIAdapterH adapter = new VGAHDMIAdapterH();
        assertTrue(adapter instanceof TV);
        assertTrue(adapter instanceof VGA);

        adapter.print("Heritage");
        String out = sortie();
        assertTrue(out.contains("TV"));
        assertTrue(out.contains("Heritage"));
    }

    @Test
    void conversionStringVersBytesSansAlteration() {
        ByteArrayOutputStream recu = new ByteArrayOutputStream();
        HDMI espion = data -> recu.write(data, 0, data.length);
        VGAHDMIAdapter adapter = new VGAHDMIAdapter(espion);
        adapter.print("Accents é à ç");

        assertEquals("Accents é à ç", recu.toString(StandardCharsets.UTF_8));
    }

    @Test
    void erreursDeConfiguration() {
        assertThrows(IllegalArgumentException.class, () -> new VGAHDMIAdapter(null));
        VGAHDMIAdapter adapter = new VGAHDMIAdapter();
        assertThrows(IllegalStateException.class, () -> adapter.print("x"));
        UniteCentrale uc = new UniteCentrale();
        assertThrows(IllegalStateException.class, () -> uc.print("x"));
    }

    @Test
    void leClientNeDependQueDeVGA() {
        UniteCentrale uc = new UniteCentrale();
        uc.setVga(new VGAHDMIAdapter(new TV()));
        uc.print("Via interface");
        assertTrue(sortie().contains("Via interface"));
    }
}
