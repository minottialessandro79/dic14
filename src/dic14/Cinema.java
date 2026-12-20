package dic14;

import java.util.ArrayList;
import java.util.Scanner;

public class Cinema {
	private int spettatori;
	private int spettatoriEsclusi;
	private int ultimoBiglietto = 0;
	private int capienza;
	
	private ArrayList<Integer> postiDestra = new ArrayList<>();
	private ArrayList<Integer> postiSinistra = new ArrayList<>();
	private ArrayList<Integer> postiCentrali = new ArrayList<>();
	
	Scanner input = new Scanner(System.in);
	
	public Cinema(int capienza) {

	    if (capienza <= 0 || capienza % 3 != 0) {
	        System.out.println("Capienza non valida.");
	        this.capienza = 300;
	    }
	    else {
	        this.capienza = capienza;
	    }
	}
	
	public void setSpettatori(int numero) {

	    int postiLiberi = capienza - ultimoBiglietto;

	    if (numero <= 0) {
	        System.out.println("Numero di biglietti non valido.");
	    }
	    else if (numero > postiLiberi) {
	        System.out.println("Posti disponibili: " + postiLiberi);
	        System.out.println("Impossibile effettuare la vendita.");
	    }
	    else {
	        spettatori += numero;
	        setAssegnaPosti(numero);
	    }
	}
	public int getSpettatori() { 
		return spettatori;
	}
	
	private void aggiungiPostoSinistra(int numero) {
	    postiSinistra.add(numero);
	}

	private void aggiungiPostoCentrale(int numero) {
	    postiCentrali.add(numero);
	}

	private void aggiungiPostoDestra(int numero) {
	    postiDestra.add(numero);
	}
	
	public void setAssegnaPosti(int numero) {

	    for (int i = 1; i <= numero; i++) {

	        ultimoBiglietto++;

	        if (ultimoBiglietto % 3 == 2) {
	            aggiungiPostoSinistra(ultimoBiglietto);
	        }
	        else if (ultimoBiglietto % 3 == 1) {
	            aggiungiPostoCentrale(ultimoBiglietto);
	        }
	        else {
	            aggiungiPostoDestra(ultimoBiglietto);
	        }
	    }
	}
	
	public int getAssegnaPostiDestra() {
		return postiDestra.size();
	}
	
	public int getAssegnaPostiSinistra() {
		return postiSinistra.size();
	}
	
	public int getAssegnaPostiCentrali() {
		return postiCentrali.size();
	}
	
	public void setUltimoBiglietto(int ultimoBiglietto) {
		this.ultimoBiglietto = ultimoBiglietto;
	}
	
	public int getUltimoBiglietto() {
		return ultimoBiglietto;
	}
	
	public void setSpettatoriEsclusi(int spettatoriEsclusi) {
		this.spettatoriEsclusi = spettatoriEsclusi;
	}
	
	public int getSpettatoriEsclusi() {
		return spettatoriEsclusi;
	}
	
	private ArrayList<Integer> getPostiSinistra() {
	    return postiSinistra;
	}

	private ArrayList<Integer> getPostiCentrali() {
	    return postiCentrali;
	}

	private ArrayList<Integer> getPostiDestra() {
	    return postiDestra;
	}
	
	public void stampaPosti() { //devo usare i getter e stampare con il ciclo usato in gestioneNomi del 7 Dicembre

	    System.out.println("POSTI ASSEGNATI");

	    System.out.print("Zona sinistra: ");
	    for (int biglietto : getPostiSinistra()) {
	        System.out.print(biglietto + " ");
	    }

	    System.out.println();

	    System.out.print("Zona centrale: ");
	    for (int biglietto : getPostiCentrali()) {
	        System.out.print(biglietto + " ");
	    }

	    System.out.println();

	    System.out.print("Zona destra: ");
	    for (int biglietto : getPostiDestra()) {
	        System.out.print(biglietto + " ");
	    }

	    System.out.println("\n");

	    System.out.println("Posti a sinistra: " + getAssegnaPostiSinistra());

	    System.out.println("Posti al centro: " + getAssegnaPostiCentrali());

	    System.out.println("Posti a destra: " + getAssegnaPostiDestra());

	    System.out.println("Totale spettatori: " + getSpettatori());

	    System.out.println("Spettatori esclusi: " + getSpettatoriEsclusi());
	    
	}

}