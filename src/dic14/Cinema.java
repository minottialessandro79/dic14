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
	
	public void setAssegnaPosti() {

        for (int i = 1; i <= spettatori; i++) {

            if (i % 3 == 2) {
                postiSinistra.add(i);
            }
            else if (i % 3 == 1) {
                postiCentrali.add(i);
            }
            else {
                postiDestra.add(i);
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

		System.out.println("Zona sinistra: " + postiSinistra);

        System.out.println("Zona centrale: " + postiCentrali);

        System.out.println("Zona destra: " + postiDestra);

        System.out.println("Assegnati " + postiSinistra.size() + " posti a sinistra, " + postiCentrali.size() + " posti al centro, " + postiDestra.size() + " posti a destra; totale " + spettatori + " spettatori.");
        
    }
	
}
