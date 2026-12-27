package d27_12_2026;

public class SeminarTest {

	public static final String NAZIV = " Obrada podataka u Javi ";
	public static final String PREDAVACI = " Lejla Hadzic, Marko Vukovic ";
	public static final String RIJECI = " Nizovi, Stringovi, Fajlovi ";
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
	}

	private static void provjeri(String naziv, boolean uslov) {
		System.out.println(naziv + ": " + (uslov ? "PASS" : "FAIL"));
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
		Seminar s = new Seminar(NAZIV, PREDAVACI, RIJECI, GRAD, ORGANIZATOR, GODINA, TRAJANJE);
		provjeri("Naziv", s.getNaziv().equals(NAZIV.trim()));
		provjeri("Predavaci", s.getPredavaci().equals(PREDAVACI.trim()));
		provjeri("Rijeci", s.getKljucneRijeci().equals(RIJECI.trim()));
		provjeri("Grad", s.getGrad().equals(GRAD.trim()));
		provjeri("Organizator", s.getOrganizator().equals(ORGANIZATOR.trim()));
		provjeri("Godina", s.getGodina() == GODINA);
		provjeri("Trajanje", s.getTrajanjeSati() == TRAJANJE);
	}

	private static void testMetoda() {
		Seminar s = new Seminar(NAZIV, PREDAVACI, RIJECI, GRAD, ORGANIZATOR, GODINA, TRAJANJE);
		provjeri("RijecIma", s.imaKljucnuRijec(" stringovi "));
		provjeri("RijecDio", !s.imaKljucnuRijec(" string "));
		cekajIzuzetak("RijecPrazna", () -> s.imaKljucnuRijec(""));
		provjeri("Stil1", s.formatiraj(1).equals(
				"Lejla Hadzic, Marko Vukovic. Obrada podataka u Javi. Centar za obuku, Niksic, 2027. Trajanje: 6 h."));
		provjeri("Stil2", s.formatiraj(2).equals(
				"Lejla Hadzic, Marko Vukovic (2027), \"Obrada podataka u Javi\", Centar za obuku - Niksic (6 h)."));
		cekajIzuzetak("Stil0", () -> s.formatiraj(0));
	}

	private static void testIzuzetaka() {
		cekajIzuzetak("Naziv", () -> new Seminar("", PREDAVACI, RIJECI, GRAD, ORGANIZATOR, GODINA, TRAJANJE));
		cekajIzuzetak("Predavaci", () -> new Seminar(NAZIV, "", RIJECI, GRAD, ORGANIZATOR, GODINA, TRAJANJE));
		cekajIzuzetak("Rijeci", () -> new Seminar(NAZIV, PREDAVACI, "", GRAD, ORGANIZATOR, GODINA, TRAJANJE));
		cekajIzuzetak("Grad", () -> new Seminar(NAZIV, PREDAVACI, RIJECI, "", ORGANIZATOR, GODINA, TRAJANJE));
		cekajIzuzetak("Organizator", () -> new Seminar(NAZIV, PREDAVACI, RIJECI, GRAD, "", GODINA, TRAJANJE));
		cekajIzuzetak("Godina", () -> new Seminar(NAZIV, PREDAVACI, RIJECI, GRAD, ORGANIZATOR, 1999, TRAJANJE));
		cekajIzuzetak("Trajanje", () -> new Seminar(NAZIV, PREDAVACI, RIJECI, GRAD, ORGANIZATOR, GODINA, 0));
	}
}
