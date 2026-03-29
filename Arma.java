public class Arma {

    private String nomArma;
    private String tipusArma;
    private double danyArma;
    private String classeArma;

    public Arma(String nomArma, String tipusArma, double danyArma, String classeArma) {
        this.nomArma = nomArma;
        this.tipusArma = tipusArma;
        this.danyArma = danyArma;
        this.classeArma = classeArma;
    }

    public String getNomArma() {
        return nomArma;
    }

    public String getTipusArma() {
        return tipusArma;
    }

    public double getDanyArma() {
        return danyArma;
    }

    public String getClasseArma() {
        return classeArma;
    }

    public void setNomArma(String nomArma) {
        this.nomArma = nomArma;
    }

    public void setTipusArma(String tipusArma) {
        this.tipusArma = tipusArma;
    }

    public void setDanyArma(double danyArma) {
        this.danyArma = danyArma;
    }

    public void setClasseArma(String classeArma) {
        this.classeArma = classeArma;
    }
}