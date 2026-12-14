package dic14;

import java.util.Scanner;

public class Cinema {
	private int spettatori;
	private int postiDestra;
	private int postiSinistra;
	private int postiCentrali;
	
	Scanner input = new Scanner(System.in);
	
	public void setGeneraBiglietti(int spettatori) { // setter spettatori
		
		boolean biglietto = true;
		
		do {
			
			System.out.println("Inserisci il numero di spettatori (max 300): ");
			spettatori = input.nextInt();
			
			if (spettatori > 0 && spettatori <= 300) {
				this.spettatori = spettatori;
				biglietto = false;
			} else {
				System.out.println("Il numero di spettatori non è valido!");
			}
		} while (biglietto);
		
		System.out.println("Posti occupati: " + biglietto);
	}
	
	public int getGeneraBiglietti() { // getter spettatori
		return spettatori;
	}
	
	public void setAssegnaPosti(int postiDestra, int postiSinistra, int postiCentrali) {

	    this.postiSinistra = 0;
	    this.postiCentrali = 0;
	    this.postiDestra = 0;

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
        
        System.exit(0);
        input.close();
    }
}
