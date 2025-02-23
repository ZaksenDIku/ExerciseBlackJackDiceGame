import java.util.Random;
import java.util.Scanner;

public class ExerciseBlackJackDiceGame {
    private static Scanner scanner = new Scanner(System.in);
    private static Random random = new Random();// vi fortæller at vi skal brug scanner og random allerede nu

    public static void main(String[] args) {
        //UserThrows(); Spillers del af spillet
        //machinethrows(); "Dealer" maskines del af spillet
        //checkWinner();Afgør hvorvidt Dealer eller spiller vinder

		/* Ifølge den vejledening der fulgte med, skal programmet være bestående af disse metoder.
		  Som alle bliver bruge i vores main i en metode, nemlig vores main. Kan vi eftersom deklarer 
		  og kalder andre metoder (functions) længere nede. Vi kan se i vores if statement, de 2 overdnet
		  mulige udfald, nemlig at spiller får over og dermed har tabt. Eller spille får 21 eller under, og der behov for
		  at dealer også skal slå med sin terninger, og der skal vurderes hvem der har hvem der vinder.
		 */

        int userSum = UserThrows(); // Kalder UserThrows metoden for at lade brugeren spille sin tur og gemmer resultatet i userSum
        if (userSum <= 21) {
            int machineSum = machinethrows(userSum);
            checkWinner(userSum, machineSum);
        } else {
            System.out.println("Du har overskredet 21. Maskinen vinder!");
        }
        scanner.close(); // Luk scanneren én gang i slutningen af programmet
    }

    public static int UserThrows() {
        int sum = 0;
        int antalForsøg = 0;

        System.out.println("Velkommen til CasinoJava og blackjack-terningudgave.\n");


        System.out.println("Værsgo at slå med 2 terninger.\n");

        int terning1 = random.nextInt(6) + 1;
        int terning2 = random.nextInt(1, 7); // en anden måde at lave en terning uden at skulle tage høje for 0-indeksering


        sum = terning1 + terning2; // istedet for at kalde det i i et System.out.printf("Du slog: %d og %d%n", terning1, terning2);
        antalForsøg++; // tendens er statisk og stiger med 1

        System.out.println("Du slog: " + terning1 + " og " + terning2 + "\n");
        System.out.println("Din sum er: " + sum+ "\n");
        System.out.println("Antal forsøg: " + antalForsøg+ "\n");

        if (sum == 21) {
            System.out.println("\n BLACKJACK! DU VANDT! DU kan indløse din million hos Aniko");
            return sum;
        }

        while (sum < 21) { // Så længe (while) det ene udfald som blevet beskrevet^
            System.out.print("Vil du slå igen? (y/n): ");
            String svar = scanner.nextLine();

            if (svar.equalsIgnoreCase("n")) {
                break;// Tjekker om brugeren vil stoppe med at slå. Hvis svaret er 'n' (uanset små og store bogstaver), afsluttes løkken
            }

            int nyTerning = random.nextInt(6) + 1;
            sum += nyTerning;
            antalForsøg++;

            System.out.println("Du slog en " + nyTerning);
            System.out.println("Din nye sum er: " + sum);
            System.out.println("Antal forsøg: " + antalForsøg);

            if (sum == 21) {
                System.out.println("\n BLACKJACK! DU VANDT! ");
                return sum;
            }
        }

        System.out.println("\nSpillet er slut!");
        System.out.println("Din endelige sum er: " + sum);
        System.out.println("Du brugte i alt " + antalForsøg + " forsøg.");

        return sum;
    }

    public static int machinethrows(int userSum) {
        int terning3 = random.nextInt(6) + 1;
        int terning4 = random.nextInt(6) + 1;

        int maskinesum = terning3 + terning4;
        int antaltraek = 1; // fordi at spillet altid er påbeyndt imodsætning til: antal forsøg

        System.out.println("Maskinen slog: " + terning3 + " og " + terning4);
        System.out.println("Maskinens startsum er: " + maskinesum);

        while (maskinesum < userSum && maskinesum < 21) {
            int nyTerning = random.nextInt(6) + 1;
            maskinesum += nyTerning;
            antaltraek++;

            System.out.println("Maskinen slog: " + nyTerning);
            System.out.println("Maskinens nye sum er: " + maskinesum);
        }

        System.out.println("Maskinen stoppede efter " + antaltraek + " træk.");
        System.out.println("Maskinens endelige sum: " + maskinesum);

        return maskinesum;
    }

    public static void checkWinner(int userSum, int machineSum) {
        System.out.println("\nResultat:\n");
        System.out.println("Din sum: " + userSum+ "\n");
        System.out.println("Maskinens sum: " + machineSum+ "\n");

        if (userSum > 21) {
            System.out.println("Du har overskredet 21. Dealer vinder!");
        } else if (machineSum > 21) {
            System.out.println("Dealer har overskredet 21. Du vinder!!!");
        } else if (userSum > machineSum) {
            System.out.println("Du vinder!");
        } else if (machineSum > userSum) {
            System.out.println("Dealer vinder!");
        } else {
            System.out.println("Kom igen, det blev uafgjort");
        }
    }
}
