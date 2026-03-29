import java.util.ArrayList;
import java.util.Random;

public class Personatge {

    protected String nomPropi;
    protected int edat;
    protected double salut;
    protected double mana;

    protected int força;
    protected int destresa;
    protected int constitucio;
    protected int inteligencia;
    protected int saviesa;
    protected int carisma;

    protected Arma arma;
    protected ArrayList<Arma> inventari;

    public Personatge(String nomPropi, int edat) {
        this.nomPropi = nomPropi;
        this.edat = edat;
        this.inventari = new ArrayList<>();
    }

    public void assignarCaracteristiques() {
        Random r = new Random();

        força = r.nextInt(16) + 5;
        destresa = r.nextInt(16) + 5;
        constitucio = r.nextInt(16) + 5;
        inteligencia = r.nextInt(16) + 5;
        saviesa = r.nextInt(16) + 5;
        carisma = r.nextInt(16) + 5;

        salut = constitucio * 50;
        mana = inteligencia * 30;
    }

    public void afegirArma(Arma arma) {
        inventari.add(arma);
        System.out.println("Arma " + arma.getNomArma() + " afegida a l'inventari.");
    }

    public void equiparArma(Arma arma) {
        if (arma.getClasseArma().equals("magica") && inteligencia < 10) {
            System.out.println("No tens prou inteligencia per usar arma magica");
        } else {
            this.arma = arma;
            System.out.println(nomPropi + " equipa " + arma.getNomArma());
        }
    }

    public double atacar(Personatge enemic) {
        double dany;

        if (arma == null) {
            dany = força;
        } else if (arma.getClasseArma().equals("fisica")) {
            dany = força * (1 + arma.getDanyArma() / 100);
        } else {
            dany = arma.getDanyArma() * inteligencia / 100;
        }

        // Comprovem si l'enemic esquiva
        if (enemic.esquivar()) {
            System.out.println(enemic.nomPropi + " esquiva l'atac!");
            return 0;
        }

        enemic.salut -= dany;
        System.out.println(nomPropi + " fa " + String.format("%.1f", dany) + " de dany a " + enemic.nomPropi);

        return dany;
    }

    public void regenerarVida() {
        salut = salut + constitucio * 3;
        if (salut > constitucio * 50) {
            salut = constitucio * 50;
        }
    }

    public void regenerarMana() {
        mana = mana + inteligencia * 2;
        if (mana > inteligencia * 30) {
            mana = inteligencia * 30;
        }
    }

    public boolean esquivar() {
        double probabilitat = (destresa - 5) * 3.33;
        int random = (int) (Math.random() * 100) + 1;
        return random <= probabilitat;
    }

    public void defensar(double dany) {
        dany = dany / 2;
        salut -= dany;
        System.out.println(nomPropi + " es defensa i rep " + String.format("%.1f", dany) + " de dany.");
    }

    // Mètode extra: mostrar estadístiques del personatge
    public void mostrarStats() {
        System.out.println("--- " + nomPropi + " ---");
        System.out.println("Salut: " + String.format("%.1f", salut) + " / " + (constitucio * 50));
        System.out.println("Mana:  " + String.format("%.1f", mana) + " / " + (inteligencia * 30));
        System.out.println("Força: " + força + " | Destresa: " + destresa + " | Constitució: " + constitucio);
        System.out.println("Intel·ligència: " + inteligencia + " | Saviesa: " + saviesa + " | Carisma: " + carisma);
        if (arma != null) {
            System.out.println("Arma equipada: " + arma.getNomArma());
        } else {
            System.out.println("Arma equipada: cap");
        }
    }

    public String getNomPropi() {
        return nomPropi;
    }

    public double getSalut() {
        return salut;
    }

    public ArrayList<Arma> getInventari() {
        return inventari;
    }
}
