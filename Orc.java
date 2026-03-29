public class Orc extends Personatge {

    public Orc(String nomPropi, int edat) {
        super(nomPropi, edat);
    }

    // Els orcs apliquen +3 Força i +1 Constitució
    @Override
    public void assignarCaracteristiques() {
        super.assignarCaracteristiques();

        força       = Math.min(força + 3, 20);
        constitucio = Math.min(constitucio + 1, 20);

        salut = constitucio * 50;
        mana  = inteligencia * 30;

        System.out.println("[Orc] +3 Força, +1 Constitució.");
    }

    // Els orcs no poden equipar armes màgiques
    @Override
    public void equiparArma(Arma arma) {
        if (arma.getClasseArma().equals("magica")) {
            System.out.println("Els orcs no poden equipar armes màgiques!");
        } else {
            this.arma = arma;
            System.out.println(nomPropi + " equipa " + arma.getNomArma());
        }
    }

    // Els orcs fan un 10% més de dany en atacar
    @Override
    public double atacar(Personatge enemic) {
        double dany;

        if (arma == null) {
            dany = força;
        } else if (arma.getClasseArma().equals("fisica")) {
            dany = força * (1 + arma.getDanyArma() / 100);
        } else {
            dany = arma.getDanyArma() * inteligencia / 100;
        }

        // Bonus del 10% de dany dels orcs
        dany = dany * 1.10;

        if (enemic.esquivar()) {
            System.out.println(enemic.getNomPropi() + " esquiva l'atac!");
            return 0;
        }

        enemic.salut -= dany;
        System.out.println(nomPropi + " (Orc) fa " + String.format("%.1f", dany) + " de dany a " + enemic.getNomPropi());

        return dany;
    }
}
