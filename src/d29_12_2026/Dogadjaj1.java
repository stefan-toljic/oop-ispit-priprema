package d29_12_2026;

import java.util.ArrayList;

public abstract class Dogadjaj1 {

	private String naziv;
	private String predavaci;
	private String kljucneRijeci;
	private int godina;

	public Dogadjaj1(String naziv, String predavaci, String kljucneRijeci, int godina) {
		this.setNaziv(naziv);
		this.setPredavaci(predavaci);
		this.setKljucneRijeci(kljucneRijeci);
		this.setGodina(godina);
	}

	public String getNaziv() {
		return naziv;
	}

	public void setNaziv(String naziv) {
		if (naziv == null || naziv.isBlank())
			throw new IllegalArgumentException("naziv: unos nije validan");
		this.naziv = naziv.trim();
	}

	public String getPredavaci() {
		return predavaci;
	}

	public void setPredavaci(String predavaci) {
		if (predavaci == null || predavaci.isBlank())
			throw new IllegalArgumentException("predavaci: unos nije validan");
		this.predavaci = predavaci.trim();
	}

	public String getKljucneRijeci() {
		return kljucneRijeci;
	}

	public void setKljucneRijeci(String kljucneRijeci) {
		if (kljucneRijeci == null || kljucneRijeci.isBlank())
			throw new IllegalArgumentException("kljucneRijeci: unos nije validan");
		this.kljucneRijeci = kljucneRijeci.trim();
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

	public static Dogadjaj1[] pretrazi(Dogadjaj1[] niz, String rijec) {
		if (niz == null || rijec == null || rijec.isBlank())
			throw new IllegalArgumentException("niz, rijec: unos nije validan");
		ArrayList<Dogadjaj1> lista = new ArrayList<>();
		for (Dogadjaj1 d : niz)
			if (d != null && d.imaKljucnuRijec(rijec.trim()))
				lista.add(d);
		return lista.toArray(new Dogadjaj1[0]);
	}

	public abstract String formatiraj(int stil);

	public abstract double obracunajKoeficijentPredavaca(String predavac);
}
