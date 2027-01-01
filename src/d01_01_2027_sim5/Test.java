package d01_01_2027_sim5;

public class Test {

	private static int cnt = 1;

	public static final String PREDSTAVA = " Tihi trg ";
	public static final String GLUMCI = " Mila Jovic, Luka Babic ";
	public static final String OZNAKE = " Oznaka1, Oznaka2 ";
	public static final int GODINA = 2023;
	public static final String FESTIVAL = " Ljetnja scena ";
	public static final String GRAD = " Budva ";
	public static final String POZORISTE = " Teatar Most ";
	public static final int BROJ = 9;

	public static final String STIL_1 = "Tihi trg (2023). Mila Jovic, Luka Babic. Teatar Most, Budva. 9. Ljetnja scena.";
	public static final String STIL_2 = "Mila Jovic, Luka Babic, \"Tihi trg\", Ljetnja scena (9), Teatar Most - Budva, 2023.";
	public static final String TO_STRING = "Predstava[predstava=Tihi trg, glumci=Mila Jovic, Luka Babic, oznake=Oznaka1, Oznaka2, godina=2023, festival=Ljetnja scena, grad=Budva, pozoriste=Teatar Most, broj=9]";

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
		cnt = 1;
	}

	private static FestivalskaPredstava napravi(String glumci) {
		return new FestivalskaPredstava(PREDSTAVA, glumci, OZNAKE, GODINA, FESTIVAL, GRAD, POZORISTE, BROJ);
	}

	private static void provjeri(String naziv, boolean uslov) {
		System.out.println(String.format("[%d] %s: %s", cnt++, naziv, uslov ? "PASS" : "FAIL"));
	}

	private static void porediTekst(String naziv, String dobijeno, String ocekivano) {
		boolean ok = ocekivano.equals(dobijeno);
		provjeri(naziv, ok);
		if (!ok) {
			System.out.printf("O: [%s]\n", ocekivano);
			System.out.printf("D: [%s]\n", dobijeno);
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

	private static void testKonstruktora() { // 8
		FestivalskaPredstava f = napravi(GLUMCI);
		porediTekst("Predstava", f.getNazivPredstave(), PREDSTAVA.trim());
		porediTekst("Glumci", f.getListaGlumaca(), GLUMCI.trim());
		porediTekst("Oznake", f.getOznake(), OZNAKE.trim());
		porediTekst("Festival", f.getNazivFestivala(), FESTIVAL.trim());
		porediTekst("Grad", f.getGrad(), GRAD.trim());
		porediTekst("Pozoriste", f.getPozoriste(), POZORISTE.trim());
		provjeri("Godina", f.getGodinaPremijere() == GODINA);
		provjeri("Broj", f.getBrojFestivala() == BROJ);
	}

	private static void testIzuzetaka() { // 12
		FestivalskaPredstava f = napravi(GLUMCI);
		// OSNOVNO
		cekajIzuzetak("Predstava", () -> f.setNazivPredstave(null));
		cekajIzuzetak("Glumci", () -> f.setListaGlumaca(""));
		cekajIzuzetak("Oznake", () -> f.setOznake(" "));
		cekajIzuzetak("Festival", () -> f.setNazivFestivala(" "));
		cekajIzuzetak("Grad", () -> f.setGrad(""));
		cekajIzuzetak("Pozoriste", () -> f.setPozoriste(null));
		cekajIzuzetak("Godina", () -> f.setGodinaPremijere(0));
		cekajIzuzetak("Broj", () -> f.setBrojFestivala(0));
		// NAPREDNO
		cekajIzuzetak("BezPrezimena", () -> f.setListaGlumaca("Ana Anic, Boris"));
		cekajIzuzetak("Cifre", () -> f.setListaGlumaca("Ana Anic123"));
		cekajIzuzetak("Zarez", () -> f.setListaGlumaca("Ana Anic,"));
		cekajIzuzetak("PraznaStavka", () -> f.setOznake("Oznaka1,,Oznaka2"));
	}

	private static void testMetoda() { // 7
		FestivalskaPredstava f = napravi(GLUMCI);
		provjeri("GlumacIma", f.imaGlumca(" mila jovic "));
		provjeri("GlumacNema", !f.imaGlumca(" mila "));
		cekajIzuzetak("GlumacPrazno", () -> f.imaGlumca(" "));
		porediTekst("Stil1", f.formatirajZapisPredstave(1), STIL_1);
		porediTekst("Stil2", f.formatirajZapisPredstave(2), STIL_2);
		cekajIzuzetak("Stil0", () -> f.formatirajZapisPredstave(0));
		porediTekst("toString", f.toString(), TO_STRING);
	}

	private static void testKoeficijenata() { // 8
		// VALIDACIJA
		FestivalskaPredstava f = napravi("Ana Anic, Bane Banovic, Cane Canovic, Dara Daric");
		cekajIzuzetak("K=-1.0", () -> FestivalskaPredstava.setTezinskiKoeficijentFestivala(-1.0));
		cekajIzuzetak("K=NaN", () -> FestivalskaPredstava.setTezinskiKoeficijentFestivala(Double.NaN));
		FestivalskaPredstava.setTezinskiKoeficijentFestivala(4.0);
		provjeri("K=4.0", FestivalskaPredstava.getTezinskiKoeficijentFestivala() == 4.0);
		// RACUNANJE
		String[] g = { " ana anic ", "Bane Banovic", "Dara Daric", "Zvonko Zvonkovic" };
		double[] k = { 4.0, 1.0, 2.0, 0.0 };
		for (int i = 0; i < g.length; i++)
			provjeri(g[i], f.obracunajKoeficijentGlumca(g[i]) == k[i]);
		cekajIzuzetak("GlumacNull", () -> f.obracunajKoeficijentGlumca(null));
		FestivalskaPredstava.setTezinskiKoeficijentFestivala(1.0);
	}

	private static void testPretrage() { // 7
		ScenskoDjelo[] in = { napravi("Ab Ab, Bc Bc"), napravi("Cd Cd, De De"), napravi("Ef Ef, Ab Ab"), null };
		ScenskoDjelo[] out = ScenskoDjelo.pretrazi(in, " ab ab ");
		provjeri("Broj", out.length == 2);
		provjeri("Prvi", out.length > 0 && out[0] == in[0]);
		provjeri("Drugi", out.length > 1 && out[1] == in[2]);
		provjeri("Nepostojeci", ScenskoDjelo.pretrazi(in, " test ").length == 0);
		cekajIzuzetak("NizNull", () -> ScenskoDjelo.pretrazi(null, " ab ab "));
		cekajIzuzetak("GlumacNull", () -> ScenskoDjelo.pretrazi(in, null));
		cekajIzuzetak("GlumacPrazan", () -> ScenskoDjelo.pretrazi(in, ""));
	}
}
