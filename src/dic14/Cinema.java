package dic14;

import java.util.Scanner;

public class Cinema {
	private int spettatori;
	private int postiDestra = 0;
	private int postiSinistra = 0;
	private int postiCentrali = 0;
	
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
	            this.postiSinistra++;
	        }
	        else if (i % 3 == 1) {
	            this.postiCentrali++;
	        }
	        else {
	            this.postiDestra++;
	        }
	    }
	}
	
	public int getAssegnaPostiDestra() {
		return postiDestra;
	}
	
	public int getAssegnaPostiSinistra() {
		return postiSinistra;
	}
	
	public int getAssegnaPostiCentrali() {
		return postiCentrali;
	}
	
	public void stampaPosti() {

        System.out.print("Zona sinistra: ");

        for (int i = 1; i <= spettatori; i++) {
            if (i % 3 == 2) {
                System.out.print(i + " ");
            }
        }

        System.out.println();

        System.out.print("Zona centrale: ");

        for (int i = 1; i <= spettatori; i++) {
            if (i % 3 == 1) {
                System.out.print(i + " ");
            }
        }

        System.out.println();

        System.out.print("Zona destra: ");

        for (int i = 1; i <= spettatori; i++) {
            if (i % 3 == 0) {
                System.out.print(i + " ");
            }
        }

        System.out.println();

        System.out.println("Assegnati " + postiSinistra + " posti a sinistra, " + postiCentrali + " posti al centro, " + postiDestra + " posti a destra; totale " + spettatori + " spettatori.");
        
    }
	
}
