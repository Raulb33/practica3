import java.util.Scanner;

public class PE03_RaúlBarriga {
    public static void main(String[] args) {
         Scanner p3 = new Scanner(System.in);
         String opcio;
         System.out.println("a) Introduir dades");
         System.out.println("b) Modificar dades");
         System.out.println("c) Visualitzar dades");

        System.out.println("Selecciona una opció: ");
        opcio = p3.nextLine();
        switch (opcio) {
            case "a":
                String nom_complet;
                System.out.println("Introdueix el teu nom i cognoms: ");
                nom_complet = p3.nextLine();
                System.out.println("Introdueix la teva edat: ");
                int edat = p3.nextInt();
                System.out.println("Introdueix el teu pes en kg: ");
                double pes = p3.nextDouble();
                System.out.println("Introdueix la teva alçada: ");
                double alçada = p3.nextDouble();
                
                break;
        
            default:
                break;
        }
    }
}
