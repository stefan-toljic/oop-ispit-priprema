package d31_12_2026_sim2;

public class Test {

	public static final String RAD = " Morske struje ";
	public static final String AUTORI = " Ana Savic, Ivan Mitrovic ";
	public static final String RIJECI = " Rijec1, Rijec2 ";
	public static final int GODINA = 2025;
	public static final String SIMPOZIJUM = " Dani nauke ";
	public static final String MJESTO = " Bar ";
	public static final String ORGANIZATOR = " Ministarstvo ";
	public static final int BROJ = 14;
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
		SimpozijumskiRad s = new SimpozijumskiRad(RAD, AUTORI, RIJECI, GODINA, SIMPOZIJUM, MJESTO, ORGANIZATOR, BROJ);
		provjeri("RAD", s.getNazivRada().equals(RAD.trim()));
		provjeri("AUTORI", s.getListaAutora().equals(AUTORI.trim()));
		provjeri("RIJECI", s.getKljucneRijeci().equals(RIJECI.trim()));
		provjeri("SIMPOZIJUM", s.getNazivSimpozijuma().equals(SIMPOZIJUM.trim()));
		provjeri("MJESTO", s.getMjestoOdrzavanja().equals(MJESTO.trim()));
		provjeri("ORGANIZATOR", s.getOrganizator().equals(ORGANIZATOR.trim()));
		provjeri("GODINA", s.getGodinaObjave() == GODINA);
		provjeri("BROJ", s.getBrojSimpozijuma() == BROJ);
	}

	private static void testIzuzetaka() {
		cekajIzuzetak("RAD",
				() -> new SimpozijumskiRad("", AUTORI, RIJECI, GODINA, SIMPOZIJUM, MJESTO, ORGANIZATOR, BROJ));
		cekajIzuzetak("AUTORI",
				() -> new SimpozijumskiRad(RAD, "", RIJECI, GODINA, SIMPOZIJUM, MJESTO, ORGANIZATOR, BROJ));
		cekajIzuzetak("RIJECI",
				() -> new SimpozijumskiRad(RAD, AUTORI, "", GODINA, SIMPOZIJUM, MJESTO, ORGANIZATOR, BROJ));
		cekajIzuzetak("SIMPOZIJUM",
				() -> new SimpozijumskiRad(RAD, AUTORI, RIJECI, GODINA, "", MJESTO, ORGANIZATOR, BROJ));
		cekajIzuzetak("MJESTO",
				() -> new SimpozijumskiRad(RAD, AUTORI, RIJECI, GODINA, SIMPOZIJUM, "", ORGANIZATOR, BROJ));
		cekajIzuzetak("ORGANIZATOR",
				() -> new SimpozijumskiRad(RAD, AUTORI, RIJECI, GODINA, SIMPOZIJUM, MJESTO, "", BROJ));
		cekajIzuzetak("GODINA",
				() -> new SimpozijumskiRad(RAD, AUTORI, RIJECI, 0, SIMPOZIJUM, MJESTO, ORGANIZATOR, BROJ));
		cekajIzuzetak("BROJ",
				() -> new SimpozijumskiRad(RAD, AUTORI, RIJECI, GODINA, SIMPOZIJUM, MJESTO, ORGANIZATOR, 0));
		cekajIzuzetak("ImenaBez", () -> new SimpozijumskiRad(RAD, "Ana Anic, Boric", RIJECI, GODINA, SIMPOZIJUM, MJESTO,
				ORGANIZATOR, BROJ));
		cekajIzuzetak("Brojke",
				() -> new SimpozijumskiRad(RAD, "Ana Anic123", RIJECI, GODINA, SIMPOZIJUM, MJESTO, ORGANIZATOR, BROJ));
	}

	private static void testMetoda() {
		SimpozijumskiRad s = new SimpozijumskiRad(RAD, AUTORI, RIJECI, GODINA, SIMPOZIJUM, MJESTO, ORGANIZATOR, BROJ);
		provjeri("RijecIma", s.sadrziKljucnuRijec(" rijec1 "));
		provjeri("RijecDio", !s.sadrziKljucnuRijec(" rij "));
		cekajIzuzetak("RijecPrazna", () -> s.sadrziKljucnuRijec(" "));
		provjeriTekst("Stil1", s.formatirajZapisRada(1),
				"Ana Savic, Ivan Mitrovic. Morske struje. 14. Dani nauke, Bar, 2025.");
		provjeriTekst("Stil2", s.formatirajZapisRada(2),
				"Ana Savic, Ivan Mitrovic (2025), \"Morske struje\", Dani nauke (14), Bar.");
		cekajIzuzetak("Stil0", () -> s.formatirajZapisRada(0));
		provjeriTekst("ToString", s.toString(),
				"SimpozijumskiRad[nazivRada=Morske struje, listaAutora=Ana Savic, Ivan Mitrovic, kljucneRijeci=Rijec1, Rijec2, godinaObjave=2025, nazivSimpozijuma=Dani nauke, mjestoOdrzavanja=Bar, organizator=Ministarstvo, brojSimpozijuma=14]");
	}

	private static void testKoeficijenata() {
		// VALIDACIJA
		provjeri("K=1.0", SimpozijumskiRad.getTezinskiKoeficijentSimpozijuma() == 1.0);
		SimpozijumskiRad.setTezinskiKoeficijentSimpozijuma(3.5);
		provjeri("K=3.5", SimpozijumskiRad.getTezinskiKoeficijentSimpozijuma() == 3.5);
		cekajIzuzetak("K=-1.0", () -> SimpozijumskiRad.setTezinskiKoeficijentSimpozijuma(-1.0));
		cekajIzuzetak("K=NaN", () -> SimpozijumskiRad.setTezinskiKoeficijentSimpozijuma(Double.NaN));
		SimpozijumskiRad.setTezinskiKoeficijentSimpozijuma(1.0);
		provjeri("K=1.0", SimpozijumskiRad.getTezinskiKoeficijentSimpozijuma() == 1.0);
		System.out.println("---");
		// IZRACUNAVANJE
		SimpozijumskiRad s = new SimpozijumskiRad(RAD, "Ana Anic, Borko Boric, Cane Canovic", RIJECI, GODINA,
				SIMPOZIJUM, MJESTO, ORGANIZATOR, BROJ);
		SimpozijumskiRad.setTezinskiKoeficijentSimpozijuma(3.0);
		String[] a = { "Ana Anic", "Borko Boric", "Cane Canovic", " ana anic ", "Daris Daric" };
		double[] k = { 3.0, 1.0, 3.0, 3.0, 0.0 };
		for (int i = 0; i < a.length; i++)
			provjeri(a[i], s.obracunajKoeficijentAutora(a[i]) == k[i]);
		cekajIzuzetak("AutorNull", () -> s.obracunajKoeficijentAutora(null));
		SimpozijumskiRad.setTezinskiKoeficijentSimpozijuma(1.0);
	}

	private static void testPretrage() {
		NaucniPrilog[] ulaz = {
				new SimpozijumskiRad(RAD, AUTORI, "Rijec1, Rijec2", GODINA, SIMPOZIJUM, MJESTO, ORGANIZATOR, BROJ),
				new SimpozijumskiRad(RAD, AUTORI, "Rijec3, Rijec4", GODINA, SIMPOZIJUM, MJESTO, ORGANIZATOR, BROJ),
				new SimpozijumskiRad(RAD, AUTORI, "Rijec5, Rijec1", GODINA, SIMPOZIJUM, MJESTO, ORGANIZATOR, BROJ),
				null };
		NaucniPrilog[] izlaz = NaucniPrilog.pretrazi(ulaz, " rijec1 ");
		provjeri("Broj", izlaz.length == 2);
		provjeri("Prvi", izlaz.length > 0 && izlaz[0] == ulaz[0]);
		provjeri("Drugi", izlaz.length > 1 && izlaz[1] == ulaz[2]);
		provjeri("NizPrazna", NaucniPrilog.pretrazi(new NaucniPrilog[0], " rijec1 ").length == 0);
		provjeri("RijecNema", NaucniPrilog.pretrazi(ulaz, " random ").length == 0);
		cekajIzuzetak("NizNull", () -> NaucniPrilog.pretrazi(null, " rijec1 "));
		cekajIzuzetak("RijecNull", () -> NaucniPrilog.pretrazi(ulaz, null));
		cekajIzuzetak("RijecPrazna", () -> NaucniPrilog.pretrazi(ulaz, " "));
	}
}
