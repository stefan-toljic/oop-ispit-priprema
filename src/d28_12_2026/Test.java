package d28_12_2026;

import d27_12_2026.Seminar;

public class Test {

	public static final String NAZIV = " Obrada podataka u Javi ";
	public static final String PREDAVACI = " Lejla Hadzic, Marko Vukovic ";
	public static final String RIJEC = " Java, Swing ";
	public static final String GRAD = " Niksic ";
	public static final String ORGANIZATOR = " Centar za obuku ";
	public static final int GODINA = 2027;
	public static final int TRAJANJE = 6;

	public static void main(String args[]) {
		Seminar s = new Seminar(NAZIV, PREDAVACI, RIJEC, GRAD, ORGANIZATOR, GODINA, TRAJANJE);
		String s1 = "Lejla Hadzic, Marko Vukovic. Obrada podataka u Javi. Centar za obuku, Niksic, 2027. Trajanje: 6 h.";
		String s1b = s1 + " ";
		String s2 = "Lejla Hadzic, Marko Vukovic (2027), \"Obrada podataka u Javi\", Centar za obuku - Niksic (6 h).";
		String s2b = s2 + " ";
		provjeriTekst("Stil1", s.formatiraj(1), s1);
		provjeriTekst("Stil1b", s.formatiraj(1), s1b);
		provjeriTekst("Stil2", s.formatiraj(2), s2);
		provjeriTekst("Stil2b", s.formatiraj(2), s2b);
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
}
