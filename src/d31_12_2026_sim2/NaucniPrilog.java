package d31_12_2026_sim2;

import java.util.ArrayList;

public abstract class NaucniPrilog {

	private String nazivRada;
	private String listaAutora;
	private String kljucneRijeci;
	private int godinaObjave;

	public NaucniPrilog(String nazivRada, String listaAutora, String kljucneRijeci, int godinaObjave) {
		this.setNazivRada(nazivRada);
		this.setListaAutora(listaAutora);
		this.setKljucneRijeci(kljucneRijeci);
		this.setGodinaObjave(godinaObjave);
	}

	public String getNazivRada() {
		return nazivRada;
	}

	public void setNazivRada(String nazivRada) {
		if (nazivRada == null || nazivRada.isBlank())
			throw new IllegalArgumentException("nazivRada: unos nije validan");
		this.nazivRada = nazivRada.trim();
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
					throw new IllegalArgumentException("imePrezime: mora da ima samo slova");
		}
		this.listaAutora = listaAutora.trim();
	}

	public String getKljucneRijeci() {
		return kljucneRijeci;
	}

	public void setKljucneRijeci(String kljucneRijeci) {
		if (kljucneRijeci == null || kljucneRijeci.isBlank())
			throw new IllegalArgumentException("kljucneRijeci: unos nije validan");
		this.kljucneRijeci = kljucneRijeci.trim();
	}

	public int getGodinaObjave() {
		return godinaObjave;
	}

	public void setGodinaObjave(int godinaObjave) {
		if (godinaObjave < 1 || godinaObjave > 2027)
			throw new IllegalArgumentException("godinaObjave: unos nije validan");
		this.godinaObjave = godinaObjave;
	}

	public boolean sadrziKljucnuRijec(String rijec) {
		if (rijec == null || rijec.isBlank())
			throw new IllegalArgumentException("rijec: unos nije validan");
		for (String r : kljucneRijeci.split(","))
			if (r.trim().equalsIgnoreCase(rijec.trim()))
				return true;
		return false;
	}

	public static NaucniPrilog[] pretrazi(NaucniPrilog[] niz, String rijec) {
		if (niz == null || rijec == null || rijec.isBlank())
			throw new IllegalArgumentException("niz, rijec: unos nije validan");
		ArrayList<NaucniPrilog> lista = new ArrayList<>();
		for (NaucniPrilog n : niz)
			if (n != null && n.sadrziKljucnuRijec(rijec))
				lista.add(n);
		return lista.toArray(new NaucniPrilog[0]);
	}

	public abstract double obracunajKoeficijentAutora(String autor);
}
