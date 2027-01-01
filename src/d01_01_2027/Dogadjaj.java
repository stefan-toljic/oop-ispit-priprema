package d01_01_2027;

import java.util.ArrayList;

public abstract class Dogadjaj {

	private String naziv;
	private String predavaci;
	private String kljucneRijeci;
	private int godina;

	public Dogadjaj(String naziv, String predavaci, String kljucneRijeci, int godina) {
		this.setNaziv(naziv);
		this.setPredavaci(predavaci);
		this.setKljucneRijeci(kljucneRijeci);
		this.setGodina(godina);
	}

	public String getNaziv() {
		return naziv;
	}

	public void setNaziv(String naziv) {
		this.naziv = validiraj("setNaziv", naziv);
	}

	public String getPredavaci() {
		return predavaci;
	}

	public void setPredavaci(String predavaci) {
		predavaci = validiraj("setPredavaci", predavaci);
		for (String predavac : predavaci.split(",", -1)) {
			String[] imePrezime = predavac.trim().split("\\s+");
			if (imePrezime.length < 2)
				throw new IllegalArgumentException("Nedostaje prezime");
			for (String i : imePrezime)
				if (!i.matches("[a-zA-Z]+"))
					throw new IllegalArgumentException("Dozvoljena su samo slova");
		}
		this.predavaci = predavaci;
	}

	public String getKljucneRijeci() {
		return kljucneRijeci;
	}

	public void setKljucneRijeci(String kljucneRijeci) {
		kljucneRijeci = validiraj("setKljucneRijeci", kljucneRijeci);
		for (String r : kljucneRijeci.split(",", -1))
			validiraj("setKljucneRijeci: " + r, r);
		this.kljucneRijeci = kljucneRijeci;
	}

	public int getGodina() {
		return godina;
	}

	public void setGodina(int godina) {
		if (godina < 2000 || godina > 2100)
			throw new IllegalArgumentException("setGodina: unos nije validan");
		this.godina = godina;
	}

	protected static String validiraj(String ime, String s) {
		if (s == null || s.isBlank())
			throw new IllegalArgumentException(ime + ": unos nije validan");
		return s.trim();
	}

	public boolean imaKljucnuRijec(String rijec) {
		rijec = validiraj("imaKljucnuRijec", rijec);
		for (String r : this.getKljucneRijeci().split(","))
			if (r.trim().equalsIgnoreCase(rijec))
				return true;
		return false;
	}

	public static Dogadjaj[] pretrazi(Dogadjaj[] niz, String rijec) {
		if (niz == null)
			throw new IllegalArgumentException("pretrazi: unos nije validan");
		rijec = validiraj("pretrazi", rijec);
		ArrayList<Dogadjaj> lista = new ArrayList<>();
		for (Dogadjaj d : niz)
			if (d != null && d.imaKljucnuRijec(rijec))
				lista.add(d);
		return lista.toArray(new Dogadjaj[0]);
	}

	public abstract String formatiraj(int stil);

	public abstract double obracunajKoeficijentPredavaca(String predavac);
}
