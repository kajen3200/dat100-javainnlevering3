package no.hvl.dat100.oppgave1;

import no.hvl.dat100.common.TODO;

public abstract class Innlegg {

    // Oppgave 1a - deklarasjon av instansvariabler
	private int id;
    private String bruker;
    private String dato;
    private int likes;

	public Innlegg() {

	}

    // Oppgave 1b - konstruktør uten likes
	public Innlegg(int id, String bruker, String dato) {
        this.id = id;
        this.bruker = bruker;
        this.dato = dato;
        this.likes = 0;
	}

    // Oppgave 1b - konstruktør med likes
	public Innlegg(int id, String bruker, String dato, int likes) {
        this.id = id;
        this.bruker = bruker;
        this.dato = dato;
        this.likes = likes;
	}

    // Oppgave 1c - gettere og settere for bruker, data og id
	public String getBruker() {
		return bruker;
	}

	public void setBruker(String bruker) {
		this.bruker = bruker;
	}

	public String getDato() {
		return dato;
	}

	public void setDato(String dato) {
		this.dato = dato;
	}

	public int getId() {
		return id;
	}


    public int getLikes() {
		return likes;
	}

    // Oppgave 1d - doLike
	public void doLike () {
		this.likes++;
	}

    // Oppgave 1e - erLik
	public boolean erLik(Innlegg innlegg) {
		// returnerer true hvis og kun hvis innlegget har samme id som innlegget innlegg git med som parameter.
        boolean erLik = false;
        if (this.id == innlegg.getId()) {
            erLik = true;
        }
        return erLik;
	}
	
	@Override
	public String toString() {
        return id + "\n" + bruker + "\n" + dato + "\n" + likes + "\n";
	}
	
	// Metoden nedenfor er kun for valgfri oppgave 6
	public String toHTML() {
		
		throw new UnsupportedOperationException(TODO.method());
				
	}
}
