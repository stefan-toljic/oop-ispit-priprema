package d31_12_2026;

public class Validacija1 {

	private String listaAutora;
	private static int cnt = 1;

	public static void main(String args[]) {
		testValidacije();
	}

	public String getListaAutora() {
		return listaAutora;
	}

	public void setListaAutora(String listaAutora) {
		if (listaAutora == null || listaAutora.isBlank())
			throw new IllegalArgumentException("listaAutora: unos nije validan");
		for (String autor : listaAutora.split(",", -1)) {
			String[] imePrezime = autor.trim().split("\\s+");
			if (imePrezime.length < 2)
				throw new IllegalArgumentException("imePrezime: mora da ima ime i prezime");
			for (String rijec : imePrezime)
				if (!rijec.matches("[a-zA-Z]+"))
					throw new IllegalArgumentException("rijec: mora da ima samo slova");
		}
		this.listaAutora = listaAutora.trim();
	}

	private static void provjeri(String naziv, boolean uslov) {
		System.out.println(String.format("[%d] %s: %s", cnt++, naziv, uslov ? "PASS" : "FAIL"));
	}

	private static void cekajIzuzetak(String naziv, Runnable radnja) {
		try {
			radnja.run();
			provjeri(naziv, false);
		} catch (IllegalArgumentException e) {
			provjeri(naziv, true);
		}
	}

	private static void testValidacije() {
		Validacija1 v = new Validacija1();
		// DOBRI
		String[] good = { "Ana Anic", " Ana Anic, Marko Markovic ", "Ana Marija Anic", "Ana   Anic", "Ana\tAnic" };
		for (String g : good) {
			v.setListaAutora(g);
			provjeri(g, v.getListaAutora().equals(g.trim()));
		}
		// LOSI
		String[] bad = { "Ana", "Ana Anic, Marko", "Ana Anic,", ",Ana Anic", "Ana Anic,,Marko Markovic",
				"Ana Anic, ,Marko Markovic", "Ana Anic123", "123 456", "Ana @Anic", "", " ", null };
		String old = v.getListaAutora();
		for (String b : bad)
			cekajIzuzetak(b, () -> v.setListaAutora(b));
		provjeri("NemaIzmjene", old.equals(v.getListaAutora()));
	}
}
