package d26_12_2026;

public class VoziloTest {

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
		Vozilo v = new Vozilo(" pg ab 123 ", 4, 10.0, 'A', true);
		provjeri("Registracija", v.getRegistracija().equals("PG AB 123"));
		provjeri("BrojSjedista", v.getBrojSjedista() == 4);
		provjeri("CijenaPoDanu", v.getCijenaPoDanu() == 10.0);
		provjeri("Kategorija", v.getKategorija() == 'A');
		provjeri("Iznajmljeno", v.isIznajmljeno());
	}

	private static void testSetera() {
		Vozilo v = new Vozilo("01.01.2027.", 4, 10.0, 'A', true);
		v.setRegistracija("02.02.2027.");
		v.setBrojSjedista(6);
		v.setCijenaPoDanu(15.0);
		v.setKategorija('B');
		v.setIznajmljeno(false);
		provjeri("Registracija", v.getRegistracija().equals("02.02.2027."));
		provjeri("BrojSjedista", v.getBrojSjedista() == 6);
		provjeri("CijenaPoDanu", v.getCijenaPoDanu() == 15.0);
		provjeri("Kategorija", v.getKategorija() == 'B');
		provjeri("Iznajmljeno", !v.isIznajmljeno());
	}

	private static void testMetoda() {
		Vozilo v = new Vozilo("01.01.2027.", 4, 10.0, 'A', false);
		provjeri("Dostupno", v.isDostupno());
		v.setIznajmljeno(true);
		provjeri("Dostupno", !v.isDostupno());
		provjeri("IzracunataCijena", v.izracunajCijenu(10) == 100.0);
		try {
			v.izracunajCijenu(0);
			provjeri("Izuzetak", false);
		} catch (IllegalArgumentException e) {
			provjeri(e.getMessage(), true);
		}
	}

	private static void testIzuzetaka(String registracija, int brojSjedista, double cijenaPoDanu, char kategorija,
			boolean iznajmljeno) {
		try {
			new Vozilo(registracija, brojSjedista, cijenaPoDanu, kategorija, iznajmljeno);
			provjeri("Izuzetak", false);
		} catch (IllegalArgumentException e) {
			provjeri(e.getMessage(), true);
		}
	}

	private static void testIzuzetaka() {
		testIzuzetaka("", 4, 10.0, 'A', true);
		testIzuzetaka("R", 0, 10.0, 'A', true);
		testIzuzetaka("R", 4, 0, 'A', true);
		testIzuzetaka("R", 4, 10.0, 'D', true);
	}
}
