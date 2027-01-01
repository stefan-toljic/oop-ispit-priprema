package d01_01_2027;

public class SeminarTest {

	private static int cnt = 1;

	public static final String NAZIV = " Java ";
	public static final String PREDAVACI = " Ana Anic, Ivo Ivic, Una Unic ";
	public static final String RIJECI = " Java, Swing ";
	public static final String GRAD = " Bar ";
	public static final String ORGANIZATOR = " ETF ";
	public static final int GODINA = 2025, TRAJANJE = 6;

	public static final String STIL_1 = "Ana Anic, Ivo Ivic, Una Unic. Java. ETF, Bar, 2025. Trajanje: 6 h.";
	public static final String STIL_2 = "Ana Anic, Ivo Ivic, Una Unic (2025), \"Java\", ETF - Bar (6 h).";
	public static final String TO_STRING = "Seminar[naziv=Java, predavaci=Ana Anic, Ivo Ivic, Una Unic, rijeci=Java, Swing, godina=2025, grad=Bar, organizator=ETF, trajanje=6]";

	public static void main(String args[]) {
		testKonstruktora();
		System.out.println("---");
		testIzuzetaka();
		System.out.println("---");
		testMetoda();
		System.out.println("---");
		testKoeficijenata();
		System.out.println("---");
		testPretrage();
		cnt = 1;
	}

	private static Seminar napravi(String rijeci) {
		return new Seminar(NAZIV, PREDAVACI, rijeci, GODINA, GRAD, ORGANIZATOR, TRAJANJE);
	}

	private static void provjeri(String naziv, boolean uslov) {
		System.out.println(String.format("[%d] %s: %s", cnt++, naziv, uslov ? "PASS" : "FAIL"));
	}

	private static void porediTekst(String naziv, String dobijeno, String ocekivano) {
		boolean ok = ocekivano.equals(dobijeno);
		provjeri(naziv, ok);
		if (!ok) {
			System.out.println(String.format("O: [%s]", ocekivano));
			System.out.println(String.format("D: [%s]", dobijeno));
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

	private static void testIzuzetaka() {
		// OSNOVNO
		Seminar s = napravi(RIJECI);
		cekajIzuzetak("Naziv", () -> s.setNaziv(null));
		cekajIzuzetak("Predavaci", () -> s.setPredavaci(""));
		cekajIzuzetak("Rijeci", () -> s.setKljucneRijeci(" "));
		cekajIzuzetak("Grad", () -> s.setGrad(""));
		cekajIzuzetak("Organizator", () -> s.setOrganizator(null));
		cekajIzuzetak("Godina", () -> s.setGodina(1999));
		cekajIzuzetak("Trajanje", () -> s.setTrajanjeSati(0));
		// NAPREDNO
		cekajIzuzetak("BezPrezimena", () -> s.setPredavaci("Ana Anic, Ivo"));
		cekajIzuzetak("Cifre", () -> s.setPredavaci("Ana Anic123"));
		cekajIzuzetak("Zarez", () -> s.setPredavaci("Ana Anic,"));
		cekajIzuzetak("PraznaStavka", () -> s.setKljucneRijeci("Java,,Swing"));
	}

	private static void testMetoda() {
		Seminar s = napravi(RIJECI);
		provjeri("ImaRijec", s.imaKljucnuRijec(" swing "));
		provjeri("DioRijeci", !s.imaKljucnuRijec(" swi "));
		cekajIzuzetak("PraznaRijec", () -> s.imaKljucnuRijec(" "));
		porediTekst("Stil1", s.formatiraj(1), STIL_1);
		porediTekst("Stil2", s.formatiraj(2), STIL_2);
		cekajIzuzetak("Stil0", () -> s.formatiraj(0));
		porediTekst("toString", s.toString(), TO_STRING);
	}

	private static void testKoeficijenata() {
		// VALIDACIJA
		Seminar s = napravi(RIJECI);
		provjeri("K=1.0", Seminar.getTezinskiKoeficijent() == 1.0);
		cekajIzuzetak("K=0.0", () -> Seminar.setTezinskiKoeficijent(0.0));
		cekajIzuzetak("K=NaN", () -> Seminar.setTezinskiKoeficijent(Double.NaN));
		Seminar.setTezinskiKoeficijent(3.0);
		// IZRACUNAVANJE
		String p[] = { "ana anic", "Ivo Ivic", "Una Unic", "Marko Maric" };
		double k[] = { 3, 1, 3, 0 };
		for (int i = 0; i < p.length; i++)
			provjeri(p[i], s.obracunajKoeficijentPredavaca(p[i]) == k[i]);
		cekajIzuzetak("PraznoIme", () -> s.obracunajKoeficijentPredavaca(" "));
		Seminar.setTezinskiKoeficijent(1.0);
	}

	private static void testPretrage() {
		Dogadjaj[] in = { napravi(RIJECI), null, napravi("JavaScript"), napravi("OOP, Java") };
		Dogadjaj[] out = Dogadjaj.pretrazi(in, " java ");
		provjeri("Size", out.length == 2);
		provjeri("Prvi", out.length > 0 && out[0] == in[0]);
		provjeri("Drugi", out.length > 1 && out[1] == in[3]);
		provjeri("Nema", Dogadjaj.pretrazi(in, "SQL").length == 0);
		cekajIzuzetak("NullNiz", () -> Dogadjaj.pretrazi(null, " java "));
		cekajIzuzetak("NullRijec", () -> Dogadjaj.pretrazi(in, null));
		cekajIzuzetak("PraznaRijec", () -> Dogadjaj.pretrazi(in, ""));
	}
}
