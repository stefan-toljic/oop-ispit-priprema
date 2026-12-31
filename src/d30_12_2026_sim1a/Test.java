package d30_12_2026_sim1a;

public class Test {

	public static final String DJELO = " Tragovi mora ";
	public static final String AUTORI = " Ana Kostic, Luka Perovic ";
	public static final String TEHNIKE = " Tehnika1, Tehnika2 ";
	public static final int GODINA = 2024;
	public static final String IZLOZBA = " Jadranski salon ";
	public static final String MJESTO = " Kotor ";
	public static final String ORGANIZATOR = " Centar za kulturu ";
	public static final int BROJ = 8;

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
		System.out.println(naziv + ": " + (uslov ? "PASS" : "FAIL"));
	}

	private static void provjeriTekst(String naziv, String dobijeno, String ocekivano) {
		boolean ok = ocekivano.equals(dobijeno);
		provjeri(naziv, ok);
		if (!ok) {
			System.out.println("O: [" + ocekivano + "]");
			System.out.println("D: [" + dobijeno + "]");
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
		IzlozenoDjelo id = new IzlozenoDjelo(DJELO, AUTORI, TEHNIKE, GODINA, IZLOZBA, MJESTO, ORGANIZATOR, BROJ);
		provjeri("DJELO", id.getNazivDjela().equals(DJELO.trim()));
		provjeri("AUTORI", id.getListaAutora().equals(AUTORI.trim()));
		provjeri("TEHNIKE", id.getTehnike().equals(TEHNIKE.trim()));
		provjeri("IZLOZBA", id.getNazivIzlozbe().equals(IZLOZBA.trim()));
		provjeri("MJESTO", id.getMjestoOdrzavanja().equals(MJESTO.trim()));
		provjeri("ORGANIZATOR", id.getOrganizator().equals(ORGANIZATOR.trim()));
		provjeri("GODINA", id.getGodinaNastanka() == GODINA);
		provjeri("BROJ", id.getBrojIzlozbe() == BROJ);
	}

	private static void testIzuzetaka() {
		cekajIzuzetak("DJELO",
				() -> new IzlozenoDjelo("", AUTORI, TEHNIKE, GODINA, IZLOZBA, MJESTO, ORGANIZATOR, BROJ));
		cekajIzuzetak("AUTORI",
				() -> new IzlozenoDjelo(DJELO, "", TEHNIKE, GODINA, IZLOZBA, MJESTO, ORGANIZATOR, BROJ));
		cekajIzuzetak("TEHNIKE",
				() -> new IzlozenoDjelo(DJELO, AUTORI, "", GODINA, IZLOZBA, MJESTO, ORGANIZATOR, BROJ));
		cekajIzuzetak("IZLOZBA",
				() -> new IzlozenoDjelo(DJELO, AUTORI, TEHNIKE, GODINA, "", MJESTO, ORGANIZATOR, BROJ));
		cekajIzuzetak("MJESTO",
				() -> new IzlozenoDjelo(DJELO, AUTORI, TEHNIKE, GODINA, IZLOZBA, "", ORGANIZATOR, BROJ));
		cekajIzuzetak("ORGANIZATOR",
				() -> new IzlozenoDjelo(DJELO, AUTORI, TEHNIKE, GODINA, IZLOZBA, MJESTO, "", BROJ));
		cekajIzuzetak("GODINA", () -> new IzlozenoDjelo(DJELO, AUTORI, TEHNIKE, 0, IZLOZBA, MJESTO, ORGANIZATOR, BROJ));
		cekajIzuzetak("BROJ", () -> new IzlozenoDjelo(DJELO, AUTORI, TEHNIKE, GODINA, IZLOZBA, MJESTO, ORGANIZATOR, 0));
		cekajIzuzetak("SamoIme",
				() -> new IzlozenoDjelo(DJELO, "Ana Anic, Marko", TEHNIKE, GODINA, IZLOZBA, MJESTO, ORGANIZATOR, BROJ));
		cekajIzuzetak("Brojevi", () -> new IzlozenoDjelo(DJELO, "Ana Anic, Marko Markovic123", TEHNIKE, GODINA, IZLOZBA,
				MJESTO, ORGANIZATOR, BROJ));
	}

	private static void testMetoda() {
		IzlozenoDjelo id = new IzlozenoDjelo(DJELO, AUTORI, TEHNIKE, GODINA, IZLOZBA, MJESTO, ORGANIZATOR, BROJ);
		provjeri("TehnikaIma", id.imaTehniku(" tehnika2 "));
		provjeri("TehnikaDio", !id.imaTehniku(" teh "));
		cekajIzuzetak("TehnikaPrazna", () -> id.imaTehniku(" "));
		provjeriTekst("Stil1", id.formatirajZapisDjela(1),
				"Ana Kostic, Luka Perovic. Tragovi mora. 8. Jadranski salon, Kotor, 2024.");
		provjeriTekst("Stil2", id.formatirajZapisDjela(2),
				"Ana Kostic, Luka Perovic (2024), \"Tragovi mora\", Jadranski salon (8), Kotor.");
		cekajIzuzetak("Stil0", () -> id.formatirajZapisDjela(0));
		provjeriTekst("ToString", id.toString(),
				"IzlozenoDjelo[nazivDjela=Tragovi mora, listaAutora=Ana Kostic, Luka Perovic, tehnike=Tehnika1, Tehnika2, godinaNastanka=2024, nazivIzlozbe=Jadranski salon, mjestoOdrzavanja=Kotor, organizator=Centar za kulturu, brojIzlozbe=8]");
	}

	private static void testKoeficijenata() {
		// VALIDACIJA
		provjeri("K=1.0", IzlozenoDjelo.getTezinskiKoeficijentIzlozbe() == 1.0);
		IzlozenoDjelo.setTezinskiKoeficijentIzlozbe(3.5);
		provjeri("K=3.5", IzlozenoDjelo.getTezinskiKoeficijentIzlozbe() == 3.5);
		cekajIzuzetak("K=-1.0", () -> IzlozenoDjelo.setTezinskiKoeficijentIzlozbe(-1.0));
		cekajIzuzetak("K=NaN", () -> IzlozenoDjelo.setTezinskiKoeficijentIzlozbe(Double.NaN));
		// RACUNANJE
		System.out.println("---");
		IzlozenoDjelo.setTezinskiKoeficijentIzlozbe(4.0);
		IzlozenoDjelo id = new IzlozenoDjelo(DJELO, "Ana Anic, Bojan Bojanic, Ceca Cecic, David Davidovic", TEHNIKE,
				GODINA, IZLOZBA, MJESTO, ORGANIZATOR, BROJ);
		String[] autori = { "Ana Anic", "Bojan Bojanic", " ana anic ", "Ersan Ersanovic" };
		double[] koeficijenti = { 4.0, 1.0, 4.0, 0.0 };
		for (int i = 0; i < autori.length; i++)
			provjeri(autori[i], id.obracunajKoeficijentAutora(autori[i]) == koeficijenti[i]);
		cekajIzuzetak("AutorPrazan", () -> id.obracunajKoeficijentAutora(" "));
		IzlozenoDjelo.setTezinskiKoeficijentIzlozbe(1.0);
		provjeri("K=1.0", IzlozenoDjelo.getTezinskiKoeficijentIzlozbe() == 1.0);
	}

	private static void testPretrage() {
		UmjetnickoDjelo[] ulaz = {
				new IzlozenoDjelo(DJELO, AUTORI, "Tehnika1, Tehnika2", GODINA, IZLOZBA, MJESTO, ORGANIZATOR, BROJ),
				new IzlozenoDjelo(DJELO, AUTORI, "Tehnika3, Tehnika4", GODINA, IZLOZBA, MJESTO, ORGANIZATOR, BROJ),
				new IzlozenoDjelo(DJELO, AUTORI, "Tehnika5, Tehnika1", GODINA, IZLOZBA, MJESTO, ORGANIZATOR, BROJ),
				null };
		UmjetnickoDjelo[] izlaz = UmjetnickoDjelo.pretrazi(ulaz, " tehnika1 ");
		provjeri("Broj", izlaz.length == 2);
		provjeri("Prvi", izlaz.length > 0 && izlaz[0] == ulaz[0]);
		provjeri("Drugi", izlaz.length > 1 && izlaz[1] == ulaz[2]);
		provjeri("NizPrazan", UmjetnickoDjelo.pretrazi(new UmjetnickoDjelo[0], " tehnika1").length == 0);
		cekajIzuzetak("NizNull", () -> UmjetnickoDjelo.pretrazi(null, " tehnika1"));
		cekajIzuzetak("TehnikaNull", () -> UmjetnickoDjelo.pretrazi(ulaz, null));
		cekajIzuzetak("TehnikaPrazna", () -> UmjetnickoDjelo.pretrazi(ulaz, "  "));
		provjeri("TehnikaNema", UmjetnickoDjelo.pretrazi(ulaz, "TEST").length == 0);
	}
}
