public class Elf extends Personatge {

    public Elf(String nomPropi, int edat) {
        super(nomPropi, edat);
    }

    // Els elfs apliquen +2 Destresa i +2 Intel·ligència
    @Override
    public void assignarCaracteristiques() {
        super.assignarCaracteristiques();

        destresa     = Math.min(destresa + 2, 20);
        inteligencia = Math.min(inteligencia + 2, 20);

        salut = constitucio * 50;
        mana  = inteligencia * 30;

        System.out.println("[Elf] +2 Destresa, +2 Intel·ligència.");
    }

    // Els elfs regeneren més mana: intel·ligència * 3 en lloc de * 2
    @Override
    public void regenerarMana() {
        mana = mana + inteligencia * 3;
        if (mana > inteligencia * 30) {
            mana = inteligencia * 30;
        }
    }
}
