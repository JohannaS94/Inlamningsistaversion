
import java.util.Scanner;

public class TextHanterare {
    private TextStatistik statistik;

    public TextHanterare(TextStatistik statistik){
        this.statistik = statistik;
    }

    public void start(){
        Scanner scanner = new Scanner(System.in);
        System.out.println("Skriv någor kul för att se hur många tecken och rader fram till du skriver stopp :)");

        while (true){
            System.out.print("> ");
            String rad = scanner.nextLine();

            if (rad.equalsIgnoreCase("Stopp")){
                break;
            }
            statistik.laggTillRad(rad);
        }

        scanner.close();
        skrivUtResultat();

    }

    private void skrivUtResultat(){
        System.out.println("\nAntal rader: " + statistik.getAntalRader());
        System.out.println("\nAntal tecken: " + statistik.getAntalTecken());
    }
}
