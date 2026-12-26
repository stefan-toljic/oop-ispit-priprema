package d26_12_2026;

public class Radionica2Test {

	public static final String NAZIV = " Obrada teksta ";
	public static final String PREDAVACI = " Lejla Hadzic ";
	public static final String RIJECI = " Java, Swing ";
	public static final String GRAD = " Niksic ";
	public static final int GODINA = 2027;
	public static final int BROJ = 12;

	public static void main(String args[]) {
		testKonstruktora();
		System.out.println("---");
		testMetoda();
		System.out.println("---");
		testIzuzetaka();
		System.out.println("---");
		// Fale setter testovi...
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
		Radionica2 r = new Radionica2(NAZIV, PREDAVACI, RIJECI, GRAD, GODINA, BROJ);
		provjeri("Naziv", r.getNaziv().equals(NAZIV.trim()));
		provjeri("Predavaci", r.getPredavaci().equals(PREDAVACI.trim()));
		provjeri("Rijeci", r.getKljucneRijeci().equals(RIJECI.trim()));
		provjeri("Grad", r.getGrad().equals(GRAD.trim()));
		provjeri("Godina", r.getGodina() == GODINA);
		provjeri("Broj", r.getRedniBroj() == BROJ);
	}

	private static void testMetoda() {
		Radionica2 r = new Radionica2(NAZIV, PREDAVACI, RIJECI, GRAD, GODINA, BROJ);
		provjeri("RijecIma", r.imaKljucnuRijec(" swing "));
		provjeri("RijecNema", !r.imaKljucnuRijec(" swi "));
		cekajIzuzetak("RijecNull", () -> r.imaKljucnuRijec(null));
		provjeri("Stil1", r.formatiraj(1).equals("Lejla Hadzic. Obrada teksta. 12. izdanje, Niksic, 2027."));
		provjeri("Stil2", r.formatiraj(2).equals("Lejla Hadzic (2027), \"Obrada teksta\", Niksic (12. izdanje)."));
		cekajIzuzetak("Stil0", () -> r.formatiraj(0));
	}

	private static void testIzuzetaka() {
		cekajIzuzetak("Naziv", () -> new Radionica2(" ", PREDAVACI, RIJECI, GRAD, GODINA, BROJ));
		cekajIzuzetak("Predavaci", () -> new Radionica2(NAZIV, " ", RIJECI, GRAD, GODINA, BROJ));
		cekajIzuzetak("Rijeci", () -> new Radionica2(NAZIV, PREDAVACI, " ", GRAD, GODINA, BROJ));
		cekajIzuzetak("Grad", () -> new Radionica2(NAZIV, PREDAVACI, RIJECI, " ", GODINA, BROJ));
		cekajIzuzetak("Godina", () -> new Radionica2(NAZIV, PREDAVACI, RIJECI, GRAD, 0, BROJ));
		cekajIzuzetak("Broj", () -> new Radionica2(NAZIV, PREDAVACI, RIJECI, GRAD, GODINA, 0));
	}
}
