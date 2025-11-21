package zacpal.cz;

import javax.xml.transform.Source;
import java.sql.SQLOutput;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Osoba os1 = new Osoba();
        Scanner sc = new Scanner(System.in);
        Zamestnanec zam1 = new Zamestnanec();
        Pedagog peda1 = new Pedagog();

        System.out.println("Zadejte své jméno:");
        String jme = sc.next();
        os1.setJmeno(jme);
        System.out.println("Zadejte své příjmení:");
        String pri = sc.next();
        os1.setPrijmeni(pri);
        System.out.println("Zadejte své číslo účtu:");
        int cisloRo = sc.nextInt();
        os1.setRodneCislo(cisloRo);
        os1.vypisInfo();


        System.out.println("Zadejte název vaší pozice:");
        String nazevPozice = sc.next();
        zam1.setJmeno("Peťkoš");
        zam1.setPrijmeni("Soplák");
        zam1.setRodneCislo(15246850);
        zam1.setNazevPozice(nazevPozice);
        System.out.println("Zadejte váš plat:");
        int pla = sc.nextInt();
        zam1.setPlat(pla);
        System.out.println("Zmněněný plat:"+zam1.zmenaPlatu(-100));
        zam1.zmenaPlatu(-25.1);
        zam1.vypisInfo();


        System.out.println("Zadejte prosím vaši aprobaci:");
        String apro = sc.next();
        peda1.setJmeno("Peťkoš");
        peda1.setPrijmeni("Soplák");
        peda1.setPlat(40000);
        peda1.setNazevPozice("Kokot");
        peda1.setRodneCislo(15246850);
        peda1.setAprobace(apro);
        peda1.zmenaPlatu(+25.2);
        peda1.vypisInfo();






    }
}