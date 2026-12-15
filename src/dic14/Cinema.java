package dic14;

import java.util.ArrayList;
import java.util.Scanner;

public class Cinema {
	private int spettatori;
	private int ultimoBiglietto = 0;
	
	private ArrayList<Integer> postiDestra = new ArrayList<>();
	private ArrayList<Integer> postiSinistra = new ArrayList<>();
	private ArrayList<Integer> postiCentrali = new ArrayList<>();
	
	Scanner input = new Scanner(System.in);
	
	public void setSpettatori() {

	    do {
	        System.out.println("Inserisci il numero di spettatori (max 300): ");
	        spettatori = input.nextInt();

	        if (spettatori > 300) {
	            System.out.println("Capienza superata! " + "La sala dispone di soli 300 posti.");

	        } else if (spettatori <= 0) {
	            System.out.println("Inserire almeno uno spettatore!");

	        }

	    } while (spettatori < 1 || spettatori > 300);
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

	    int nuoviSpettatori = spettatori - ultimoBiglietto;

	    for (int i = 1; i <= nuoviSpettatori; i++) {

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
	
	private void stampaZonaSinistra() {
	    System.out.println("Zona sinistra: " + postiSinistra);
	}

	private void stampaZonaCentrale() {
	    System.out.println("Zona centrale: " + postiCentrali);
	}

	private void stampaZonaDestra() {
	    System.out.println("Zona destra: " + postiDestra);
	}
	
	public void stampaPosti() {

	    stampaZonaSinistra();
	    stampaZonaCentrale();
	    stampaZonaDestra();

	    System.out.println("Assegnati " + getAssegnaPostiSinistra() + " posti a sinistra, " + getAssegnaPostiCentrali() + " posti al centro, " + getAssegnaPostiDestra() + " posti a destra; " + "totale " + getSpettatori() + " spettatori.");
	}
        
}