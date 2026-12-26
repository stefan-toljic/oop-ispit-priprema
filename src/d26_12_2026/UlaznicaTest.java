package d26_12_2026;

public class UlaznicaTest {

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
		Ulaznica u = new Ulaznica(" AB-123 ", 50, 30.0, 'A', false);
		provjeri("Sifra", u.getSifra().equals("AB/123"));
		provjeri("BrojSjedista", u.getBrojSjedista() == 50);
		provjeri("Cijena", u.getCijena() == 30.0);
		provjeri("Zona", u.getZona() == 'A');
		provjeri("Iskoriscena", !u.isIskoriscena());
	}

	private static void testSetera() {
		Ulaznica u = new Ulaznica("AB-123", 50, 30.0, 'A', false);
		u.setSifra("BC-234");
		u.setBrojSjedista(100);
		u.setCijena(50.0);
		u.setZona('B');
		u.setIskoriscena(true);
		provjeri("Sifra", u.getSifra().equals("BC/234"));
		provjeri("BrojSjedista", u.getBrojSjedista() == 100);
		provjeri("Cijena", u.getCijena() == 50.0);
		provjeri("Zona", u.getZona() == 'B');
		provjeri("Iskoriscena", u.isIskoriscena());
	}

	private static void testMetoda() {
		Ulaznica u = new Ulaznica("AB-123", 50, 50.0, 'A', false);
		provjeri("IzracunataCijena", u.izracunajCijenu(50) == 25.0);
		try {
			u.izracunajCijenu(-50);
			provjeri("Izuzetak", false);
		} catch (IllegalArgumentException e) {
			provjeri(e.getMessage(), true);
		}
		provjeri("Vazeca", u.isVazeca());
		u.setIskoriscena(true);
		provjeri("Vazeca", !u.isVazeca());
	}

	private static void testIzuzetaka(String sifra, int brojSjedista, double cijena, char zona, boolean iskoriscena) {
		try {
			new Ulaznica(sifra, brojSjedista, cijena, zona, iskoriscena);
			provjeri("Izuzetak", false);
		} catch (IllegalArgumentException e) {
			provjeri(e.getMessage(), true);
		}
	}

	private static void testIzuzetaka() {
		testIzuzetaka("", 50, 30.0, 'A', false);
		testIzuzetaka("AB-123", 0, 30.0, 'A', false);
		testIzuzetaka("AB-123", 50, -5, 'A', false);
		testIzuzetaka("AB-123", 50, 30.0, 'D', false);
	}
}
