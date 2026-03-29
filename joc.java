import java.util.ArrayList;
import java.util.Scanner;

public class joc {
    Scanner sc = new Scanner(System.in);
    ArrayList<Personatge> personatges = new ArrayList<>();

    public static void main(String[] args) {
        joc j = new joc();
        j.principal();
    }

    public void principal() {
        int opcio = 0;

        while (opcio != 3) {
            System.out.println("\n1. Crear personatge");
            System.out.println("2. Combat simple");
            System.out.println("3. Sortir");

            opcio = sc.nextInt();
            sc.nextLine();

            switch (opcio) {
                case 1:
                    crearPersonatge();
                    break;
                case 2:
                    combatSimple();
                    break;
                case 3:
                    System.out.println("Fins aviat!");
                    break;
                default:
                    System.out.println("Opció no vàlida.");
            }
        }
    }

    public void crearPersonatge() {
        System.out.print("Nom: ");
        String nom = sc.nextLine();

        System.out.print("Edat: ");
        int edat = sc.nextInt();
        sc.nextLine();

        // Triar raça
        System.out.println("Tria la raça:");
        System.out.println("1. Humà");
        System.out.println("2. Elf");
        System.out.println("3. Orc");
        System.out.println("4. Nan");

        int raca = sc.nextInt();
        sc.nextLine();

        Personatge p;
        switch (raca) {
            case 1:
                p = new Huma(nom, edat);
                break;
            case 2:
                p = new Elf(nom, edat);
                break;
            case 3:
                p = new Orc(nom, edat);
                break;
            case 4:
                p = new Nan(nom, edat);
                break;
            default:
                System.out.println("Raça no vàlida, es crea com a Humà per defecte.");
                p = new Huma(nom, edat);
        }

        // Triar mode d'assignació de característiques
        System.out.println("Assignació de característiques:");
        System.out.println("1. Automàtica");
        System.out.println("2. Manual (pròximament)");

        int mode = sc.nextInt();
        sc.nextLine();

        if (mode == 1) {
            p.assignarCaracteristiques();
        } else {
            // Per ara fem servir automàtica igualment
            System.out.println("Mode manual no implementat encara, s'assigna automàticament.");
            p.assignarCaracteristiques();
        }

        // Afegir armes al personatge
        System.out.print("Quantes armes vols afegir? ");
        int numArmes = sc.nextInt();
        sc.nextLine();

        for (int i = 0; i < numArmes; i++) {
            System.out.println("--- Arma " + (i + 1) + " ---");
            System.out.print("Nom de l'arma: ");
            String nomArma = sc.nextLine();

            System.out.print("Tipus (espasa/destral/basto/arc): ");
            String tipus = sc.nextLine();

            System.out.print("Dany (1-100): ");
            double dany = sc.nextDouble();
            sc.nextLine();

            System.out.print("Classe (fisica/magica): ");
            String classe = sc.nextLine();

            Arma arma = new Arma(nomArma, tipus, dany, classe);
            p.afegirArma(arma);
        }

        personatges.add(p);
        p.mostrarStats();
        System.out.println("Personatge creat!");
    }

    public void combatSimple() {
        if (personatges.size() < 2) {
            System.out.println("Necessites almenys 2 personatges.");
            return;
        }

        // Mostrar personatges disponibles
        System.out.println("Personatges disponibles:");
        for (int i = 0; i < personatges.size(); i++) {
            System.out.println((i + 1) + ". " + personatges.get(i).getNomPropi());
        }

        System.out.print("Jugador 1, tria el teu personatge: ");
        int idx1 = sc.nextInt() - 1;
        sc.nextLine();

        System.out.print("Jugador 2, tria el teu personatge: ");
        int idx2 = sc.nextInt() - 1;
        sc.nextLine();

        if (idx1 == idx2) {
            System.out.println("Els dos jugadors no poden triar el mateix personatge!");
            return;
        }

        Personatge p1 = personatges.get(idx1);
        Personatge p2 = personatges.get(idx2);

        System.out.println("\n--- COMBAT: " + p1.getNomPropi() + " vs " + p2.getNomPropi() + " ---\n");

        double ultimDanyP1 = 0;
        double ultimDanyP2 = 0;

        while (p1.getSalut() > 0 && p2.getSalut() > 0) {

            // --- Torn del jugador 1 ---
            System.out.println("=== Torn de " + p1.getNomPropi() + " ===");
            p1.mostrarStats();

            // Canviar arma si vol
            if (!p1.getInventari().isEmpty()) {
                System.out.println("Vols canviar d'arma? (1. Sí / 2. No)");
                int canvi = sc.nextInt();
                sc.nextLine();
                if (canvi == 1) {
                    triarArma(p1);
                }
            }

            // Triar acció
            System.out.println("Tria acció: 1. Atacar  2. Defensar-se");
            int accio1 = sc.nextInt();
            sc.nextLine();

            if (accio1 == 1) {
                ultimDanyP1 = p1.atacar(p2);
            } else {
                p1.defensar(ultimDanyP2);
            }

            // Regeneració al final del torn
            p1.regenerarVida();
            p1.regenerarMana();

            if (p2.getSalut() <= 0) break;

            // --- Torn del jugador 2 ---
            System.out.println("\n=== Torn de " + p2.getNomPropi() + " ===");
            p2.mostrarStats();

            if (!p2.getInventari().isEmpty()) {
                System.out.println("Vols canviar d'arma? (1. Sí / 2. No)");
                int canvi = sc.nextInt();
                sc.nextLine();
                if (canvi == 1) {
                    triarArma(p2);
                }
            }

            System.out.println("Tria acció: 1. Atacar  2. Defensar-se");
            int accio2 = sc.nextInt();
            sc.nextLine();

            if (accio2 == 1) {
                ultimDanyP2 = p2.atacar(p1);
            } else {
                p2.defensar(ultimDanyP1);
            }

            p2.regenerarVida();
            p2.regenerarMana();

            System.out.println();
        }

        // Resultat
        System.out.println("\n--- RESULTAT ---");
        if (p1.getSalut() <= 0) {
            System.out.println(p2.getNomPropi() + " guanya!");
        } else {
            System.out.println(p1.getNomPropi() + " guanya!");
        }
    }

    // Mètode auxiliar per triar arma de l'inventari
    private void triarArma(Personatge p) {
        ArrayList<Arma> inventari = p.getInventari();
        System.out.println("Armes disponibles:");
        for (int i = 0; i < inventari.size(); i++) {
            System.out.println((i + 1) + ". " + inventari.get(i).getNomArma()
                    + " (" + inventari.get(i).getClasseArma() + ", dany: " + inventari.get(i).getDanyArma() + ")");
        }
        System.out.print("Tria arma: ");
        int idx = sc.nextInt() - 1;
        sc.nextLine();

        if (idx >= 0 && idx < inventari.size()) {
            p.equiparArma(inventari.get(idx));
        } else {
            System.out.println("Selecció no vàlida.");
        }
    }
}
