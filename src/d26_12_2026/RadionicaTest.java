package d26_12_2026;

public class RadionicaTest {

	public static void main(String args[]) {
		testKonstruktora();
		System.out.println("---");
		testSetera();
		System.out.println("---");
		testMetoda();
		System.out.println("---");
		testIzuzetaka();
	}

	private static void provjeri(String naziv, boolean uslov) {
		System.out.println(naziv + ": " + (uslov ? "PASS" : "FAIL"));
	}

	private static void testKonstruktora() {
		Radionica r = new Radionica(" Uvod u Swing ", " Ana Marković ", "JavaFX, Java, Swing", 2026, "Podgorica", 3);
		provjeri("Naziv", r.getNaziv().equals("Uvod u Swing"));
		provjeri("Predavaci", r.getPredavaci().equals("Ana Marković"));
		provjeri("KljucneRijeci", r.getKljucneRijeci().equals("JavaFX, Java, Swing"));
		provjeri("Godina", r.getGodina() == 2026);
		provjeri("Grad", r.getGrad().equals("Podgorica"));
		provjeri("RedniBroj", r.getRedniBroj() == 3);
	}

	private static void testSetera() {

	}

	private static void testMetoda() {
		Radionica r = new Radionica(" Uvod u Swing ", " Ana Marković ", "JavaFX, Java, Swing", 2026, "Podgorica", 3);
		provjeri("KljucnaRijecIma", r.imaKljucnuRijec(" java "));
		provjeri("KljucnaRijecNema", !r.imaKljucnuRijec(" AI "));
		provjeri("FormatirajStil1", r.formatiraj(1).equals("Ana Marković. Uvod u Swing. 3. izdanje, Podgorica, 2026."));
		provjeri("FormatirajStil2",
				r.formatiraj(2).equals("Ana Marković (2026), \"Uvod u Swing\", Podgorica (3. izdanje)."));
		try {
			r.formatiraj(0);
			provjeri("Izuzetak", false);
		} catch (IllegalArgumentException e) {
			provjeri(e.getMessage(), true);
		}
	}

	private static void testIzuzetaka(String naziv, String predavaci, String kljucneRijeci, int godina, String grad,
			int redniBroj) {
		try {
			new Radionica(naziv, predavaci, kljucneRijeci, godina, grad, redniBroj);
			provjeri("Izuzetak", false);
		} catch (IllegalArgumentException e) {
			provjeri(e.getMessage(), true);
		}
	}

	private static void testIzuzetaka() {
		testIzuzetaka("  ", " Ana Marković ", "JavaFX, Java, Swing", 2026, "Podgorica", 3);
		testIzuzetaka(" Uvod u Swing ", "  ", "JavaFX, Java, Swing", 2026, "Podgorica", 3);
		testIzuzetaka(" Uvod u Swing ", " Ana Marković ", "  ", 2026, "Podgorica", 3);
		testIzuzetaka(" Uvod u Swing ", " Ana Marković ", "JavaFX, Java, Swing", 1900, "Podgorica", 3);
		testIzuzetaka(" Uvod u Swing ", " Ana Marković ", "JavaFX, Java, Swing", 2026, "  ", 3);
		testIzuzetaka(" Uvod u Swing ", " Ana Marković ", "JavaFX, Java, Swing", 2026, "Podgorica", -5);
	}
}
