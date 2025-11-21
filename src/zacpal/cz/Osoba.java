package zacpal.cz;

public class Osoba {
    private String jmeno;
    private String prijmeni;
    private int rodneCislo;

    public Osoba() {
    }

    public Osoba(String jmeno, String prijmeni, int rodneCislo) {
        this.jmeno = jmeno;
        this.prijmeni = prijmeni;
        setRodneCislo(rodneCislo);
    }

    public String getJmeno() {
        return jmeno;
    }

    public void setJmeno(String jmeno) {
        this.jmeno = jmeno;
    }

    public String getPrijmeni() {
        return prijmeni;
    }

    public void setPrijmeni(String prijmeni) {
        this.prijmeni = prijmeni;
    }

    public int getRodneCislo() {
        return rodneCislo;
    }

    public void setRodneCislo(int rodneCislo) {
        this.rodneCislo = rodneCislo;
    }
    public void vypisInfo(){
        System.out.println("Vaše jméno:"+jmeno);
        System.out.println("Vaše příjmení:"+prijmeni);
        System.out.println("Vaše rodné číslo:"+rodneCislo);

    }
}
