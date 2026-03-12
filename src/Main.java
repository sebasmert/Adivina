import java.util.Random;
import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Random random = new Random();
        Scanner scanner = new Scanner(System.in);

        int NS = random.nextInt(50) + 1;
        int ento;

        System.out.println("Juego: Adivina el número entre 1 y 50(Solo tienes 3 intentos)");

        for (int a=1; a <= 3; a++) {

            System.out.print("Intento N° "+a+": ");
            ento = scanner.nextInt();
            if (ento==NS) {
                System.out.println("Felicidades encontraste el numero");
            }
            if(a<3){
                int difen = Math.abs(NS-ento);
                if (difen<=5) {
                    System.out.println("Estás cerca");
                } else {
                    System.out.println("Estás lejos");
                }
            }
        }
        System.out.println("El número era: " + NS);
    }
}
