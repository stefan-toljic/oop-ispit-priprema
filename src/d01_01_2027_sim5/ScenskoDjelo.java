package d01_01_2027_sim5;

import java.util.ArrayList;

public abstract class ScenskoDjelo {

	private String nazivPredstave;
	private String listaGlumaca;
	private String oznake;
	private int godinaPremijere;

	public ScenskoDjelo(String nazivPredstave, String listaGlumaca, String oznake, int godinaPremijere) {
		super();
		this.setNazivPredstave(nazivPredstave);
		this.setListaGlumaca(listaGlumaca);
		this.setOznake(oznake);
		this.setGodinaPremijere(godinaPremijere);
	}

	protected static String validiraj(String ime, String s) {
		if (s == null || s.isBlank())
			throw new IllegalArgumentException(ime + ": unos nije validan");
		return s.trim().replaceAll("\\s+", " ");
	}

	public String getNazivPredstave() {
		return nazivPredstave;
	}

	public void setNazivPredstave(String nazivPredstave) {
		this.nazivPredstave = validiraj("setNazivPredstave", nazivPredstave);
	}

	public String getListaGlumaca() {
		return listaGlumaca;
	}

	public void setListaGlumaca(String listaGlumaca) {
		listaGlumaca = validiraj("setListaGlumaca", listaGlumaca);
		for (String glumac : listaGlumaca.split(",", -1)) {
			String[] imePrezime = glumac.trim().split("\\s+");
			if (imePrezime.length < 2)
				throw new IllegalArgumentException("setListaGlumaca: Glumac mora imati ime i prezime");
			for (String i : imePrezime)
				if (!i.matches("[a-zA-Z]+"))
					throw new IllegalArgumentException("setListaGlumaca: Ime/prezime smije sadrzati samo slova");
		}
		this.listaGlumaca = listaGlumaca;
	}

	public String getOznake() {
		return oznake;
	}

	public void setOznake(String oznake) {
		oznake = validiraj("setOznake", oznake);
		for (String o : oznake.split(",", -1))
			validiraj("setOznake: oznaka", o);
		this.oznake = oznake;
	}

	public int getGodinaPremijere() {
		return godinaPremijere;
	}

	public void setGodinaPremijere(int godinaPremijere) {
		if (godinaPremijere < 1 || godinaPremijere > 2027)
			throw new IllegalArgumentException("setGodinaPremijere: unos nije validan");
		this.godinaPremijere = godinaPremijere;
	}

	public boolean imaGlumca(String glumac) {
		glumac = validiraj("imaGlumca: glumac", glumac);
		for (String g : this.getListaGlumaca().split(","))
			if (g.trim().equalsIgnoreCase(glumac))
				return true;
		return false;
	}

	public static ScenskoDjelo[] pretrazi(ScenskoDjelo[] niz, String glumac) {
		if (niz == null)
			throw new IllegalArgumentException("pretrazi-niz: unos nije validan");
		glumac = validiraj("pretrazi-glumac", glumac);
		ArrayList<ScenskoDjelo> lista = new ArrayList<>();
		for (ScenskoDjelo d : niz)
			if (d != null && d.imaGlumca(glumac))
				lista.add(d);
		return lista.toArray(new ScenskoDjelo[0]);
	}

	public abstract double obracunajKoeficijentGlumca(String glumac);
}
