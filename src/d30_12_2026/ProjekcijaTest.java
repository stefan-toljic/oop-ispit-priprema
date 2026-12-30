package d30_12_2026;

public class ProjekcijaTest {

	public static final String NAZIV = " Posljednji voz ";
	public static final String GLUMCI = " Marko Markovic, Ana Anic ";
	public static final String ZANROVI = " Drama, Akcija ";
	public static final int GODINA = 2025;
	public static final String BIOSKOP = " Cinema City ";
	public static final String GRAD = " Niksic ";
	public static final String ORGANIZATOR = " Film Art ";
	public static final int SALA = 4;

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
		boolean ok = dobijeno.equals(ocekivano);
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
		Projekcija p = new Projekcija(NAZIV, GLUMCI, ZANROVI, GODINA, BIOSKOP, GRAD, ORGANIZATOR, SALA);
		provjeri("NAZIV", p.getNazivFilma().equals(NAZIV.trim()));
		provjeri("GLUMCI", p.getListaGlumaca().equals(GLUMCI.trim()));
		provjeri("ZANROVI", p.getZanrovi().equals(ZANROVI.trim()));
		provjeri("BIOSKOP", p.getNazivBioskopa().equals(BIOSKOP.trim()));
		provjeri("GRAD", p.getGrad().equals(GRAD.trim()));
		provjeri("ORGANIZATOR", p.getOrganizator().equals(ORGANIZATOR.trim()));
		provjeri("GODINA", p.getGodinaIzlaska() == GODINA);
		provjeri("SALA", p.getBrojSale() == SALA);
	}

	private static void testIzuzetaka() {
		cekajIzuzetak("NAZIV", () -> new Projekcija("", GLUMCI, ZANROVI, GODINA, BIOSKOP, GRAD, ORGANIZATOR, SALA));
		cekajIzuzetak("GLUMCI", () -> new Projekcija(NAZIV, "", ZANROVI, GODINA, BIOSKOP, GRAD, ORGANIZATOR, SALA));
		cekajIzuzetak("ZANROVI", () -> new Projekcija(NAZIV, GLUMCI, "", GODINA, BIOSKOP, GRAD, ORGANIZATOR, SALA));
		cekajIzuzetak("BIOSKOP", () -> new Projekcija(NAZIV, GLUMCI, ZANROVI, GODINA, "", GRAD, ORGANIZATOR, SALA));
		cekajIzuzetak("GRAD", () -> new Projekcija(NAZIV, GLUMCI, ZANROVI, GODINA, BIOSKOP, "", ORGANIZATOR, SALA));
		cekajIzuzetak("ORGANIZATOR", () -> new Projekcija(NAZIV, GLUMCI, ZANROVI, GODINA, BIOSKOP, GRAD, "", SALA));
		cekajIzuzetak("GODINA", () -> new Projekcija(NAZIV, GLUMCI, ZANROVI, 1899, BIOSKOP, GRAD, ORGANIZATOR, SALA));
		cekajIzuzetak("SALA", () -> new Projekcija(NAZIV, GLUMCI, ZANROVI, GODINA, BIOSKOP, GRAD, ORGANIZATOR, 0));
	}

	private static void testMetoda() {
		Projekcija p = new Projekcija(NAZIV, GLUMCI, ZANROVI, GODINA, BIOSKOP, GRAD, ORGANIZATOR, SALA);
		provjeri("ZanrIma", p.imaZanr(" akcija "));
		provjeri("ZanrDio", !p.imaZanr(" akc "));
		cekajIzuzetak("ZanrPrazan", () -> p.imaZanr(" "));
		provjeriTekst("Stil1", p.formatiraj(1),
				"Marko Markovic, Ana Anic. Posljednji voz. Cinema City, Niksic, 2025. Sala: 4. Organizator: Film Art.");
		provjeriTekst("Stil2", p.formatiraj(2),
				"Marko Markovic, Ana Anic (2025), \"Posljednji voz\", Cinema City (4), Niksic - Film Art.");
		cekajIzuzetak("Stil0", () -> p.formatiraj(0));
		provjeriTekst("toString", p.toString(),
				"Projekcija[nazivFilma=Posljednji voz, listaGlumaca=Marko Markovic, Ana Anic, zanrovi=Drama, Akcija, godinaIzlaska=2025, nazivBioskopa=Cinema City, grad=Niksic, organizator=Film Art, brojSale=4]");
	}

	private static void testKoeficijenata() {
		// SETERI + VALIDACIJA
		provjeri("K=1.0", Projekcija.getTezinskiKoeficijent() == 1.0);
		Projekcija.setTezinskiKoeficijent(3.5);
		provjeri("K=3.5", Projekcija.getTezinskiKoeficijent() == 3.5);
		cekajIzuzetak("K=-1.0", () -> Projekcija.setTezinskiKoeficijent(-1.0));
		cekajIzuzetak("K=NaN", () -> Projekcija.setTezinskiKoeficijent(Double.NaN));
		Projekcija.setTezinskiKoeficijent(1.0);
		provjeri("K=1.0", Projekcija.getTezinskiKoeficijent() == 1.0);
		System.out.println("---");
		// GLUMCI + OBRACUN
		Projekcija.setTezinskiKoeficijent(4.0);
		String[] g = { "Marko Markovic", "Ana Anic", "Petar Petrovic", "Ivan Ivanovic", "Jovan Jovanovic",
				" ana anic " };
		double[] k = { 4.0, 1.0, 1.0, 2.0, 0.0, 1.0 };
		Projekcija p = new Projekcija(NAZIV, "Marko Markovic, Ana Anic, Petar Petrovic, Ivan Ivanovic", ZANROVI, GODINA,
				BIOSKOP, GRAD, ORGANIZATOR, SALA);
		for (int i = 0; i < g.length; i++)
			provjeri(g[i], p.obracunajKoeficijentGlumca(g[i]) == k[i]);
		cekajIzuzetak("Prazno", () -> p.obracunajKoeficijentGlumca(""));
		p.setListaGlumaca("Marko Markovic");
		provjeri("Jedini", p.obracunajKoeficijentGlumca("Marko Markovic") == 4.0);
		Projekcija.setTezinskiKoeficijent(1.0);
	}

	private static void testPretrage() {
		Film[] ulaz = { new Projekcija(NAZIV, GLUMCI, "Drama, Akcija", GODINA, BIOSKOP, GRAD, ORGANIZATOR, SALA),
				new Projekcija(NAZIV, GLUMCI, "Komedija, Melodrama", GODINA, BIOSKOP, GRAD, ORGANIZATOR, SALA),
				new Projekcija(NAZIV, GLUMCI, "Triler, Drama", GODINA, BIOSKOP, GRAD, ORGANIZATOR, SALA), null };
		Film[] izlaz = Film.pretrazi(ulaz, " drama ");
		provjeri("Broj", izlaz.length == 2);
		provjeri("Prvi", izlaz.length > 0 && izlaz[0] == ulaz[0]);
		provjeri("Drugi", izlaz.length > 1 && izlaz[1] == ulaz[2]);
		provjeri("Horor", Film.pretrazi(ulaz, "Horor").length == 0);
		provjeri("NizPrazan", Film.pretrazi(new Film[0], " drama ").length == 0);
		cekajIzuzetak("NizNull", () -> Film.pretrazi(null, " drama "));
		cekajIzuzetak("ZanrNull", () -> Film.pretrazi(ulaz, null));
		cekajIzuzetak("ZanrPrazan", () -> Film.pretrazi(ulaz, " "));
	}
}
