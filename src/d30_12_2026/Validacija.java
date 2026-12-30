package d30_12_2026;

public class Validacija {

	private String listaAutora;

	public static void main(String args[]) {
		String imePrezime = " Ana Anic ";
		String trimmed = imePrezime.trim();
		String[] parts = trimmed.split("\\s+");
		int broj = parts.length;
		if (broj < 2)
			throw new IllegalArgumentException("imePrezime: mora da ima ime i prezime");
		System.out.println(imePrezime);
		System.out.println(trimmed);
		System.out.println(parts[0]);
		System.out.println(parts[1]);
		System.out.println(broj);
	}

	public String getListaAutora() {
		return listaAutora;
	}

	// 1. Razbijemo pomocu split(",", -1);
	// 2. Svaki string: A) trim();
	// 3. Svaki string: B) split("\\s+");
	// 4. Provjerimo da li novi niz ima 2+ elementa;
	// 5. *Svaki string => for petlja (napredna)*

	public void setListaAutora(String listaAutora) {
		if (listaAutora == null || listaAutora.isBlank())
			throw new IllegalArgumentException("listaAutora: unos nije validan");
		/* 1. */ String[] autori = listaAutora.split(",", -1);
		/* 2. */ for (String autor : autori) {
			/* 3. */ String imePrezime = autor.trim();
			/* 4. */ String[] dijelovi = imePrezime.split("\\s+");
			/* 5. */ if (dijelovi.length < 2)
				throw new IllegalArgumentException("autor: mora imati ime i prezime");
		}
		this.listaAutora = listaAutora.trim();
	}

	/*
	 * REGEX \s: whitespace karakter (razmak, tab, novi red...) +: jedno ili vise
	 * ponavljanja prethodnog elementa \s+: jedan ili vise uzastopnih whitespace
	 * karaktera
	 */

	public void test(String test) {
		if (test == null || test.isBlank())
			throw new IllegalArgumentException("test: unos nije validan");
		for (String t : test.split(",", -1))
			if (t.trim().split("\\s+").length < 2)
				throw new IllegalArgumentException("t: mora da ima ime i prezime");
	}

	public void test2(String test) {
		if (test == null || test.isBlank())
			throw new IllegalArgumentException("test: unos nije validan");
		for (String t : test.split(",", -1)) {
			String[] dijelovi = t.trim().split("\\s+");
			if (dijelovi.length < 2)
				throw new IllegalArgumentException("dio: mora da sadrzi ime i prezime");
			for (String dio : dijelovi)
				if (!dio.matches("[a-zA-Z]+"))
					throw new IllegalArgumentException("dio: moze da ima samo slova");
		}
	}
}
