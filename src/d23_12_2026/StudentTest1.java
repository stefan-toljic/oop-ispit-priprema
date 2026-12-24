package d23_12_2026;

public class StudentTest1 {

	public static void main(String[] args) {
		testKonstruktora();
		testMetoda();
		testSettera();
		testIzuzetaka();
	}

	private static void provjeri(String naziv, boolean uslov) {
		System.out.println(naziv + ": " + (uslov ? "PASS" : "FAIL"));
	}

	private static void testKonstruktora() {
		Student s = new Student("Marko", "01", 25, 50);
		// KONSTRUKTOR
		provjeri("Ime", s.getImePrezime().equals("Marko"));
		provjeri("Indeks", s.getIndeks().equals("01"));
		provjeri("Kolokvijum", s.getKolokvijum() == 25);
		provjeri("Ispit", s.getIspit() == 50);
	}

	private static void testMetoda() {
		Student s = new Student("Marko", "01", 25, 25);
		// DOBRO
		provjeri("Ukupno", s.getUkupnoBodova() == 50);
		provjeri("Ocjena", s.getOcjena().equals("E"));
		provjeri("Polozio", s.isPolozio());
		// LOSE
		s.setIspit(24);
		provjeri("Ukupno", s.getUkupnoBodova() == 49);
		provjeri("Ocjena", s.getOcjena().equals("F"));
		provjeri("Nije polozio", !s.isPolozio());
	}

	private static void testSettera() {
		Student s = new Student("Marko", "01", 25, 50);
		// IME_PREZIME
		s.setImePrezime("Petar");
		provjeri("Ime_Prezime", s.getImePrezime().equals("Petar"));
		// INDEKS
		s.setIndeks("02");
		provjeri("Indeks", s.getIndeks().equals("02"));
		// KOLOKVIJUM
		s.setKolokvijum(30);
		provjeri("Kolokvijum", s.getKolokvijum() == 30);
		// ISPIT
		s.setIspit(70);
		provjeri("Ispit", s.getIspit() == 70);
	}

	private static void testIzuzetaka(String ime, String indeks, double kolokvijum, double ispit) {
		try {
			new Student(ime, indeks, kolokvijum, ispit);
			provjeri("Izuzetak", false);
		} catch (IllegalArgumentException e) {
			provjeri(e.getMessage(), true);
		}
	}

	private static void testIzuzetaka() {
		/* IME_PREZIME */ testIzuzetaka("", "01", 25, 50);
		/* INDEKS */ testIzuzetaka("Marko", "", 25, 50);
		/* KOLOKVIJUM */ testIzuzetaka("Marko", "01", -1, 50);
		/* ISPIT */ testIzuzetaka("Marko", "01", 25, 71);
	}
}