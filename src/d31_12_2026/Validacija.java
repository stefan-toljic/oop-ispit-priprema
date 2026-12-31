package d31_12_2026;

public class Validacija {

	private String listaAutora;
	private static int cnt = 1;

	public static void main(String args[]) {
		Validacija va = new Validacija();
		String[] validni = { "Ana Anic", " Ana Anic, Marko Markovic", "Ana Marija Anic", "Ana   Anic", "Ana\tAnic" };
		String[] izuzetak = { "Ana", "Ana Anic, Marko", "Ana Anic,", ",Ana Anic", "Ana Anic,,Marko Markovic",
				"Ana Anic, ,Marko Markovic", "Ana Anic123", "123 456", "Ana @Anic", "", " ", null };
		for (String v : validni) {
			va.setListaAutora(v);
			provjeri(v, va.getListaAutora().equals(v.trim()));
		}
		System.out.println("---");
		for (String i : izuzetak)
			cekajIzuzetak(i, () -> va.setListaAutora(i));
		cnt = 1;
	}

	private static void provjeri(String naziv, boolean uslov) {
		System.out.println(String.format("[%d] ", cnt++) + naziv + ": " + (uslov ? "PASS" : "FAIL"));
	}

	private static void cekajIzuzetak(String naziv, Runnable radnja) {
		try {
			radnja.run();
			provjeri(naziv, false);
		} catch (IllegalArgumentException e) {
			provjeri(naziv, true);
		}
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
					throw new IllegalArgumentException("imePrezime: mora da ima samo slova");
		}
		this.listaAutora = listaAutora.trim();
	}
}
