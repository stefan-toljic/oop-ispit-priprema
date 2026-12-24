package d24_12_2026;

public class StudentTest {

	public static void main(String args[]) {
		testKonstruktor();
		System.out.println("---");
		testSeteri();
		System.out.println("---");
		testMetodi();
		System.out.println("---");
		testIzuzeci();
	}

	private static void provjeri(String naziv, boolean uslov) {
		System.out.println(naziv + ": " + (uslov ? "PASS" : "FAIL"));
	}

	private static void testKonstruktor() {
		Student s = new Student("Marko Miljanov", "26-001", 30, 70);
		provjeri("ImePrezime", s.getImePrezime().equals("Marko Miljanov"));
		provjeri("Indeks", s.getIndeks().equals("26-001"));
		provjeri("Kolokvijum", s.getKolokvijum() == 30);
		provjeri("Ispit", s.getIspit() == 70);
	}

	private static void testSeteri() {
		Student s = new Student("Marko Miljanov", "26-001", 30, 70);
		s.setImePrezime("Vuk Micunovic");
		provjeri("ImePrezime", s.getImePrezime().equals("Vuk Micunovic"));
		s.setIndeks("26-002");
		provjeri("Indeks", s.getIndeks().equals("26-002"));
		s.setKolokvijum(25);
		provjeri("Kolokvijum", s.getKolokvijum() == 25);
		s.setIspit(55);
		provjeri("Ispit", s.getIspit() == 55);
	}

	private static void testMetodi() {
		Student s = new Student("Marko Miljanov", "26-001", 20, 30);
		provjeri("UkupnoBodova", s.getUkupnoBodova() == 50);
		provjeri("Ocjena", s.getOcjena().equals("E"));
		provjeri("Polozio", s.isPolozio());
		s.setIspit(29);
		provjeri("UkupnoBodova", s.getUkupnoBodova() == 49);
		provjeri("Ocjena", s.getOcjena().equals("F"));
		provjeri("Nije polozio", !s.isPolozio());
	}

	private static void testIzuzeci(String imePrezime, String indeks, double kolokvijum, double ispit) {
		try {
			new Student(imePrezime, indeks, kolokvijum, ispit);
			provjeri("Izuetak", false);
		} catch (IllegalArgumentException e) {
			provjeri(e.getMessage(), true);
		}
	}
	
	private static void testIzuzeci() {
		testIzuzeci("", "01", 25, 50);
		testIzuzeci("I P", "", 25, 50);
		testIzuzeci("I P", "01", -1, 50);
		testIzuzeci("I P", "01", 25, 71);
	}
}
