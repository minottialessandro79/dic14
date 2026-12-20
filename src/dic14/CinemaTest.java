package dic14;

import java.util.Scanner;

public class CinemaTest {

	public static void main(String[] args) {
		Scanner input = new Scanner(System.in);

        Cinema cinema = new Cinema(300);

        int numero;

        while (true) {

            System.out.println("Quanti biglietti vuoi acquistare?");
            System.out.println("Inserisci 0 per terminare.");

            numero = input.nextInt();

            if (numero == 0) {
                break;
            }

            cinema.setSpettatori(numero);
        }

        cinema.stampaPosti();

        input.close();
        System.exit(0);
	}

}
