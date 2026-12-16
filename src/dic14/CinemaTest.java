package dic14;

import java.util.Scanner;

public class CinemaTest {

	public static void main(String[] args) {
		Cinema cinema = new Cinema();
		
		Scanner input = new Scanner(System.in);

        cinema.setSpettatori();
        cinema.setAssegnaPosti();
        cinema.stampaPosti();

        System.out.println("Numero spettatori: " + cinema.getSpettatori());

        System.out.println("Posti a sinistra: " + cinema.getAssegnaPostiSinistra());

        System.out.println("Posti al centro: " + cinema.getAssegnaPostiCentrali());

        System.out.println("Posti a destra: " + cinema.getAssegnaPostiDestra());
        
        System.out.println("Ultimo biglietto: " + cinema.getUltimoBiglietto());
        
        System.exit(0);
        input.close();
	}

}
