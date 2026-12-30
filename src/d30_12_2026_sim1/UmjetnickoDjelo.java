package d30_12_2026_sim1;

import java.util.ArrayList;

public abstract class UmjetnickoDjelo {

	private String nazivDjela;
	private String listaAutora;
	private String tehnike;
	private int godinaNastanka;

	public UmjetnickoDjelo(String nazivDjela, String listaAutora, String tehnike, int godinaNastanka) {
		this.setNazivDjela(nazivDjela);
		this.setListaAutora(listaAutora);
		this.setTehnike(tehnike);
		this.setGodinaNastanka(godinaNastanka);
	}

	public String getNazivDjela() {
		return nazivDjela;
	}

	public void setNazivDjela(String nazivDjela) {
		if (nazivDjela == null || nazivDjela.isBlank())
			throw new IllegalArgumentException("nazivDjela: unos nije validan");
		this.nazivDjela = nazivDjela.trim();
	}

	public String getListaAutora() {
		return listaAutora;
	}

	public void setListaAutora(String listaAutora) {
		if (listaAutora == null || listaAutora.isBlank())
			throw new IllegalArgumentException("listaAutora: unos nije validan");
		for (String autor : listaAutora.split(",", -1))
			if (autor.trim().split("\\s+").length < 2)
				throw new IllegalArgumentException("Autor mora imati ime i prezime");
		this.listaAutora = listaAutora.trim();
	}

	public String getTehnike() {
		return tehnike;
	}

	public void setTehnike(String tehnike) {
		if (tehnike == null || tehnike.isBlank())
			throw new IllegalArgumentException("tehnike: unos nije validan");
		this.tehnike = tehnike.trim();
	}

	public int getGodinaNastanka() {
		return godinaNastanka;
	}

	public void setGodinaNastanka(int godinaNastanka) {
		if (godinaNastanka < 1 || godinaNastanka > 2027)
			throw new IllegalArgumentException("godinaNastanka: unos nije validan");
		this.godinaNastanka = godinaNastanka;
	}

	public boolean sadrziTehniku(String tehnika) {
		if (tehnika == null || tehnika.isBlank())
			throw new IllegalArgumentException("tehnika: unos nije validan");
		String[] tehnike = getTehnike().split(",");
		for (String t : tehnike)
			if (t.trim().equalsIgnoreCase(tehnika.trim()))
				return true;
		return false;
	}

	public static UmjetnickoDjelo[] pretrazi(UmjetnickoDjelo[] niz, String tehnika) {
		if (tehnika == null || tehnika.isBlank() || niz == null)
			throw new IllegalArgumentException("niz, tehnika: unos nije validan");
		ArrayList<UmjetnickoDjelo> lista = new ArrayList<>();
		for (UmjetnickoDjelo d : niz)
			if (d != null && d.sadrziTehniku(tehnika))
				lista.add(d);
		return lista.toArray(new UmjetnickoDjelo[0]);
	}

	public abstract double obracunajKoeficijentAutora(String autor);
}
