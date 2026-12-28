package d28_12_2026;

public class SeminarTest {

	public static final String NAZIV = " Obrada podataka u Javi ";
	public static final String PREDAVACI = " Lejla Hadzic, Marko Vukovic ";
	public static final String RIJECI = " Java, Swing ";
	public static final String GRAD = " Niksic ";
	public static final String ORGANIZATOR = " Centar za obuku ";
	public static final int GODINA = 2027;
	public static final int TRAJANJE = 6;

	public static void main(String args[]) {
		testKonstruktora();
		System.out.println("---");
		testMetoda();
		System.out.println("---");
		testIzuzetaka();
		System.out.println("---");
		testKoeficijenta();
		System.out.println("---");
		testKoeficijenata();
	}

	private static void provjeri(String naziv, boolean uslov) {
		System.out.println(naziv + ": " + (uslov ? "PASS" : "FAIL"));
	}

	private static void provjeriTekst(String naziv, String ocekivano, String dobijeno) {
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
		provjeri("Naziv", s.getNaziv().equals(NAZIV.trim()));
		provjeri("Predavaci", s.getPredavaci().equals(PREDAVACI.trim()));
		provjeri("Rijeci", s.getKljucneRijeci().equals(RIJECI.trim()));
		provjeri("Grad", s.getGrad().equals(GRAD.trim()));
		provjeri("Organizator", s.getOrganizator().equals(ORGANIZATOR.trim()));
		provjeri("Godina", s.getGodina() == GODINA);
		provjeri("Trajanje", s.getTrajanjeSati() == TRAJANJE);
	}

	private static void testMetoda() {
		Seminar s = new Seminar(NAZIV, PREDAVACI, RIJECI, GODINA, GRAD, ORGANIZATOR, TRAJANJE);
		provjeri("RijecIma", s.imaKljucnuRijec(" swing "));
		provjeri("RijecDio", !s.imaKljucnuRijec(" swi "));
		cekajIzuzetak("RijecPrazna", () -> s.imaKljucnuRijec(""));
		provjeriTekst("Stil1",
				"Lejla Hadzic, Marko Vukovic. Obrada podataka u Javi. Centar za obuku, Niksic, 2027. Trajanje: 6 h.",
				s.formatiraj(1));
		provjeriTekst("Stil2",
				"Lejla Hadzic, Marko Vukovic (2027), \"Obrada podataka u Javi\", Centar za obuku - Niksic (6 h).",
				s.formatiraj(2));
		cekajIzuzetak("Stil0", () -> s.formatiraj(0));
		provjeriTekst("ToString",
				"Seminar[naziv=Obrada podataka u Javi, predavaci=Lejla Hadzic, Marko Vukovic, kljucneRijeci=Java, Swing, godina=2027, grad=Niksic, organizator=Centar za obuku, trajanjeSati=6]",
				s.toString());
	}

	private static void testIzuzetaka() {
		cekajIzuzetak("Naziv", () -> new Seminar("", PREDAVACI, RIJECI, GODINA, GRAD, ORGANIZATOR, TRAJANJE));
		cekajIzuzetak("Predavaci", () -> new Seminar(NAZIV, "", RIJECI, GODINA, GRAD, ORGANIZATOR, TRAJANJE));
		cekajIzuzetak("Rijeci", () -> new Seminar(NAZIV, PREDAVACI, "", GODINA, GRAD, ORGANIZATOR, TRAJANJE));
		cekajIzuzetak("Grad", () -> new Seminar(NAZIV, PREDAVACI, RIJECI, GODINA, "", ORGANIZATOR, TRAJANJE));
		cekajIzuzetak("Organizator", () -> new Seminar(NAZIV, PREDAVACI, RIJECI, GODINA, GRAD, "", TRAJANJE));
		cekajIzuzetak("Godina", () -> new Seminar(NAZIV, PREDAVACI, RIJECI, 1999, GRAD, ORGANIZATOR, TRAJANJE));
		cekajIzuzetak("Trajanje", () -> new Seminar(NAZIV, PREDAVACI, RIJECI, GODINA, GRAD, ORGANIZATOR, 0));
	}

	private static void testKoeficijenta() {
		provjeri("Koeficijent[1.0]", Seminar.getTezinskiKoeficijent() == 1.0);
		Seminar.setTezinskiKoeficijent(3.5);
		provjeri("Koeficijent[3.5]", Seminar.getTezinskiKoeficijent() == 3.5);
		cekajIzuzetak("Koeficijent[-1.0]", () -> Seminar.setTezinskiKoeficijent(-1));
		cekajIzuzetak("Koeficijent[NaN]", () -> Seminar.setTezinskiKoeficijent(Double.NaN));
		Seminar.setTezinskiKoeficijent(1.0);
		provjeri("Koeficijent[1.0]", Seminar.getTezinskiKoeficijent() == 1.0);
	}

	private static void testKoeficijenata() {
		Seminar s = new Seminar(NAZIV, "Marko Markovic, Ana Anic, Petar Petrovic, Ivan Ivanovic", RIJECI, GODINA, GRAD,
				ORGANIZATOR, TRAJANJE);
		Seminar.setTezinskiKoeficijent(2.0);
		provjeri("Marko", s.obracunajKoeficijentPredavaca("Marko Markovic") == 2.0);
		provjeri("Ana", s.obracunajKoeficijentPredavaca("Ana Anic") == 0.5);
		provjeri("Petar", s.obracunajKoeficijentPredavaca("Petar Petrovic") == 0.5);
		provjeri("Ivan", s.obracunajKoeficijentPredavaca("Ivan Ivanovic") == 2.0);
		provjeri("Jovan", s.obracunajKoeficijentPredavaca("Jovan Jovanovic") == 0.0);
		provjeri(" ana ", s.obracunajKoeficijentPredavaca(" ana anic ") == 0.5);
		cekajIzuzetak("Prazan", () -> s.obracunajKoeficijentPredavaca(""));
		Seminar.setTezinskiKoeficijent(1.0);
	}
}
