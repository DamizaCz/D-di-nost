package zacpal.cz;

public class Pedagog extends  Zamestnanec{
    private String aprobace;

    public Pedagog(String jmeno, String prijmeni, int rodneCislo, String nazevPozice, int plat, String aprobace) {
        super(jmeno, prijmeni, rodneCislo, nazevPozice, plat);
        this.aprobace = aprobace;
    }

    public Pedagog() {

    }

    public String getAprobace() {
        return aprobace;
    }

    public void setAprobace(String aprobace) {
        this.aprobace = aprobace;
    }

    @Override
    public void vypisInfo() {
        super.vypisInfo();
        System.out.println("Vaše aprobace:"+aprobace);
    }

    @Override
    public int zmenaPlatu(double procento) {
        return super.zmenaPlatu(procento);
    }

    @Override
    public int zmenPlat(double procentoZmeny) {
        return super.zmenPlat(procentoZmeny);
    }
}
