package d29_12_2026;

public class SeminarTest {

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
		testMetoda();
		System.out.println("---");
		testIzuzetaka();
		System.out.println("---");
		testKoeficijenata();
		System.out.println("---");
		testPretrazi();
	}

	private static void provjeri(String naziv, boolean uslov) {
		System.out.println(naziv + ": " + (uslov ? "PASS" : "FAIL"));
	}

	private static void provjeriTekst(String naziv, String dobijeno, String ocekivano) {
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
		Seminar s = new Seminar(NAZIV, PREDAVACI, RIJECI, GODINA, GRAD, ORGANIZATOR, TRAJANJE);
		provjeri("NAZIV", s.getNaziv().equals(NAZIV.trim()));
		provjeri("PREDAVACI", s.getPredavaci().equals(PREDAVACI.trim()));
		provjeri("RIJECI", s.getKljucneRijeci().equals(RIJECI.trim()));
		provjeri("GODINA", s.getGodina() == GODINA);
		provjeri("GRAD", s.getGrad().equals(GRAD.trim()));
		provjeri("ORGANIZATOR", s.getOrganizator().equals(ORGANIZATOR.trim()));
		provjeri("TRAJANJE", s.getTrajanjeSati() == TRAJANJE);
	}

	private static void testMetoda() {
		Seminar s = new Seminar(NAZIV, PREDAVACI, RIJECI, GODINA, GRAD, ORGANIZATOR, TRAJANJE);
		provjeri("RijecIma", s.imaKljucnuRijec(" swing "));
		provjeri("RijecDio", !s.imaKljucnuRijec(" swi "));
		cekajIzuzetak("RijecPrazna", () -> s.imaKljucnuRijec(""));
		provjeriTekst("Stil1", s.formatiraj(1),
				"Lejla Hadzic, Marko Vukovic. Obrada podataka u Javi. Centar za obuku, Niksic, 2027. Trajanje: 6 h.");
		provjeriTekst("Stil2", s.formatiraj(2),
				"Lejla Hadzic, Marko Vukovic (2027), \"Obrada podataka u Javi\", Centar za obuku - Niksic (6 h).");
		cekajIzuzetak("Stil0", () -> s.formatiraj(0));
		provjeriTekst("toString", s.toString(),
				"Seminar[naziv=Obrada podataka u Javi, predavaci=Lejla Hadzic, Marko Vukovic, kljucneRijeci=Java, Swing, godina=2027, grad=Niksic, organizator=Centar za obuku, trajanjeSati=6]");
	}

	private static void testIzuzetaka() {
		cekajIzuzetak("NAZIV", () -> new Seminar("", PREDAVACI, RIJECI, GODINA, GRAD, ORGANIZATOR, TRAJANJE));
		cekajIzuzetak("PREDAVACI", () -> new Seminar(NAZIV, "", RIJECI, GODINA, GRAD, ORGANIZATOR, TRAJANJE));
		cekajIzuzetak("RIJECI", () -> new Seminar(NAZIV, PREDAVACI, "", GODINA, GRAD, ORGANIZATOR, TRAJANJE));
		cekajIzuzetak("GODINA", () -> new Seminar(NAZIV, PREDAVACI, RIJECI, 1999, GRAD, ORGANIZATOR, TRAJANJE));
		cekajIzuzetak("GRAD", () -> new Seminar(NAZIV, PREDAVACI, RIJECI, GODINA, "", ORGANIZATOR, TRAJANJE));
		cekajIzuzetak("ORGANIZATOR", () -> new Seminar(NAZIV, PREDAVACI, RIJECI, GODINA, GRAD, "", TRAJANJE));
		cekajIzuzetak("TRAJANJE", () -> new Seminar(NAZIV, PREDAVACI, RIJECI, GODINA, GRAD, ORGANIZATOR, 0));
	}

	private static void testKoeficijenata() {
		// VALIDACIJA_UNOSA
		provjeri("K1.0", Seminar.getTezinskiKoeficijent() == 1.0);
		Seminar.setTezinskiKoeficijent(3.5);
		provjeri("K3.5", Seminar.getTezinskiKoeficijent() == 3.5);
		cekajIzuzetak("K-1.0", () -> Seminar.setTezinskiKoeficijent(-1.0));
		cekajIzuzetak("KNaN", () -> Seminar.setTezinskiKoeficijent(Double.NaN));
		Seminar.setTezinskiKoeficijent(1.0);
		provjeri("K1.0", Seminar.getTezinskiKoeficijent() == 1.0);
		// IZRACUNAVANJE
		System.out.println("---");
		Seminar.setTezinskiKoeficijent(2.0);
		String predavaci = "Marko Markovic, Ana Anic, Petar Petrovic, Ivan Ivanovic";
		Seminar s = new Seminar(NAZIV, predavaci, RIJECI, GODINA, GRAD, ORGANIZATOR, TRAJANJE);
		String[] n = { "Marko Markovic", "Ana Anic", "Petar Petrovic", "Ivan Ivanovic", "Jovan Jovanovic",
				" ana anic" };
		double[] k = { 2.0, 0.5, 0.5, 2.0, 0.0, 0.5 };
		for (int i = 0; i < n.length; i++)
			provjeri(n[i], s.obracunajKoeficijentPredavaca(n[i]) == k[i]);
		cekajIzuzetak("Izuzetak", () -> s.obracunajKoeficijentPredavaca(""));
		Seminar.setTezinskiKoeficijent(1.0);
	}

	private static void testPretrazi() {
		Dogadjaj[] niz = { new Seminar(NAZIV, PREDAVACI, "Java, Swing", GODINA, GRAD, ORGANIZATOR, TRAJANJE),
				new Seminar(NAZIV, PREDAVACI, "JavaScript, HTML", GODINA, GRAD, ORGANIZATOR, TRAJANJE),
				new Seminar(NAZIV, PREDAVACI, "OOP, Java", GODINA, GRAD, ORGANIZATOR, TRAJANJE), null };
		Dogadjaj[] novi = Dogadjaj.pretrazi(niz, " java ");
		provjeri("Broj", novi.length == 2);
		provjeri("Prvi", novi.length > 0 && novi[0] == niz[0]);
		provjeri("Drugi", novi.length > 1 && novi[1] == niz[2]);
		provjeri("Nema", Dogadjaj.pretrazi(niz, "Python").length == 0);
		provjeri("PrazanNiz", Dogadjaj.pretrazi(new Dogadjaj[0], "Java").length == 0);
		cekajIzuzetak("NullNiz", () -> Dogadjaj.pretrazi(null, " java "));
		cekajIzuzetak("NullRijec", () -> Dogadjaj.pretrazi(niz, null));
		cekajIzuzetak("PraznaRijec", () -> Dogadjaj.pretrazi(niz, " "));
	}
}
