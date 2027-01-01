package seminar_ispit;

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

	protected static String validiraj(String ime, String s) {
		if (s == null || s.isBlank())
			throw new IllegalArgumentException(ime + ": unos nije validan");
		return s.trim();
	}

	public String getNaziv() {
		return naziv;
	}

	public void setNaziv(String naziv) {
		this.naziv = validiraj("naziv", naziv);
	}

	public String getPredavaci() {
		return predavaci;
	}

	public void setPredavaci(String predavaci) {
		predavaci = validiraj("predavaci", predavaci);
		for (String ime : predavaci.split(",", -1)) {
			String[] dijelovi = ime.trim().split("\\s+");
			if (dijelovi.length < 2)
				throw new IllegalArgumentException("Predavac mora imati ime i prezime");
			for (String dio : dijelovi)
				if (!dio.matches("[a-zA-Z]+"))
					throw new IllegalArgumentException("Ime i prezime mogu imati samo slova A-Z i a-z");
		}
		this.predavaci = predavaci;
	}

	public String getKljucneRijeci() {
		return kljucneRijeci;
	}

	public void setKljucneRijeci(String kljucneRijeci) {
		kljucneRijeci = validiraj("kljucneRijeci", kljucneRijeci);
		for (String r : kljucneRijeci.split(",", -1))
			validiraj("Kljucna rijec", r);
		this.kljucneRijeci = kljucneRijeci;
	}

	public int getGodina() {
		return godina;
	}

	public void setGodina(int godina) {
		if (godina < 2000 || godina > 2100)
			throw new IllegalArgumentException("godina: unos nije validan");
		this.godina = godina;
	}

	public boolean imaKljucnuRijec(String rijec) {
		if (rijec == null || rijec.isBlank())
			throw new IllegalArgumentException("rijec: unos nije validan");
		for (String r : kljucneRijeci.split(","))
			if (r.trim().equalsIgnoreCase(rijec.trim()))
				return true;
		return false;
	}

	public static Dogadjaj[] pretrazi(Dogadjaj[] niz, String rijec) {
		if (niz == null || rijec == null || rijec.isBlank())
			throw new IllegalArgumentException("niz ili rijec: unos nije validan");
		ArrayList<Dogadjaj> lista = new ArrayList<>();
		for (Dogadjaj d : niz)
			if (d != null && d.imaKljucnuRijec(rijec))
				lista.add(d);
		return lista.toArray(new Dogadjaj[0]);
	}

	public abstract String formatiraj(int stil);

	public abstract double obracunajKoeficijentPredavaca(String predavac);
}
