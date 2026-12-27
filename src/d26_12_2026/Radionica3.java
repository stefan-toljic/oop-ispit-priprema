package d26_12_2026;

public class Radionica3 {

	private String naziv;
	private String predavaci;
	private String kljucneRijeci;
	private String grad;
	private int godina;
	private int redniBroj;

	public Radionica3(String naziv, String predavaci, String kljucneRijeci, String grad, int godina, int redniBroj) {
		this.setNaziv(naziv);
		this.setPredavaci(predavaci);
		this.setKljucneRijeci(kljucneRijeci);
		this.setGrad(grad);
		this.setGodina(godina);
		this.setRedniBroj(redniBroj);
	}

	public String getNaziv() {
		return naziv;
	}

	public void setNaziv(String naziv) {
		if (naziv == null || naziv.isBlank())
			throw new IllegalArgumentException("Naziv nije validan");
		this.naziv = naziv.trim();
	}

	public String getPredavaci() {
		return predavaci;
	}

	public void setPredavaci(String predavaci) {
		if (predavaci == null || predavaci.isBlank())
			throw new IllegalArgumentException("Predavaci nisu validni");
		this.predavaci = predavaci.trim();
	}

	public String getKljucneRijeci() {
		return kljucneRijeci;
	}

	public void setKljucneRijeci(String kljucneRijeci) {
		if (kljucneRijeci == null || kljucneRijeci.isBlank())
			throw new IllegalArgumentException("Kljucne rijeci nisu validne");
		this.kljucneRijeci = kljucneRijeci.trim();
	}

	public String getGrad() {
		return grad;
	}

	public void setGrad(String grad) {
		if (grad == null || grad.isBlank())
			throw new IllegalArgumentException("Grad nije validan");
		this.grad = grad.trim();
	}

	public int getGodina() {
		return godina;
	}

	public void setGodina(int godina) {
		if (godina < 2000 || godina > 2100)
			throw new IllegalArgumentException("Godina nije validna");
		this.godina = godina;
	}

	public int getRedniBroj() {
		return redniBroj;
	}

	public void setRedniBroj(int redniBroj) {
		if (redniBroj <= 0)
			throw new IllegalArgumentException("Redni broj nije validan");
		this.redniBroj = redniBroj;
	}

	public boolean imaKljucnuRijec(String rijec) {
		if (rijec == null || rijec.isBlank())
			throw new IllegalArgumentException("Rijec nije validna");
		String[] rijeci = kljucneRijeci.split(",");
		for (int i = 0; i < rijeci.length; i++)
			if (rijeci[i].trim().toLowerCase().equals(rijec.trim().toLowerCase()))
				return true;
		return false;
	}

	public String formatiraj(int stil) {
		switch (stil) {
		case 1:
			return String.format("%s. %s. %d. izdanje, %s, %d.", predavaci, naziv, redniBroj, grad, godina);
		case 2:
			return String.format("%s (%d), \"%s\", %s (%d. izdanje).", predavaci, godina, naziv, grad, redniBroj);

		default:
			throw new IllegalArgumentException("Stil nije validan");
		}
	}
}
