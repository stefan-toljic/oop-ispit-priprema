package d25_12_2026;

public class ProizvodTest {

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
		Proizvod p = new Proizvod("Jogurt", 20.0, 100);
		provjeri("Naziv", p.getNaziv().equals("Jogurt"));
		provjeri("Cijena", p.getCijena() == 20.0);
		provjeri("Kolicina", p.getKolicina() == 100);
	}
	
	private static void testSetera() {
		Proizvod p = new Proizvod("Jogurt", 20.0, 100);
		p.setNaziv("Voda");
		p.setCijena(10.0);
		p.setKolicina(50);
		provjeri("Naziv", p.getNaziv().equals("Voda"));
		provjeri("Cijena", p.getCijena() == 10.0);
		provjeri("Kolicina", p.getKolicina() == 50);
	}
	
	private static void testIzuzetaka(String naziv, double cijena, int kolicina) {
		try {
			new Proizvod(naziv, cijena, kolicina);
			provjeri("Izuzetak", false);
		} catch (IllegalArgumentException e) {
			provjeri(e.getMessage(), true);
		}
	}
	
	private static void testIzuzetaka() {
		testIzuzetaka("", 20.0, 100);
		testIzuzetaka("Jogurt", -1, 100);
		testIzuzetaka("Jogurt", 20.0, -1);
	}
	
	private static void testMetoda() {
		Proizvod p = new Proizvod("Jogurt", 20.0, 100);
		provjeri("UkupnaVrijednost", p.getUkupnaVrijednost() == 2000.0);
		provjeri("Dostupan", p.isDostupan());
		p.setKolicina(0);
		provjeri("UkupnaVrijednost", p.getUkupnaVrijednost() == 0.0);
		provjeri("Dostupan", !p.isDostupan());
	}
}
