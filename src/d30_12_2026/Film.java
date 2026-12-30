package d30_12_2026;

import java.util.ArrayList;

public abstract class Film {

	private String nazivFilma;
	private String listaGlumaca;
	private String zanrovi;
	private int godinaIzlaska;

	public Film(String nazivFilma, String listaGlumaca, String zanrovi, int godinaIzlaska) {
		this.setNazivFilma(nazivFilma);
		this.setListaGlumaca(listaGlumaca);
		this.setZanrovi(zanrovi);
		this.setGodinaIzlaska(godinaIzlaska);
	}

	public String getNazivFilma() {
		return nazivFilma;
	}

	public void setNazivFilma(String nazivFilma) {
		if (nazivFilma == null || nazivFilma.isBlank())
			throw new IllegalArgumentException("nazivFilma: unos nije validan");
		this.nazivFilma = nazivFilma.trim();
	}

	public String getListaGlumaca() {
		return listaGlumaca;
	}

	public void setListaGlumaca(String listaGlumaca) {
		if (listaGlumaca == null || listaGlumaca.isBlank())
			throw new IllegalArgumentException("listaGlumaca: unos nije validan");
		this.listaGlumaca = listaGlumaca.trim();
	}

	public String getZanrovi() {
		return zanrovi;
	}

	public void setZanrovi(String zanrovi) {
		if (zanrovi == null || zanrovi.isBlank())
			throw new IllegalArgumentException("zanrovi: unos nije validan");
		this.zanrovi = zanrovi.trim();
	}

	public int getGodinaIzlaska() {
		return godinaIzlaska;
	}

	public void setGodinaIzlaska(int godinaIzlaska) {
		if (godinaIzlaska < 1900 || godinaIzlaska > 2027)
			throw new IllegalArgumentException("godinaIzlaska: unos nije validan");
		this.godinaIzlaska = godinaIzlaska;
	}

	public boolean imaZanr(String zanr) {
		if (zanr == null || zanr.isBlank())
			throw new IllegalArgumentException("zanr: unos nije validan");
		for (String z : zanrovi.split(","))
			if (z.trim().equalsIgnoreCase(zanr.trim()))
				return true;
		return false;
	}

	public static Film[] pretrazi(Film[] niz, String zanr) {
		if (niz == null || zanr == null || zanr.isBlank())
			throw new IllegalArgumentException("niz, zanr: unos nije validan");
		ArrayList<Film> lista = new ArrayList<>();
		for (Film f : niz)
			if (f != null && f.imaZanr(zanr))
				lista.add(f);
		return lista.toArray(new Film[0]);
	}

	public abstract String formatiraj(int stil);

	public abstract double obracunajKoeficijentGlumca(String glumac);
}
