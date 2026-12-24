package d23_12_2026;

public class Student {

	private String imePrezime;
	private String indeks;
	private double kolokvijum;
	private double ispit;

	public Student(String imePrezime, String indeks, double kolokvijum, double ispit) {
		setImePrezime(imePrezime);
		setIndeks(indeks);
		setKolokvijum(kolokvijum);
		setIspit(ispit);
	}

	public String getImePrezime() {
		return imePrezime;
	}

	public void setImePrezime(String imePrezime) {
		if (imePrezime == null || imePrezime.isBlank())
			throw new IllegalArgumentException("Ime/prezime nije ispravno");
		this.imePrezime = imePrezime.trim();
	}

	public String getIndeks() {
		return indeks;
	}

	public void setIndeks(String indeks) {
		if (indeks == null || indeks.isBlank())
			throw new IllegalArgumentException("Indeks nije ispravan");
		this.indeks = indeks.trim();
	}

	public double getKolokvijum() {
		return kolokvijum;
	}

	public void setKolokvijum(double kolokvijum) {
		if (!Double.isFinite(kolokvijum) || kolokvijum < 0 || kolokvijum > 30)
			throw new IllegalArgumentException("Neispravni bodovi kolokvijuma");
		this.kolokvijum = kolokvijum;
	}

	public double getIspit() {
		return ispit;
	}

	public void setIspit(double ispit) {
		if (!Double.isFinite(ispit) || ispit < 0 || ispit > 70)
			throw new IllegalArgumentException("Neispravni bodovi ispita");
		this.ispit = ispit;
	}

	public double getUkupnoBodova() {
		return kolokvijum + ispit;
	}

	public String getOcjena() {
		double ukupnoBodova = getUkupnoBodova();
		if (ukupnoBodova < 50)
			return "F";
		else if (ukupnoBodova < 60)
			return "E";
		else if (ukupnoBodova < 70)
			return "D";
		else if (ukupnoBodova < 80)
			return "C";
		else if (ukupnoBodova < 90)
			return "B";
		else
			return "A";
	}

	public boolean isPolozio() {
		return getUkupnoBodova() >= 50;
	}
}
