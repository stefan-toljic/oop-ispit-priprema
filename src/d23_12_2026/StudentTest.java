package d23_12_2026;

public class StudentTest {

	public static void main(String args[]) {
		testKonstruktora();
		testIzuzetaka();
		testMetoda();
	}
	
	private static void provjeri(String naziv, boolean uslov) {
		System.out.println(naziv + ": " + (uslov ? "PASS" : "FAIL"));
	}
	
	private static void testKonstruktora() {
		Student s = new Student("Stefan T", "25-114", 27.5, 65);
		provjeri("Ime", s.getImePrezime().equals("Stefan T"));
		provjeri("Indeks", s.getIndeks().equals("25-114"));
		provjeri("Kolokvijum", s.getKolokvijum() == 27.5);
		provjeri("Ispit", s.getIspit() == 65);
	}
	
	private static void testIzuzetaka() {
		try {
			new Student("Stefan T", "25-114", -5, 65);
			provjeri("Neispravan kolokvijum", false);
		} catch (IllegalArgumentException e) {
			provjeri("Neispravan kolokvijum", true);
		}
	}
	
	private static void testMetoda() {
		Student s = new Student("Stefan T", "25-114", 27.5, 65);
		provjeri("Ukupno", s.getUkupnoBodova() == 92.5);
		provjeri("Ocjena", s.getOcjena().equals("A"));
		provjeri("Polozio", s.isPolozio());
	}
}
