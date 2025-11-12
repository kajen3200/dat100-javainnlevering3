package no.hvl.dat100.oppgave3;

import no.hvl.dat100.common.TODO;
import no.hvl.dat100.oppgave1.*;
import no.hvl.dat100.oppgave2.Tekst;

public class Blogg {

	private Innlegg[] innleggtabell;
    private int nesteledig;

    private final int DEFAULT_LENGDE = 20;

	public Blogg() {
        this.innleggtabell = new Innlegg[DEFAULT_LENGDE];
    }

	public Blogg(int lengde) {
		this.innleggtabell = new Innlegg[lengde];
	}

	public int getAntall() {
        int antall = 0;
        for (Innlegg innlegg : innleggtabell) {
            if (innlegg != null) {
                antall++;
            }
        }
		return antall;
	}
	
	public Innlegg[] getSamling() {
		return innleggtabell;
	}
	
	public int finnInnlegg(Innlegg innlegg) {

        int funnet = -1;
        for (int i = 0; i < getAntall(); i++) {
            if (innleggtabell[i] != null && innleggtabell[i].erLik(innlegg)) {
                funnet = i;
                break;
            }
        }
        return funnet;
	}

	public boolean finnes(Innlegg innlegg) {
		/*
		returnerer true om der finnes et innlegg i samlingen
		med samme id som innlegget gitt ved parameteren innlegg.
		 */
        for (int i = 0; i < getAntall(); i++) {
            if (innleggtabell[i] != null && innleggtabell[i].erLik(innlegg)) {
                return true;
            }
        }
        return false;
	}

	public boolean ledigPlass() {
		/*
		returnerer true om der er ledig plass i samlingen og false ellers
		 */
        return getAntall() < innleggtabell.length;
	}
	
	public boolean leggTil(Innlegg innlegg) {
        /*
        Implementer en metode public boolean leggTil(Innlegg innlegg)
        som legger innlegg inn i tabellen.
        Dersom der ikke finnes et innlegg i tabellen med samme id som innlegg
        skal metoden legge til innlegget på neste ledige plass i tabellen.
        Ellers skal ikke metoden legge inn innlegg i tabellen.
        Metoden skal returnere true om innlegget blev lagt til og false ellers.
         */

        if (!finnes(innlegg) && ledigPlass()) {
            innleggtabell[nesteledig] = innlegg;
            nesteledig++;
            return true;
        } else {
            return false;
        }
	}
	
	public String toString() {
        String tekst = getAntall() + "\n";
        for (int i = 0; i < getAntall(); i++) {
            if (innleggtabell[i] != null) {
                tekst += innleggtabell[i].toString();
            }
        }
        return tekst;
	}

	// valgfrie oppgaver nedenfor
	
	public void utvid() {
        // Oppretter en ny tabell med dobbel størrelse
        Innlegg[] nyTabell = new Innlegg[innleggtabell.length * 2];

        // Kopierer innholdet fra den gamle tabellen til den nye tabellen
        for (int i = 0; i < innleggtabell.length; i++) {
            nyTabell[i] = innleggtabell[i];
        }

        // Oppdaterer referanser
        this.innleggtabell = nyTabell;
	}
	
	public boolean leggTilUtvid(Innlegg innlegg) {
        // Sjekker om innlegget finnes allerede
		if (!finnes(innlegg)) {
            // Sjekker om det er ledig plass, hvis ikke utvider tabellen
            if (!ledigPlass()) {
                utvid();
            }
            // Legger til innlegget
            innleggtabell[nesteledig] = innlegg;
            nesteledig++;
            return true;
        }

        // Innlegget finnes allerede
        return false;
	}
	
	public boolean slett(Innlegg innlegg) {
        // finner indeksen til innlegget som skal slettes
        int indeks = finnInnlegg(innlegg);

        if (indeks != -1) {
            // Flytter det siste innlegget til den slettede posisjonen
            innleggtabell[indeks] = innleggtabell[nesteledig - 1];
            innleggtabell[nesteledig - 1] = null; // Fjerner referansen til det siste innlegget
            nesteledig--;
            return true;
        }

        return false;
	}
	
	public int[] search(String keyword) {
		
		// Finner antall funnet
        int antall = 0;
        for (int i = 0; i < getAntall(); i++) {
            if (innleggtabell[i] != null && ((Tekst) innleggtabell[i]).getTekst().contains(keyword)) {
                antall++;
            }
        }

        // Lager array for id-er til funnet innlegg
        int[] funnet = new int[antall];
        int index = 0;
        for (int i = 0; i < getAntall(); i++) {
            if (innleggtabell[i] != null && ((Tekst) innleggtabell[i]).getTekst().contains(keyword)) {
                funnet[index] = innleggtabell[i].getId();
                index++;
            }
        }

        return funnet;
	}
}