import java.util.InputMismatchException;
import java.util.NoSuchElementException;
import java.util.Scanner;

public class PE03_RaúlBarriga {
    public static void main(String[] args) {
        Scanner p3 = new Scanner(System.in);
        //Variables
        String nom = "";
        int edat = 0;
        double pes = 0;
        double alçada = 0;
        boolean dadesIntroduides = false;
        
        String opcio = "";
         
         //Bucle principal fins que el usuari no posi d no acaba
            while (!opcio.equalsIgnoreCase("d")) {
            System.out.println("--- MENÚ PRINCIPAL ---");
            System.out.println("a) Introduir dades");
            System.out.println("b) Modificar dades");
            System.out.println("c) Visulitzar dades");
            System.out.println("d) Sortir");
            System.out.print("Tria una opció: ");
            opcio = p3.nextLine().trim().toLowerCase();
        
            switch (opcio) {
                case "a":
                    System.out.println("--- INTRODUIR DADES ---");
                    
                    //Nom complet
                    while (true) {
                        System.out.println("Nom complet: ");
                        nom = p3.nextLine().trim();
                        if (nom.isEmpty()) {
                            System.out.println("Error: El nom no pot quedar buit");
                        } else {
                        break;

                    }
                
                    //Edat
                    while (true) {
                        try {
                        System.out.println("Edat: ");
                        edat = Integer.parseInt(p3.nextLine());
                        if (edat <= 0 || edat > 120) {
                            System.out.println("Error: l'edat ha de ser un enter positiu < 120");
                        } else {
                            break;
                        }
                         } catch (NumberFormatException e) {
                        System.out.println("Error: format numèric invalid");
                         }
                    }
                    //Pes
                    while (true) {
                        try {
                            System.out.println("Pes (kg): ");
                            pes = Double.parseDouble(p3.nextLine().replace(",", "."));
                            if (pes <= 0 || pes > 400) {
                                System.out.println("Error: el pes ha de ser un decimal i positiu raonable");
                            } else {
                                break;
                            }
                        } catch (NumberFormatException e) {
                            System.out.println("Error: format numèric invalid");
                        }
                    }
                    
            }
        }
    }
}
} 
        
    
                    