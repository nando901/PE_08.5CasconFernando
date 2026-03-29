public class Huma extends Personatge {

    public Huma(String nomPropi, int edat) {
        super(nomPropi, edat);
    }

    // Els humans apliquen +1 a totes les característiques
    @Override
    public void assignarCaracteristiques() {
        super.assignarCaracteristiques();

        força       = Math.min(força + 1, 20);
        destresa    = Math.min(destresa + 1, 20);
        constitucio = Math.min(constitucio + 1, 20);
        inteligencia = Math.min(inteligencia + 1, 20);
        saviesa     = Math.min(saviesa + 1, 20);
        carisma     = Math.min(carisma + 1, 20);

        // Recalculem salut i mana amb els nous valors
        salut = constitucio * 50;
        mana  = inteligencia * 30;

        System.out.println("[Humà] +1 a totes les característiques.");
    }
}
