package d31_12_2026_sim4;

public class Test {

	public static final String POGLAVLJE = " Pametne mreze ";
	public static final String AUTORI = " Iva Peric, Jovan Nikic ";
	public static final String OBLASTI = " Oblast1, Oblast2 ";
	public static final int GODINA = 2024;
	public static final String ZBORNIK = " Grad sutra ";
	public static final String IZDAVAC = " Forum ";
	public static final int PRVA = 35;
	public static final int POSLJEDNJA = 48;
	public static final String STIL1 = "Iva Peric, Jovan Nikic. Pametne mreze. U: Grad sutra, Forum, 2024, str. 35-48.";
	public static final String STIL2 = "Iva Peric, Jovan Nikic (2024), \"Pametne mreze\", Grad sutra, Forum (str. 35-48).";
	public static final String TO_STRING = String.format(
			"PoglavljeZbornika[poglavlje=%s, autori=%s, oblasti=%s, godina=%d, zbornik=%s, izdavac=%s, prvaStr=%d, posljStr=%d]",
			POGLAVLJE.trim(), AUTORI.trim(), OBLASTI.trim(), GODINA, ZBORNIK.trim(), IZDAVAC.trim(), PRVA, POSLJEDNJA);
	private static int cnt = 1;

	public static void main(String args[]) {
		testKonstruktora();
		System.out.println("---");
		testIzuzetaka();
		System.out.println("---");
		testMetoda();
		System.out.println("---");
		testKoeficijenata();
		System.out.println("---");
		testPretrage();
	}

	private static void provjeri(String naziv, boolean uslov) {
		System.out.println(String.format("[%d] %s: %s", cnt++, naziv, uslov ? "PASS" : "FAIL"));
	}

	private static void provjeriTekst(String naziv, String dobijeno, String ocekivano) {
		boolean ok = ocekivano.equals(dobijeno);
		provjeri(naziv, ok);
		if (!ok) {
			System.out.println(String.format("O: [%s]", ocekivano));
			System.out.println(String.format("D: [%s]", dobijeno));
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

	private static void testKonstruktora() {
		PoglavljeZbornika pz = new PoglavljeZbornika(POGLAVLJE, AUTORI, OBLASTI, GODINA, ZBORNIK, IZDAVAC, PRVA,
				POSLJEDNJA);
		provjeri("POGLAVLJE", pz.getNaslovPoglavlja().equals(POGLAVLJE.trim()));
		provjeri("AUTORI", pz.getListaAutora().equals(AUTORI.trim()));
		provjeri("OBLASTI", pz.getOblasti().equals(OBLASTI.trim()));
		provjeri("ZBORNIK", pz.getNazivZbornika().equals(ZBORNIK.trim()));
		provjeri("IZDAVAC", pz.getIzdavac().equals(IZDAVAC.trim()));
		provjeri("GODINA", pz.getGodinaIzdavanja() == GODINA);
		provjeri("PRVA", pz.getPrvaStrana() == PRVA);
		provjeri("POSLJEDNJA", pz.getPosljednjaStrana() == POSLJEDNJA);
	}

	private static void testIzuzetaka() {
		cekajIzuzetak("POGLAVLJE",
				() -> new PoglavljeZbornika("", AUTORI, OBLASTI, GODINA, ZBORNIK, IZDAVAC, PRVA, POSLJEDNJA));
		cekajIzuzetak("AUTORI",
				() -> new PoglavljeZbornika(POGLAVLJE, "", OBLASTI, GODINA, ZBORNIK, IZDAVAC, PRVA, POSLJEDNJA));
		cekajIzuzetak("OBLASTI",
				() -> new PoglavljeZbornika(POGLAVLJE, AUTORI, "", GODINA, ZBORNIK, IZDAVAC, PRVA, POSLJEDNJA));
		cekajIzuzetak("ZBORNIK",
				() -> new PoglavljeZbornika(POGLAVLJE, AUTORI, OBLASTI, GODINA, "", IZDAVAC, PRVA, POSLJEDNJA));
		cekajIzuzetak("IZDAVAC",
				() -> new PoglavljeZbornika(POGLAVLJE, AUTORI, OBLASTI, GODINA, ZBORNIK, "", PRVA, POSLJEDNJA));
		cekajIzuzetak("GODINA",
				() -> new PoglavljeZbornika(POGLAVLJE, AUTORI, OBLASTI, 0, ZBORNIK, IZDAVAC, PRVA, POSLJEDNJA));
		cekajIzuzetak("PRVA",
				() -> new PoglavljeZbornika(POGLAVLJE, AUTORI, OBLASTI, GODINA, ZBORNIK, IZDAVAC, 0, POSLJEDNJA));
		cekajIzuzetak("POSLJEDNJA",
				() -> new PoglavljeZbornika(POGLAVLJE, AUTORI, OBLASTI, GODINA, ZBORNIK, IZDAVAC, PRVA, 0));
		cekajIzuzetak("ImeNema",
				() -> new PoglavljeZbornika(POGLAVLJE, "Ana Anic, Boric", OBLASTI, GODINA, ZBORNIK, IZDAVAC, PRVA, POSLJEDNJA));
		cekajIzuzetak("Brojevi",
				() -> new PoglavljeZbornika(POGLAVLJE, "Ana Anic123", OBLASTI, GODINA, ZBORNIK, IZDAVAC, PRVA, POSLJEDNJA));
	}

	private static void testMetoda() {
		PoglavljeZbornika pz = new PoglavljeZbornika(POGLAVLJE, AUTORI, OBLASTI, GODINA, ZBORNIK, IZDAVAC, PRVA,
				POSLJEDNJA);
		provjeri("ImaOblast", pz.sadrziOblast(" oblast1 "));
		provjeri("DioOblasti", !pz.sadrziOblast(" obl "));
		cekajIzuzetak("PraznaOblast", () -> pz.sadrziOblast(" "));
		provjeriTekst("Stil1", pz.formatirajZapisPoglavlja(1), STIL1);
		provjeriTekst("Stil2", pz.formatirajZapisPoglavlja(2), STIL2);
		cekajIzuzetak("Stil0", () -> pz.formatirajZapisPoglavlja(0));
		provjeriTekst("ToString", pz.toString(), TO_STRING);
	}

	private static void testKoeficijenata() {
		// VALIDACIJA
		provjeri("K=1.0", PoglavljeZbornika.getTezinskiKoeficijentZbornika() == 1.0);
		PoglavljeZbornika.setTezinskiKoeficijentZbornika(2.0);
		provjeri("K=2.0", PoglavljeZbornika.getTezinskiKoeficijentZbornika() == 2.0);
		cekajIzuzetak("K=-1.0", () -> PoglavljeZbornika.setTezinskiKoeficijentZbornika(-1.0));
		cekajIzuzetak("K=NaN", () -> PoglavljeZbornika.setTezinskiKoeficijentZbornika(Double.NaN));
		PoglavljeZbornika.setTezinskiKoeficijentZbornika(1.0);
		provjeri("K=1.0", PoglavljeZbornika.getTezinskiKoeficijentZbornika() == 1.0);
		System.out.println("---");
		// AUTORI
		PoglavljeZbornika pz = new PoglavljeZbornika(POGLAVLJE, "Ana Anic, Boris Boric, Cane Canic", OBLASTI, GODINA,
				ZBORNIK, IZDAVAC, PRVA, POSLJEDNJA);
		PoglavljeZbornika.setTezinskiKoeficijentZbornika(3.0);
		String[] au = { "Ana Anic", "Boris Boric", "Cane Canic", " cane canic ", "Dara Daric" };
		double[] ko = { 1.0, 1.0, 3.0, 3.0, 0.0 };
		for (int i = 0; i < au.length; i++)
			provjeri(au[i], pz.obracunajKoeficijentAutora(au[i]) == ko[i]);
		cekajIzuzetak("Prazan", () -> pz.obracunajKoeficijentAutora(" "));
		pz.setListaAutora("Ana Anic");
		provjeri("Jedina", pz.obracunajKoeficijentAutora("Ana Anic") == 3.0);
		PoglavljeZbornika.setTezinskiKoeficijentZbornika(1.0);
	}

	private static void testPretrage() {
		StrucniTekst[] ulaz = {
				new PoglavljeZbornika(POGLAVLJE, AUTORI, "Obl1, Obl2", GODINA, ZBORNIK, IZDAVAC, PRVA, POSLJEDNJA),
				new PoglavljeZbornika(POGLAVLJE, AUTORI, "Obl3, Obl4", GODINA + 1, ZBORNIK, IZDAVAC, PRVA, POSLJEDNJA),
				new PoglavljeZbornika(POGLAVLJE, AUTORI, "Obl5, Obl1", GODINA, ZBORNIK, IZDAVAC, PRVA, POSLJEDNJA),
				new PoglavljeZbornika(POGLAVLJE, AUTORI, "Obl6, Obl1", GODINA + 1, ZBORNIK, IZDAVAC, PRVA, POSLJEDNJA), null };
		StrucniTekst[] izlaz = StrucniTekst.pretrazi(ulaz, " obl1 ", GODINA);
		provjeri("Size", izlaz.length == 2);
		provjeri("Prvi", izlaz.length > 0 && izlaz[0] == ulaz[0]);
		provjeri("Drugi", izlaz.length > 1 && izlaz[1] == ulaz[2]);
		provjeri("PrazanNiz", StrucniTekst.pretrazi(new StrucniTekst[0], " obl1 ", GODINA).length == 0);
		provjeri("NemaOblast", StrucniTekst.pretrazi(ulaz, " test ", GODINA).length == 0);
		cekajIzuzetak("NizNull", () -> StrucniTekst.pretrazi(null, " obl1 ", GODINA));
		cekajIzuzetak("OblastNull", () -> StrucniTekst.pretrazi(ulaz, null, GODINA));
		cekajIzuzetak("PraznaOblast", () -> StrucniTekst.pretrazi(ulaz, " ", GODINA));
	}
}
