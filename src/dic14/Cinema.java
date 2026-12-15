package dic14;

import java.util.ArrayList;
import java.util.Scanner;

public class Cinema {
	private int spettatori;
	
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

	    for (int i = 1; i <= spettatori; i++) {

	        if (i % 3 == 2) {
	            aggiungiPostoSinistra(i);
	        }
	        else if (i % 3 == 1) {
	            aggiungiPostoCentrale(i);
	        }
	        else {
	            aggiungiPostoDestra(i);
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
	
	public void stampaPosti() {

	    int scelta = 0;

	    while (scelta != 2) {

	        System.out.println("\nRIEPILOGO SALA");

	        System.out.println("Zona sinistra: " + postiSinistra);
	        System.out.println("Zona centrale: " + postiCentrali);
	        System.out.println("Zona destra: " + postiDestra);

	        System.out.println("Assegnati " + postiSinistra.size() + " posti a sinistra, " + postiCentrali.size() + " posti al centro, " + postiDestra.size() + " posti a destra; totale " + spettatori + " spettatori.");

	        System.out.println("\n1. Nuova prenotazione");
	        System.out.println("2. Termina");
	        System.out.print("Scelta: ");

	        scelta = input.nextInt();

	        switch (scelta) {

	            case 1:
	                setSpettatori();

	                postiSinistra.clear();
	                postiCentrali.clear();
	                postiDestra.clear();

	                setAssegnaPosti();
	                break;

	            case 2:
	                System.out.println("Programma terminato.");
	                break;

	            default:
	                System.out.println("Scelta non valida!");
	        }
	    }
	}
        
    }