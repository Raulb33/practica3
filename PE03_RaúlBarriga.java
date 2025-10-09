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
        boolean sortir = false;
        
        
         
             while (!sortir) {
            System.out.println("--- MENÚ PRINCIPAL ---");
            System.out.println("a) Introduir dades");
            System.out.println("b) Modificar dades");
            System.out.println("c) Visulitzar dades");
            System.out.println("d) Sortir");
            System.out.print("Tria una opció: ");
            String opcio = p3.nextLine().trim().toLowerCase();        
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
                            System.out.print("Pes (kg): ");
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
                    //Alçada 
                    while (true) {
                        try {
                            System.out.print("Alçada (m): ");
                            alçada = Double.parseDouble(p3.nextLine().replace(",", "."));
                            if (alçada <= 0.5 || alçada > 2.5) {
                                System.out.println("Error: L'alçada ha de ser entre 0.5 i 2.5 metres");
                            } else {
                                break;
                            }
                        } catch (NumberFormatException e) {
                            System.out.println("Error: Format numèric invalid");
                        }
                    }

                    dadesIntroduides = true;
                    System.out.println("Dades introduides correctament");
                    break;
            
                case "b":
                    //Modificar dades
                    if (!dadesIntroduides) {
                        System.out.println("Primer has d'introduir dades (opcio a)");
                        break;
                    }
                    System.out.println("--- MODIFICAR DADES ---");
                    System.out.println("Quina dada vols modificar?");
                    System.out.println("1) Nom");
                    System.out.println("2) Edat");
                    System.out.println("3) Pes");
                    System.out.println("4) Alçada");
                    System.out.println("Opció: ");
                    String mod = p3.nextLine();

                    switch (mod) {
                        case "1":
                            System.out.println("Nou nom: ");
                            nom = p3.nextLine().trim();
                            break;
                        case "2":
                            System.out.println("Nova edat: ");
                            edat = Integer.parseInt(p3.nextLine());
                            break;
                        case "3":
                            System.out.println("Nou pes (kg): ");
                            pes = Double.parseDouble(p3.nextLine().replace(",", "."));
                            break;
                        case "4":
                            System.out.println("Nova alçada (m): ");
                            alçada = Double.parseDouble(p3.nextLine().replace(",", "."));
                            break;
                        default:
                            System.out.println("Opció no valida");
                        
                    }
                    System.out.println("Dada modificada correctament!");
                    break;

                case "c":
                    //Visualitzar dades
                    if (!dadesIntroduides) {
                        System.out.println("Primer has d'introduir les dades (opció a)");
                        break;
                    }

                    System.out.println("--- INFORME SALUT ---");
                    String nomNormalitzat = nom.trim().toLowerCase();
                    nomNormalitzat = nomNormalitzat.substring(0, 1).toUpperCase() + nomNormalitzat.substring(1);

                    double imc = pes / (alçada * alçada);
                    String categoria;
                    if (imc < 18.5) categoria = "pes baix"; 
                    else if (imc < 25) categoria = "pes normal";
                    else if (imc < 30) categoria = "sobrepes";
                    else categoria = "obesitat";

                    int fcMax = 220 - edat;
                    int fc50 = (int) Math.round(fcMax * 0.5);
                    int fc85 = (int) Math.round(fcMax * 0.85);
                    double litres = pes * 0.035;
                    int anyNaix = 2025 - edat;

                    System.out.printf("Hola, %s!\n", nomNormalitzat);
                    System.out.printf("Edat: %d anys | Pes: %.2f kg | Alçada: %.2f m\n", edat, pes, alçada);
                    System.out.printf("IMC: %.2f (%s)\n", imc, categoria);
                    System.out.printf("FC màxima estimada: %d bpm\n", fcMax);
                    System.out.printf("Zona FC objectiu: %d–%d bpm\n", fc50, fc85);
                    System.out.printf("Aigua recomanada: %.2f L/dia\n", litres);
                    System.out.printf("Any de naixement aproximat: %d\n", anyNaix);
                    break;

                case "d":
                    //Sortir
                sortir = true;
                System.out.println("Sortint del programa");
                break;

                default:
                    System.out.println("Opcio no valida Torna-ho a provar");
                }
            }
        }
    }
     
    
    


        
    
                    