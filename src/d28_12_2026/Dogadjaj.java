package d28_12_2026;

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
		if (naziv == null || naziv.isBlank())
			throw new IllegalArgumentException("Naziv: unos nije validan");
		this.naziv = naziv.trim();
	}

	public String getPredavaci() {
		return predavaci;
	}

	public void setPredavaci(String predavaci) {
		if (predavaci == null || predavaci.isBlank())
			throw new IllegalArgumentException("Predavaci: unos nije validan");
		this.predavaci = predavaci.trim();
	}

	public String getKljucneRijeci() {
		return kljucneRijeci;
	}

	public void setKljucneRijeci(String kljucneRijeci) {
		if (kljucneRijeci == null || kljucneRijeci.isBlank())
			throw new IllegalArgumentException("KljucneRijeci: unos nije validan");
		this.kljucneRijeci = kljucneRijeci.trim();
	}

	public int getGodina() {
		return godina;
	}

	public void setGodina(int godina) {
		if (godina < 2000 || godina > 2100)
			throw new IllegalArgumentException("Godina: unos nije validan");
		this.godina = godina;
	}

	public boolean imaKljucnuRijec(String rijec) {
		if (rijec == null || rijec.isBlank())
			throw new IllegalArgumentException("Rijec: unos nije validan");
		for (String r : kljucneRijeci.split(","))
			if (r.trim().equalsIgnoreCase(rijec.trim()))
				return true;
		return false;
	}

	public abstract String formatiraj(int stil);

	public static Dogadjaj[] pretrazi(Dogadjaj[] niz, String rijec) {
		if (niz == null || rijec == null || rijec.isBlank())
			throw new IllegalArgumentException("Niz ili rijec: unos nije validan");
		int broj = 0;
		for (Dogadjaj d : niz)
			if (d != null && d.imaKljucnuRijec(rijec))
				broj++;
		Dogadjaj[] novi = new Dogadjaj[broj];
		broj = 0;
		for (Dogadjaj d : niz)
			if (d != null && d.imaKljucnuRijec(rijec))
				novi[broj++] = d;
		return novi;
	}

	public abstract double obracunajKoeficijentPredavaca(String predavac);
}
