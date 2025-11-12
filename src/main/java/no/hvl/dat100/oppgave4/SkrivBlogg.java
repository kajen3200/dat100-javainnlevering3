package no.hvl.dat100.oppgave4;

import java.io.FileNotFoundException;
import java.io.PrintWriter;

import no.hvl.dat100.common.TODO;
import no.hvl.dat100.oppgave1.Innlegg;
import no.hvl.dat100.oppgave3.*;

public class SkrivBlogg {

	public static boolean skriv(Blogg samling, String mappe, String filnavn) {

		// Skriv til mappe og filnavn
        try (PrintWriter writer = new PrintWriter(mappe + "/" + filnavn)) {
            writer.println(samling.getAntall());
            for (Innlegg innlegg : samling.getSamling()) {
                if (innlegg != null) {
                    writer.println(innlegg.toString());
                }
            }
        } catch (FileNotFoundException e) {
            // skriving feilet
            return false;
        }

        // returner true om skrivingen gikk bra
        return true;
	}
}
