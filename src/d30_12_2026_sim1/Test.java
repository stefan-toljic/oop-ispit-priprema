package d30_12_2026_sim1;

public class Test {

	public static final String DJELO = " Tragovi mora ";
	public static final String AUTORI = " Ana Kostic, Luka Perovic ";
	public static final String TEHNIKE = " Tehnika1, Tehnika2 ";
	public static final int GODINA = 2024;
	public static final String IZLOZBA = " Jadranski salon ";
	public static final String MJESTO = " Kotor ";
	public static final String ORGANIZATOR = " Kulturni centar ";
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
		IzlozenoDjelo i = new IzlozenoDjelo(DJELO, AUTORI, TEHNIKE, GODINA, IZLOZBA, MJESTO, ORGANIZATOR, BROJ);
		provjeri("DJELO", i.getNazivDjela().equals(DJELO.trim()));
		provjeri("AUTORI", i.getListaAutora().equals(AUTORI.trim()));
		provjeri("TEHNIKE", i.getTehnike().equals(TEHNIKE.trim()));
		provjeri("IZLOZBA", i.getNazivIzlozbe().equals(IZLOZBA.trim()));
		provjeri("MJESTO", i.getMjestoOdrzavanja().equals(MJESTO.trim()));
		provjeri("ORGANIZATOR", i.getOrganizator().equals(ORGANIZATOR.trim()));
		provjeri("GODINA", i.getGodinaNastanka() == GODINA);
		provjeri("BROJ", i.getBrojIzlozbe() == BROJ);
	}

	private static void testIzuzetaka() {
		cekajIzuzetak("DJELO",
				() -> new IzlozenoDjelo("", AUTORI, TEHNIKE, GODINA, IZLOZBA, MJESTO, ORGANIZATOR, BROJ));
		cekajIzuzetak("AUTORI",
				() -> new IzlozenoDjelo(DJELO, "", TEHNIKE, GODINA, IZLOZBA, MJESTO, ORGANIZATOR, BROJ));
		cekajIzuzetak("BezPrezimena",
				() -> new IzlozenoDjelo(DJELO, "Ana Anic, Marko", TEHNIKE, GODINA, IZLOZBA, MJESTO, ORGANIZATOR, BROJ));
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
	}

	private static void testMetoda() {
		IzlozenoDjelo i = new IzlozenoDjelo(DJELO, AUTORI, TEHNIKE, GODINA, IZLOZBA, MJESTO, ORGANIZATOR, BROJ);
		provjeri("TehnikaIma", i.sadrziTehniku(" tehnika2 "));
		provjeri("TehnikaDio", !i.sadrziTehniku(" teh "));
		cekajIzuzetak("TehnikaPrazno", () -> i.sadrziTehniku(" "));
		provjeriTekst("Stil1", i.formatirajZapisDjela(1),
				"Ana Kostic, Luka Perovic. Tragovi mora. 8. Jadranski salon, Kotor, 2024.");
		provjeriTekst("Stil2", i.formatirajZapisDjela(2),
				"Ana Kostic, Luka Perovic (2024), \"Tragovi mora\", Jadranski salon (8), Kotor.");
		cekajIzuzetak("Stil0", () -> i.formatirajZapisDjela(0));
		provjeriTekst("toString", i.toString(),
				"IzlozenoDjelo[nazivDjela=Tragovi mora, listaAutora=Ana Kostic, Luka Perovic, tehnike=Tehnika1, Tehnika2, godinaNastanka=2024, nazivIzlozbe=Jadranski salon, mjestoOdrzavanja=Kotor, organizator=Kulturni centar, brojIzlozbe=8]");
	}

	private static void testKoeficijenata() {
		// SETERI + VALIDACIJA
		provjeri("K=1.0", IzlozenoDjelo.getTezinskiKoeficijentIzlozbe() == 1.0);
		IzlozenoDjelo.setTezinskiKoeficijentIzlozbe(3.5);
		provjeri("K=3.5", IzlozenoDjelo.getTezinskiKoeficijentIzlozbe() == 3.5);
		cekajIzuzetak("K=-1.0", () -> IzlozenoDjelo.setTezinskiKoeficijentIzlozbe(-1.0));
		cekajIzuzetak("K=NaN", () -> IzlozenoDjelo.setTezinskiKoeficijentIzlozbe(Double.NaN));
		IzlozenoDjelo.setTezinskiKoeficijentIzlozbe(1.0);
		provjeri("K=1.0", IzlozenoDjelo.getTezinskiKoeficijentIzlozbe() == 1.0);
		// AUTORI + OBRACUN
		System.out.println("---");
		IzlozenoDjelo.setTezinskiKoeficijentIzlozbe(4.0);
		IzlozenoDjelo id = new IzlozenoDjelo(DJELO, "Ana Anic, Boris Boric, Cane Canic, Dara Daric", TEHNIKE, GODINA,
				IZLOZBA, MJESTO, ORGANIZATOR, BROJ);
		String[] a = { "Ana Anic", "Boris Boric", "Cane Canic", "Dara Daric", " ana anic ", "Emil Emilic" };
		double[] k = { 4.0, 1.0, 1.0, 1.0, 4.0, 0.0 };
		for (int i = 0; i < a.length; i++)
			provjeri(a[i], id.obracunajKoeficijentAutora(a[i]) == k[i]);
		cekajIzuzetak("Prazno", () -> id.obracunajKoeficijentAutora(" "));
		IzlozenoDjelo.setTezinskiKoeficijentIzlozbe(1.0);
	}

	private static void testPretrage() {
		UmjetnickoDjelo[] ulaz = {
				new IzlozenoDjelo(DJELO, AUTORI, "Tehnika1, Tehnika2", GODINA, IZLOZBA, MJESTO, ORGANIZATOR, BROJ),
				new IzlozenoDjelo(DJELO, AUTORI, "Tehnika3, Tehnika4", GODINA, IZLOZBA, MJESTO, ORGANIZATOR, BROJ),
				new IzlozenoDjelo(DJELO, AUTORI, "Tehnika5, Tehnika1", GODINA, IZLOZBA, MJESTO, ORGANIZATOR, BROJ),
				null };
		UmjetnickoDjelo[] izlaz = UmjetnickoDjelo.pretrazi(ulaz, "tehnika1");
		provjeri("Broj", izlaz.length == 2);
		provjeri("Prvi", izlaz.length > 0 && izlaz[0] == ulaz[0]);
		provjeri("Drugi", izlaz.length > 1 && izlaz[1] == ulaz[2]);
		provjeri("TehnikaNema", UmjetnickoDjelo.pretrazi(ulaz, "Test").length == 0);
		provjeri("NizPrazan", UmjetnickoDjelo.pretrazi(new UmjetnickoDjelo[0], " tehnika1 ").length == 0);
		cekajIzuzetak("NizNull", () -> UmjetnickoDjelo.pretrazi(null, " tehnika1 "));
		cekajIzuzetak("TehnikaNull", () -> UmjetnickoDjelo.pretrazi(ulaz, null));
		cekajIzuzetak("TehnikaPrazna", () -> UmjetnickoDjelo.pretrazi(ulaz, " "));
	}
}
