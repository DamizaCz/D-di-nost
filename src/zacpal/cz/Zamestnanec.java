package zacpal.cz;

import java.util.Scanner;

public class Zamestnanec extends Osoba{
    private String nazevPozice;
    private int plat;

    public Zamestnanec(String jmeno , String prijmeni, int rodneCislo, String nazevPozice, int plat) {
        super(jmeno, prijmeni, rodneCislo);
        this.nazevPozice = nazevPozice;
        this.plat = plat;
    }

    public Zamestnanec() {

    }

    public String getNazevPozice() {
        return nazevPozice;
    }

    public void setNazevPozice(String nazevPozice) {
        this.nazevPozice = nazevPozice;
    }

    public int getPlat() {
        return plat;
    }

    public void setPlat(int plat) {
        this.plat = plat;
    }
    Scanner scanner = new Scanner(System.in);

    public int zmenaPlatu(double procento){
        if (procento < -100){
            System.out.println("Plat nemůže být v mínusu");
            return 0;
        }else {
            procento/=100;
            return (int) Math.round(plat+(plat*procento));
        }
    }

    @Override
    public void vypisInfo() {
        super.vypisInfo();
        System.out.println("Názav vaší pozice:"+nazevPozice);
        System.out.println("Váš plat:"+plat+"kč" + "    Vím mohlo by to být lepší ale co už.");
    }

    public int zmenPlat(double procentoZmeny){
        double zmena = plat*procentoZmeny/100;
        plat+=(int) zmena;
        return plat;
    }

}
