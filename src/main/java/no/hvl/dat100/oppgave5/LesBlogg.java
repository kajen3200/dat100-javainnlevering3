package no.hvl.dat100.oppgave5;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.Scanner;

import no.hvl.dat100.common.TODO;
import no.hvl.dat100.oppgave1.*;
import no.hvl.dat100.oppgave2.*;
import no.hvl.dat100.oppgave3.*;

import javax.swing.JOptionPane;

public class LesBlogg {

	private static String TEKST = "TEKST";
	private static String BILDE = "BILDE";

	public static Blogg les(String mappe, String filnavn) {

		// Les fra fil, og opprett Blogg
        Blogg blogg = null;
        try (BufferedReader reader = new BufferedReader(new FileReader(mappe + "/" + filnavn))) {
            String line = reader.readLine();
            int antallInnlegg = Integer.parseInt(line);
            blogg = new Blogg(antallInnlegg);
            for (int i = 0; i < antallInnlegg; i++) {
                String typeInnlegg = reader.readLine();
                if (typeInnlegg.equals(TEKST)) {
                    int id = Integer.parseInt(reader.readLine());
                    String bruker = reader.readLine();
                    String dato = reader.readLine();
                    int likes = Integer.parseInt(reader.readLine());
                    String tekst = reader.readLine();
                    Tekst innlegg = new Tekst(id, bruker, dato, likes, tekst);
                    blogg.leggTil(innlegg);
                } else if (typeInnlegg.equals(BILDE)) {
                    int id = Integer.parseInt(reader.readLine());
                    String bruker = reader.readLine();
                    String dato = reader.readLine();
                    int likes = Integer.parseInt(reader.readLine());
                    String tekst = reader.readLine();
                    String url = reader.readLine();
                    Bilde innlegg = new Bilde(id, bruker, dato, likes, tekst, url);
                    blogg.leggTil(innlegg);
                }
            }
        } catch (IOException e) {
            return null;
        }
        return blogg;
	}
}
