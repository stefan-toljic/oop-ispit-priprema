package d24_12_2026;

public class Student {

	private String imePrezime;
	private String indeks;
	private double kolokvijum;
	private double ispit;

	public Student(String imePrezime, String indeks, double kolokvijum, double ispit) {
		this.setImePrezime(imePrezime);
		this.setIndeks(indeks);
		this.setKolokvijum(kolokvijum);
		this.setIspit(ispit);
	}

	public String getImePrezime() {
		return imePrezime;
	}

	public void setImePrezime(String imePrezime) {
		if (imePrezime == null || imePrezime.isBlank())
			throw new IllegalArgumentException("ImePrezime nije validno");
		this.imePrezime = imePrezime.trim();
	}

	public String getIndeks() {
		return indeks;
	}

	public void setIndeks(String indeks) {
		if (indeks == null || indeks.isBlank())
			throw new IllegalArgumentException("Indeks nije validan");
		this.indeks = indeks.trim();
	}

	public double getKolokvijum() {
		return kolokvijum;
	}

	public void setKolokvijum(double kolokvijum) {
		if (Double.isNaN(kolokvijum) || kolokvijum < 0 || kolokvijum > 30)
			throw new IllegalArgumentException("Kolokvijum nije validan");
		this.kolokvijum = kolokvijum;
	}

	public double getIspit() {
		return ispit;
	}

	public void setIspit(double ispit) {
		if (Double.isNaN(ispit) || ispit < 0 || ispit > 70)
			throw new IllegalArgumentException("Ispit nije validan");
		this.ispit = ispit;
	}

	public double getUkupnoBodova() {
		return kolokvijum + ispit;
	}

	public String getOcjena() {
		double ukupno = getUkupnoBodova();
		if (ukupno < 50)
			return "F";
		else if (ukupno < 60)
			return "E";
		else if (ukupno < 70)
			return "D";
		else if (ukupno < 80)
			return "C";
		else if (ukupno < 90)
			return "B";
		else
			return "A";
	}

	public boolean isPolozio() {
		return getUkupnoBodova() >= 50;
	}
}
