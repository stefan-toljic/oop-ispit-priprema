package d26_12_2026;

public class RezervacijaTest {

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
		Rezervacija r = new Rezervacija(" A_001 ", 2, 15.0, 'S', false);
		provjeri("Sifra", r.getSifra().equals("A-001"));
		provjeri("BrojGostiju", r.getBrojGostiju() == 2);
		provjeri("CijenaPoNoci", r.getCijenaPoNoci() == 15.0);
		provjeri("TipSobe", r.getTipSobe() == 'S');
		provjeri("Otkazana", !r.isOtkazana());
	}
	
	private static void testSetera() {
		Rezervacija r = new Rezervacija(" A_001 ", 2, 15.0, 'S', false);
		r.setSifra(" B_002 ");
		r.setBrojGostiju(4);
		r.setCijenaPoNoci(20.0);
		r.setTipSobe('D');
		r.setOtkazana(true);
		provjeri("Sifra", r.getSifra().equals("B-002"));
		provjeri("BrojGostiju", r.getBrojGostiju() == 4);
		provjeri("CijenaPoNoci", r.getCijenaPoNoci() == 20.0);
		provjeri("TipSobe", r.getTipSobe() == 'D');
		provjeri("Otkazana", r.isOtkazana());
	}
	
	private static void testMetoda() {
		Rezervacija r = new Rezervacija(" A_001 ", 2, 15.0, 'S', false);
		provjeri("IzracunataCijena", r.izracunajCijenu(10) == 150.0);
		try {
			r.izracunajCijenu(0);
			provjeri("Izuzetak", false);
		} catch (IllegalArgumentException e) {
			provjeri(e.getMessage(), true);
		}
		provjeri("NijeOtkazana", r.isAktivna());
		r.setOtkazana(true);
		provjeri("JesteOtkazana", !r.isAktivna());
	}
	
	private static void testIzuzetaka(String sifra, int brojGostiju, double cijenaPoNoci, char tipSobe, boolean otkazana) {
		try {
			new Rezervacija(sifra, brojGostiju, cijenaPoNoci, tipSobe, otkazana);
			provjeri("Izuzetak", false);
		} catch (IllegalArgumentException e) {
			provjeri(e.getMessage(), true);
		}
	}
	
	private static void testIzuzetaka() {
		testIzuzetaka("  ", 2, 15.0, 'S', false);
		testIzuzetaka(" A_001 ", -5, 15.0, 'S', false);
		testIzuzetaka(" A_001 ", 2, -5, 'S', false);
		testIzuzetaka(" A_001 ", 2, 15.0, 'Z', false);
	}
}
