package d31_12_2026_sim3;

public class Test {

	public static final String INOVACIJA = " Solarni krov ";
	public static final String INOVATORI = " Vuk Milic, Sara Popovic ";
	public static final String TEHNOLOGIJE = " Tehno1, Tehno2 ";
	public static final int GODINA = 2025;
	public static final String SAJAM = " Eko sajam ";
	public static final String MJESTO = " Kotor ";
	public static final String ORGANIZATOR = " Eko centar ";
	public static final int BROJ = 6;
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
		SajamskiEksponat se = new SajamskiEksponat(INOVACIJA, INOVATORI, TEHNOLOGIJE, GODINA, SAJAM, MJESTO,
				ORGANIZATOR, BROJ);
		provjeri("INOVACIJA", se.getNazivInovacije().equals(INOVACIJA.trim()));
		provjeri("INOVATORI", se.getListaInovatora().equals(INOVATORI.trim()));
		provjeri("TEHNOLOGIJE", se.getTehnologije().equals(TEHNOLOGIJE.trim()));
		provjeri("SAJAM", se.getNazivSajma().equals(SAJAM.trim()));
		provjeri("MJESTO", se.getMjestoOdrzavanja().equals(MJESTO.trim()));
		provjeri("ORGANIZATOR", se.getOrganizator().equals(ORGANIZATOR.trim()));
		provjeri("GODINA", se.getGodinaRazvoja() == GODINA);
		provjeri("BROJ", se.getBrojSajma() == BROJ);
	}

	private static void testIzuzetaka() {
		cekajIzuzetak("INOVACIJA",
				() -> new SajamskiEksponat("", INOVATORI, TEHNOLOGIJE, GODINA, SAJAM, MJESTO, ORGANIZATOR, BROJ));
		cekajIzuzetak("INOVATORI",
				() -> new SajamskiEksponat(INOVACIJA, "", TEHNOLOGIJE, GODINA, SAJAM, MJESTO, ORGANIZATOR, BROJ));
		cekajIzuzetak("TEHNOLOGIJE",
				() -> new SajamskiEksponat(INOVACIJA, "Ana Anic", "", GODINA, SAJAM, MJESTO, ORGANIZATOR, BROJ));
		cekajIzuzetak("SAJAM",
				() -> new SajamskiEksponat(INOVACIJA, "Ana Anic", TEHNOLOGIJE, GODINA, "", MJESTO, ORGANIZATOR, BROJ));
		cekajIzuzetak("MJESTO",
				() -> new SajamskiEksponat(INOVACIJA, "Ana Anic", TEHNOLOGIJE, GODINA, SAJAM, "", ORGANIZATOR, BROJ));
		cekajIzuzetak("ORGANIZATOR",
				() -> new SajamskiEksponat(INOVACIJA, "Ana Anic", TEHNOLOGIJE, GODINA, SAJAM, MJESTO, "", BROJ));
		cekajIzuzetak("GODINA",
				() -> new SajamskiEksponat(INOVACIJA, "Ana Anic", TEHNOLOGIJE, 0, SAJAM, MJESTO, ORGANIZATOR, BROJ));
		cekajIzuzetak("BROJ",
				() -> new SajamskiEksponat(INOVACIJA, "Ana Anic", TEHNOLOGIJE, GODINA, SAJAM, MJESTO, ORGANIZATOR, 0));
		cekajIzuzetak("ImenaBez", () -> new SajamskiEksponat(INOVACIJA, "Ana Anic, Boris", TEHNOLOGIJE, GODINA, SAJAM,
				MJESTO, ORGANIZATOR, BROJ));
		cekajIzuzetak("Brojevi", () -> new SajamskiEksponat(INOVACIJA, "Ana Anic123", TEHNOLOGIJE, GODINA, SAJAM,
				MJESTO, ORGANIZATOR, BROJ));
	}

	private static void testMetoda() {
		SajamskiEksponat se = new SajamskiEksponat(INOVACIJA, INOVATORI, TEHNOLOGIJE, GODINA, SAJAM, MJESTO,
				ORGANIZATOR, BROJ);
		provjeri("TehnoIma", se.imaTehnologiju(" tehno1 "));
		provjeri("TehnoDio", !se.imaTehnologiju(" teh "));
		cekajIzuzetak("TehnoPrazno", () -> se.imaTehnologiju(" "));
		provjeriTekst("Stil1", se.formatirajZapisEksponata(1),
				"Vuk Milic, Sara Popovic. Solarni krov (2025). 6. Eko sajam, Kotor. Organizator: Eko centar.");
		provjeriTekst("Stil2", se.formatirajZapisEksponata(2),
				"\"Solarni krov\" - Vuk Milic, Sara Popovic (2025), Eko sajam (6), Eko centar, Kotor.");
		cekajIzuzetak("Stil0", () -> se.formatirajZapisEksponata(0));
		provjeriTekst("ToString", se.toString(),
				"SajamskiEksponat[nazivInovacije=Solarni krov, listaInovatora=Vuk Milic, Sara Popovic, tehnologije=Tehno1, Tehno2, godinaRazvoja=2025, nazivSajma=Eko sajam, mjestoOdrzavanja=Kotor, organizator=Eko centar, brojSajma=6]");
	}

	private static void testKoeficijenata() {
		// VALIDACIJA
		provjeri("K=1.0", SajamskiEksponat.getTezinskiKoeficijentSajma() == 1.0);
		SajamskiEksponat.setTezinskiKoeficijentSajma(3.5);
		provjeri("K=3.5", SajamskiEksponat.getTezinskiKoeficijentSajma() == 3.5);
		cekajIzuzetak("K=-1.0", () -> SajamskiEksponat.setTezinskiKoeficijentSajma(-1.0));
		cekajIzuzetak("K=NaN", () -> SajamskiEksponat.setTezinskiKoeficijentSajma(Double.NaN));
		SajamskiEksponat.setTezinskiKoeficijentSajma(1.0);
		provjeri("K=1.0", SajamskiEksponat.getTezinskiKoeficijentSajma() == 1.0);
		System.out.println("---");
		// OBRACUNAVANJE
		SajamskiEksponat.setTezinskiKoeficijentSajma(3.0);
		SajamskiEksponat se = new SajamskiEksponat(INOVACIJA, "Ana Anic, Boris Boric, Cana Canic", TEHNOLOGIJE, GODINA,
				SAJAM, MJESTO, ORGANIZATOR, BROJ);
		String[] in = { "Ana Anic", "Boris Boric", "Cana Canic", "Daris Daric", " ana anic" };
		double[] ko = { 1.5, 0.75, 0.75, 0.0, 1.5 };
		for (int i = 0; i < in.length; i++)
			provjeri(in[i], se.obracunajKoeficijentInovatora(in[i]) == ko[i]);
		se.setListaInovatora("Ana Anic");
		provjeri("JedanInovator", se.obracunajKoeficijentInovatora("Ana Anic") == 3.0);
		cekajIzuzetak("PrazanTekst", () -> se.obracunajKoeficijentInovatora(" "));
		SajamskiEksponat.setTezinskiKoeficijentSajma(1.0);
	}

	private static void testPretrage() {
		Inovacija[] ulaz = {
				new SajamskiEksponat(INOVACIJA, INOVATORI, "Tehno1, Tehno2", GODINA, SAJAM, MJESTO, ORGANIZATOR, BROJ),
				new SajamskiEksponat(INOVACIJA, INOVATORI, "Tehno3, Tehno4", GODINA, SAJAM, MJESTO, ORGANIZATOR, BROJ),
				new SajamskiEksponat(INOVACIJA, INOVATORI, "Tehno5, Tehno1", GODINA, SAJAM, MJESTO, ORGANIZATOR, BROJ),
				null };
		Inovacija[] izlaz = Inovacija.pretrazi(ulaz, " tehno1 ", " tehno6 ");
		provjeri("Broj", izlaz.length == 2);
		provjeri("Prvi", izlaz.length > 0 && izlaz[0] == ulaz[0]);
		provjeri("Drugi", izlaz.length > 1 && izlaz[1] == ulaz[2]);
		provjeri("PrazanNiz", Inovacija.pretrazi(new Inovacija[0], " tehno1 ", " tehno6 ").length == 0);
		provjeri("TehnoBez", Inovacija.pretrazi(ulaz, " meme ", " lol ").length == 0);
		cekajIzuzetak("NizNull", () -> Inovacija.pretrazi(null, " tehno1 ", " tehno6 "));
		cekajIzuzetak("TehnoNull", () -> Inovacija.pretrazi(ulaz, null, null));
		cekajIzuzetak("TehnoPrazan", () -> Inovacija.pretrazi(ulaz, " ", " "));
	}
}
