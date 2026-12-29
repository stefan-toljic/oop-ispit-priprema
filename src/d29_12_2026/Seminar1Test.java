package d29_12_2026;

public class Seminar1Test {

	public static final String NAZIV = " Obrada podataka u Javi ";
	public static final String PREDAVACI = " Lejla Hadzic, Marko Vukovic ";
	public static final String RIJECI = " Java, Swing ";
	public static final int GODINA = 2027;
	public static final String GRAD = " Niksic ";
	public static final String ORGANIZATOR = " Centar za obuku ";
	public static final int TRAJANJE = 6;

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
	}

	private static void provjeri(String naziv, boolean uslov) {
		System.out.println(naziv + ": " + (uslov ? "PASS" : "FAIL"));
	}

	private static void provjeriTekst(String naziv, String dobijeno, String ocekivano) {
		boolean ok = dobijeno.equals(ocekivano);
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
		Seminar1 s = new Seminar1(NAZIV, PREDAVACI, RIJECI, GODINA, GRAD, ORGANIZATOR, TRAJANJE);
		provjeri("NAZIV", s.getNaziv().equals(NAZIV.trim()));
		provjeri("PREDAVACI", s.getPredavaci().equals(PREDAVACI.trim()));
		provjeri("RIJECI", s.getKljucneRijeci().equals(RIJECI.trim()));
		provjeri("GRAD", s.getGrad().equals(GRAD.trim()));
		provjeri("ORGANIZATOR", s.getOrganizator().equals(ORGANIZATOR.trim()));
		provjeri("GODINA", s.getGodina() == GODINA);
		provjeri("TRAJANJE", s.getTrajanjeSati() == TRAJANJE);
	}

	private static void testIzuzetaka() {
		cekajIzuzetak("NAZIV", () -> new Seminar1("", PREDAVACI, RIJECI, GODINA, GRAD, ORGANIZATOR, TRAJANJE));
		cekajIzuzetak("PREDAVACI", () -> new Seminar1(NAZIV, "", RIJECI, GODINA, GRAD, ORGANIZATOR, TRAJANJE));
		cekajIzuzetak("RIJECI", () -> new Seminar1(NAZIV, PREDAVACI, "", GODINA, GRAD, ORGANIZATOR, TRAJANJE));
		cekajIzuzetak("GODINA", () -> new Seminar1(NAZIV, PREDAVACI, RIJECI, 1999, GRAD, ORGANIZATOR, TRAJANJE));
		cekajIzuzetak("GRAD", () -> new Seminar1(NAZIV, PREDAVACI, RIJECI, GODINA, "", ORGANIZATOR, TRAJANJE));
		cekajIzuzetak("ORGANIZATOR", () -> new Seminar1(NAZIV, PREDAVACI, RIJECI, GODINA, GRAD, "", TRAJANJE));
		cekajIzuzetak("TRAJANJE", () -> new Seminar1(NAZIV, PREDAVACI, RIJECI, GODINA, GRAD, ORGANIZATOR, 0));
	}

	private static void testMetoda() {
		Seminar1 s = new Seminar1(NAZIV, PREDAVACI, RIJECI, GODINA, GRAD, ORGANIZATOR, TRAJANJE);
		provjeri("RijecIma", s.imaKljucnuRijec(" swing "));
		provjeri("RijecDio", !s.imaKljucnuRijec(" swi "));
		cekajIzuzetak("RijecPrazna", () -> s.imaKljucnuRijec(" "));
		provjeriTekst("Stil2", s.formatiraj(2),
				"Lejla Hadzic, Marko Vukovic (2027), \"Obrada podataka u Javi\", Centar za obuku - Niksic (6 h).");
		provjeriTekst("Stil1", s.formatiraj(1),
				"Lejla Hadzic, Marko Vukovic. Obrada podataka u Javi. Centar za obuku, Niksic, 2027. Trajanje: 6 h.");
		cekajIzuzetak("Stil0", () -> s.formatiraj(0));
		provjeriTekst("toString", s.toString(),
				"Seminar[naziv=Obrada podataka u Javi, predavaci=Lejla Hadzic, Marko Vukovic, kljucneRijeci=Java, Swing, godina=2027, grad=Niksic, organizator=Centar za obuku, trajanjeSati=6]");
	}

	private static void testKoeficijenata() {
		// SETERI + VALIDACIJA
		provjeri("K=1.0", Seminar1.getTezinskiKoeficijent() == 1.0);
		Seminar1.setTezinskiKoeficijent(3.5);
		provjeri("K=3.5", Seminar1.getTezinskiKoeficijent() == 3.5);
		cekajIzuzetak("K=-1", () -> Seminar1.setTezinskiKoeficijent(-1));
		cekajIzuzetak("K=NaN", () -> Seminar1.setTezinskiKoeficijent(Double.NaN));
		Seminar1.setTezinskiKoeficijent(1.0);
		provjeri("K=1.0", Seminar1.getTezinskiKoeficijent() == 1.0);
		System.out.println("---");
		// PREDAVACI + RACUNANJE
		String predavaci = "Marko Markovic, Ana Anic, Petar Petrovic, Ivan Ivanovic";
		Seminar1 s = new Seminar1(NAZIV, predavaci, RIJECI, GODINA, GRAD, ORGANIZATOR, TRAJANJE);
		Seminar1.setTezinskiKoeficijent(2.0);
		String[] p = { "Marko Markovic", "Ana Anic", "Petar Petrovic", "Ivan Ivanovic", "Jovan Jovanovic",
				" ana anic " };
		double[] k = { 2.0, 0.5, 0.5, 2.0, 0.0, 0.5 };
		for (int i = 0; i < p.length; i++)
			provjeri(p[i], s.obracunajKoeficijentPredavaca(p[i]) == k[i]);
		cekajIzuzetak("Izuzetak", () -> s.obracunajKoeficijentPredavaca(" "));
		Seminar1.setTezinskiKoeficijent(1.0);
	}

	private static void testPretrage() {
		Dogadjaj1[] ulaz = { new Seminar1(NAZIV, PREDAVACI, "Java, Swing", GODINA, GRAD, ORGANIZATOR, TRAJANJE),
				new Seminar1(NAZIV, PREDAVACI, "JavaScript, HTML", GODINA, GRAD, ORGANIZATOR, TRAJANJE),
				new Seminar1(NAZIV, PREDAVACI, "OOP, Java", GODINA, GRAD, ORGANIZATOR, TRAJANJE), null };
		Dogadjaj1[] izlaz = Dogadjaj1.pretrazi(ulaz, " java ");
		provjeri("Broj", izlaz.length == 2);
		provjeri("Prvi", izlaz.length > 0 && izlaz[0] == ulaz[0]);
		provjeri("Drugi", izlaz.length > 1 && izlaz[1] == ulaz[2]);
		provjeri("Python", Dogadjaj1.pretrazi(ulaz, "Python").length == 0);
		provjeri("PrazanNiz", Dogadjaj1.pretrazi(new Dogadjaj1[0], " java ").length == 0);
		cekajIzuzetak("NullNiz", () -> Dogadjaj1.pretrazi(null, " java "));
		cekajIzuzetak("NullRijec", () -> Dogadjaj1.pretrazi(ulaz, null));
		cekajIzuzetak("PraznaRijec", () -> Dogadjaj1.pretrazi(ulaz, " "));
	}
}
