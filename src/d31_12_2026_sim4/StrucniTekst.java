package d31_12_2026_sim4;

import java.util.ArrayList;

public abstract class StrucniTekst {

	private String naslovPoglavlja;
	private String listaAutora;
	private String oblasti;
	private int godinaIzdavanja;

	public StrucniTekst(String naslovPoglavlja, String listaAutora, String oblasti, int godinaIzdavanja) {
		this.setNaslovPoglavlja(naslovPoglavlja);
		this.setListaAutora(listaAutora);
		this.setOblasti(oblasti);
		this.setGodinaIzdavanja(godinaIzdavanja);
	}

	public String getNaslovPoglavlja() {
		return naslovPoglavlja;
	}

	public void setNaslovPoglavlja(String naslovPoglavlja) {
		if (naslovPoglavlja == null || naslovPoglavlja.isBlank())
			throw new IllegalArgumentException("naslovPoglavlja: unos nije validan");
		this.naslovPoglavlja = naslovPoglavlja.trim();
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
				throw new IllegalArgumentException("autor: mora da ima ime i prezime");
			for (String rijec : imePrezime)
				if (!rijec.matches("[a-zA-Z]+"))
					throw new IllegalArgumentException("imePrezime: smije da sadrzi samo slova");
		}
		this.listaAutora = listaAutora.trim();
	}

	public String getOblasti() {
		return oblasti;
	}

	public void setOblasti(String oblasti) {
		if (oblasti == null || oblasti.isBlank())
			throw new IllegalArgumentException("oblasti: unos nije validan");
		this.oblasti = oblasti.trim();
	}

	public int getGodinaIzdavanja() {
		return godinaIzdavanja;
	}

	public void setGodinaIzdavanja(int godinaIzdavanja) {
		if (godinaIzdavanja < 1 || godinaIzdavanja > 2027)
			throw new IllegalArgumentException("godinaIzdavanja: unos nije validan");
		this.godinaIzdavanja = godinaIzdavanja;
	}

	public boolean sadrziOblast(String oblast) {
		if (oblast == null || oblast.isBlank())
			throw new IllegalArgumentException("oblast: unos nije validan");
		for (String o : this.oblasti.split(","))
			if (o.trim().equalsIgnoreCase(oblast.trim()))
				return true;
		return false;
	}

	public static StrucniTekst[] pretrazi(StrucniTekst[] niz, String oblast, int godina) {
		if (niz == null || oblast == null || oblast.isBlank() || godina < 1 || godina > 2027)
			throw new IllegalArgumentException("niz, oblast, godina: unos nije validan");
		ArrayList<StrucniTekst> lista = new ArrayList<>();
		for (StrucniTekst t : niz)
			if (t != null && t.sadrziOblast(oblast) && t.getGodinaIzdavanja() == godina)
				lista.add(t);
		return lista.toArray(new StrucniTekst[0]);
	}

	public abstract double obracunajKoeficijentAutora(String autor);
}
