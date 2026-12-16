package dic14;

import java.util.ArrayList;
import java.util.Scanner;

public class Cinema {
	private int spettatori;
	private int spettatoriEsclusi;
	private int ultimoBiglietto = 0;
	
	private ArrayList<Integer> postiDestra = new ArrayList<>();
	private ArrayList<Integer> postiSinistra = new ArrayList<>();
	private ArrayList<Integer> postiCentrali = new ArrayList<>();
	
	Scanner input = new Scanner(System.in);
	
	public void setSpettatori() { // Se gli spettatori sono più della capienza, riempie comunque la sala di 300 posti, poi fai la differenza tra spettatori e 300 e stampi quanti non possono entrare

		System.out.println("Inserisci il numero di spettatori: ");

	    int numero = input.nextInt();

	    if (numero <= 0) {
	        spettatori = 0;
	        spettatoriEsclusi = 0;
	    }
	    else if (numero > 300) {
	        spettatori = 300;
	        spettatoriEsclusi = numero - 300;
	    }
	    else {
	        spettatori = numero;
	        spettatoriEsclusi = 0;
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
	
	public void setAssegnaPosti() {

	    for (int i = 1; i <= spettatori; i++) {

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
	    
	    System.exit(0);
	}

}