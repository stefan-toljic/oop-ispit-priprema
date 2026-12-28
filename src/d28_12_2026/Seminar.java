package d28_12_2026;

public class Seminar {

	private String naziv;
	private String predavaci;
	private String kljucneRijeci;
	private String grad;
	private String organizator;
	private int godina;
	private int trajanjeSati;

	public Seminar(String naziv, String predavaci, String kljucneRijeci, String grad, String organizator, int godina,
			int trajanjeSati) {
		this.setNaziv(naziv);
		this.setPredavaci(predavaci);
		this.setKljucneRijeci(kljucneRijeci);
		this.setGrad(grad);
		this.setOrganizator(organizator);
		this.setGodina(godina);
		this.setTrajanjeSati(trajanjeSati);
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
			throw new IllegalArgumentException("Kljucne rijeci: unos nije validan");
		this.kljucneRijeci = kljucneRijeci.trim();
	}

	public String getGrad() {
		return grad;
	}

	public void setGrad(String grad) {
		if (grad == null || grad.isBlank())
			throw new IllegalArgumentException("Grad: unos nije validan");
		this.grad = grad.trim();
	}

	public String getOrganizator() {
		return organizator;
	}

	public void setOrganizator(String organizator) {
		if (organizator == null || organizator.isBlank())
			throw new IllegalArgumentException("Organizator: unos nije validan");
		this.organizator = organizator.trim();
	}

	public int getGodina() {
		return godina;
	}

	public void setGodina(int godina) {
		if (godina < 2000 || godina > 2100)
			throw new IllegalArgumentException("Godina: unos nije validan");
		this.godina = godina;
	}

	public int getTrajanjeSati() {
		return trajanjeSati;
	}

	public void setTrajanjeSati(int trajanjeSati) {
		if (trajanjeSati < 1 || trajanjeSati > 40)
			throw new IllegalArgumentException("Trajanje sati: unos nije validan");
		this.trajanjeSati = trajanjeSati;
	}

	public boolean imaKljucnuRijec(String rijec) {
		if (rijec == null || rijec.isBlank())
			throw new IllegalArgumentException("Rijec: unos nije validan");
		String[] rijeci = kljucneRijeci.split(",");
		for (String r : rijeci)
			if (r.trim().equalsIgnoreCase(rijec.trim()))
				return true;
		return false;
	}

	public String formatiraj(int stil) {
		switch (stil) {
		case 1:
			return String.format("%s. %s. %s, %s, %d. Trajanje: %d h.", predavaci, naziv, organizator, grad, godina,
					trajanjeSati);
		case 2:
			return String.format("%s (%d), \"%s\", %s - %s (%d h).", predavaci, godina, naziv, organizator, grad,
					trajanjeSati);
		default:
			throw new IllegalArgumentException("Stil: unos nije validan");
		}
	}
}
