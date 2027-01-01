package seminar_ispit;

public class SeminarTest {
    private static int cnt = 1;

    private static final String NAZIV = " Java ";
    private static final String PREDAVACI = " Ana Anic, Ivo Ivic, Una Unic ";
    private static final String RIJECI = " Java, Swing ";
    private static final String GRAD = " Bar ";
    private static final String ORGANIZATOR = " ETF ";
    private static final int GODINA = 2025, TRAJANJE = 6;

    public static void main(String[] args) {
        testKonstruktora();
        testMetoda();
        testKoeficijenata();
        testPretrage();
        testIzuzetaka();
        cnt = 1;
    }

    private static Seminar napravi(String rijeci) {
        return new Seminar(NAZIV, PREDAVACI, rijeci, GODINA, GRAD, ORGANIZATOR, TRAJANJE);
    }

    private static void provjeri(String naziv, boolean uslov) {
        System.out.printf("[%d] %s: %s%n", cnt++, naziv, uslov ? "PASS" : "FAIL");
    }

    private static void porediTekst(String naziv, String dobijeno, String ocekivano) {
        boolean ok = ocekivano.equals(dobijeno);
        provjeri(naziv, ok);
        if (!ok) {
            System.out.println("O: [" + ocekivano + "]");
            System.out.println("D: [" + dobijeno + "]");
        }
    }

    private static void cekajIzuzetak(String naziv, Runnable radnja) {
        try {
            radnja.run();
            provjeri(naziv, false);
        } catch (IllegalArgumentException e) {
            provjeri(naziv, true);
        }
    }

    private static void testKonstruktora() {
        Seminar s = napravi(RIJECI);
        porediTekst("Naziv", s.getNaziv(), NAZIV.trim());
        porediTekst("Predavaci", s.getPredavaci(), PREDAVACI.trim());
        porediTekst("Rijeci", s.getKljucneRijeci(), RIJECI.trim());
        porediTekst("Grad", s.getGrad(), GRAD.trim());
        porediTekst("Organizator", s.getOrganizator(), ORGANIZATOR.trim());
        provjeri("Godina", s.getGodina() == GODINA);
        provjeri("Trajanje", s.getTrajanjeSati() == TRAJANJE);
    }

    private static void testMetoda() {
        Seminar s = napravi(RIJECI);
        provjeri("Ima", s.imaKljucnuRijec(" swing "));
        provjeri("Dio", !s.imaKljucnuRijec("swi"));
        cekajIzuzetak("Prazna", () -> s.imaKljucnuRijec(" "));

        porediTekst("Stil1", s.formatiraj(1),
                "Ana Anic, Ivo Ivic, Una Unic. Java. ETF, Bar, 2025. Trajanje: 6 h.");
        porediTekst("Stil2", s.formatiraj(2),
                "Ana Anic, Ivo Ivic, Una Unic (2025), \"Java\", ETF - Bar (6 h).");
        cekajIzuzetak("Stil0", () -> s.formatiraj(0));
        porediTekst("toString", s.toString(),
                "Seminar[naziv=Java, predavaci=Ana Anic, Ivo Ivic, Una Unic, "
                + "kljucneRijeci=Java, Swing, godina=2025, grad=Bar, organizator=ETF, trajanjeSati=6]");
    }

    private static void testKoeficijenata() {
        Seminar s = napravi(RIJECI);
        provjeri("Pocetni K", Seminar.getTezinskiKoeficijent() == 1.0);
        cekajIzuzetak("K=0", () -> Seminar.setTezinskiKoeficijent(0));
        cekajIzuzetak("NaN", () -> Seminar.setTezinskiKoeficijent(Double.NaN));

        Seminar.setTezinskiKoeficijent(3.0);
        String[] imena = { " ana anic ", "Ivo Ivic", "Una Unic", "Marko Maric" };
        double[] k = { 3, 1, 3, 0 };
        for (int i = 0; i < imena.length; i++)
            provjeri(imena[i], Math.abs(s.obracunajKoeficijentPredavaca(imena[i]) - k[i]) < 1e-9);

        cekajIzuzetak("Prazno ime", () -> s.obracunajKoeficijentPredavaca(""));
        s.setPredavaci("Ana   Anic");
        provjeri("Jedini", s.obracunajKoeficijentPredavaca("Ana Anic") == 3);
        provjeri("Nije on", s.obracunajKoeficijentPredavaca("Ivo Ivic") == 0);
        Seminar.setTezinskiKoeficijent(1.0);
    }

    private static void testPretrage() {
        Dogadjaj[] niz = { napravi(RIJECI), null, napravi("JavaScript"), napravi("OOP, Java") };
        Dogadjaj[] r = Dogadjaj.pretrazi(niz, " java ");
        provjeri("Broj", r.length == 2);
        provjeri("Prvi", r.length > 0 && r[0] == niz[0]);
        provjeri("Drugi", r.length > 1 && r[1] == niz[3]);
        provjeri("Nema", Dogadjaj.pretrazi(niz, "SQL").length == 0);
        provjeri("Prazan niz", Dogadjaj.pretrazi(new Dogadjaj[0], "Java").length == 0);
        cekajIzuzetak("Null niz", () -> Dogadjaj.pretrazi(null, "Java"));
        cekajIzuzetak("Null rijec", () -> Dogadjaj.pretrazi(niz, null));
        cekajIzuzetak("Blank", () -> Dogadjaj.pretrazi(niz, " "));
    }

    private static void testIzuzetaka() {
        Seminar s = napravi(RIJECI);
        cekajIzuzetak("Naziv", () -> s.setNaziv(null));
        cekajIzuzetak("Predavaci", () -> s.setPredavaci(""));
        cekajIzuzetak("Rijeci", () -> s.setKljucneRijeci(" "));
        cekajIzuzetak("Grad", () -> s.setGrad(""));
        cekajIzuzetak("Organizator", () -> s.setOrganizator(" "));
        cekajIzuzetak("Godina", () -> s.setGodina(1999));
        cekajIzuzetak("Trajanje", () -> s.setTrajanjeSati(0));

        cekajIzuzetak("Bez prezimena", () -> s.setPredavaci("Ana Anic, Ivo"));
        cekajIzuzetak("Cifre", () -> s.setPredavaci("Ana Anic123"));
        cekajIzuzetak("Zarez", () -> s.setPredavaci("Ana Anic,"));
        cekajIzuzetak("Prazna stavka", () -> s.setKljucneRijeci("Java,,Swing"));

        cekajIzuzetak("Konstruktor baza", () -> napravi(""));
        cekajIzuzetak("Konstruktor izvedena", () ->
                new Seminar(NAZIV, PREDAVACI, RIJECI, GODINA, GRAD, ORGANIZATOR, 41));
    }
}
