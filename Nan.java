public class Nan extends Personatge {

    public Nan(String nomPropi, int edat) {
        super(nomPropi, edat);
    }

    // Els nans apliquen +4 Constitució i -1 Destresa
    @Override
    public void assignarCaracteristiques() {
        super.assignarCaracteristiques();

        constitucio = Math.min(constitucio + 4, 20);
        destresa    = Math.max(destresa - 1, 1); // mínim 1 per no tenir valors negatius

        salut = constitucio * 50;
        mana  = inteligencia * 30;

        System.out.println("[Nan] +4 Constitució, -1 Destresa.");
    }

    // Els nans reben un 25% menys de dany en defensar-se
    @Override
    public void defensar(double dany) {
        dany = dany / 2;         // reducció base de defensar
        dany = dany * 0.75;      // 25% menys addicional dels nans
        salut -= dany;
        System.out.println(nomPropi + " (Nan) es defensa i rep " + String.format("%.1f", dany) + " de dany.");
    }

    // Els nans es regeneren més ràpid: constitució * 4 en lloc de * 3
    @Override
    public void regenerarVida() {
        salut = salut + constitucio * 4;
        if (salut > constitucio * 50) {
            salut = constitucio * 50;
        }
    }
}
