package d26_12_2026;

public class Radionica1Test {

	public static final String NAZIV = " Obrada teksta ";
	public static final String PREDAVACI = " Lejla Hadzic ";
	public static final String RIJECI = " Java, Swing ";
	public static final int GODINA = 2027;
	public static final String GRAD = " Niksic ";
	public static final int BROJ = 12;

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

	private static void testKonstruktora() {
		Radionica1 r = new Radionica1(NAZIV, PREDAVACI, RIJECI, GODINA, GRAD, BROJ);
		provjeri("Naziv", r.getNaziv().equals(NAZIV.trim()));
		provjeri("Predavaci", r.getPredavaci().equals(PREDAVACI.trim()));
		provjeri("Rijeci", r.getKljucneRijeci().equals(RIJECI.trim()));
		provjeri("Godina", r.getGodina() == GODINA);
		provjeri("Grad", r.getGrad().equals(GRAD.trim()));
		provjeri("Broj", r.getRedniBroj() == 12);
	}

	private static void ocekujIzuzetak(String naziv, Runnable radnja) {
		try {
			radnja.run();
			provjeri(naziv, false);
		} catch (IllegalArgumentException e) {
			provjeri(naziv, true);
		}
	}

	private static void testMetoda() {
		Radionica1 r = new Radionica1(NAZIV, PREDAVACI, RIJECI, GODINA, GRAD, BROJ);
		provjeri("RijecIma", r.imaKljucnuRijec(" swing "));
		provjeri("RijecNema", !r.imaKljucnuRijec(" kamen "));
		ocekujIzuzetak("RijecNull", () -> r.imaKljucnuRijec(null));
		provjeri("Stil1", r.formatiraj(1).equals("Lejla Hadzic. Obrada teksta. 12. izdanje, Niksic, 2027."));
		provjeri("Stil2", r.formatiraj(2).equals("Lejla Hadzic (2027), \"Obrada teksta\", Niksic (12. izdanje)."));
		ocekujIzuzetak("Stil0", () -> r.formatiraj(0));
	}

	private static void testIzuzetaka() {
		ocekujIzuzetak("Naziv", () -> new Radionica1("", PREDAVACI, RIJECI, GODINA, GRAD, BROJ));
		ocekujIzuzetak("Predavaci", () -> new Radionica1(NAZIV, "", RIJECI, GODINA, GRAD, BROJ));
		ocekujIzuzetak("Rijeci", () -> new Radionica1(NAZIV, PREDAVACI, "", GODINA, GRAD, BROJ));
		ocekujIzuzetak("Godina", () -> new Radionica1(NAZIV, PREDAVACI, RIJECI, 0, GRAD, BROJ));
		ocekujIzuzetak("Grad", () -> new Radionica1(NAZIV, PREDAVACI, RIJECI, GODINA, "", BROJ));
		ocekujIzuzetak("Broj", () -> new Radionica1(NAZIV, PREDAVACI, RIJECI, GODINA, GRAD, 0));
	}
}
