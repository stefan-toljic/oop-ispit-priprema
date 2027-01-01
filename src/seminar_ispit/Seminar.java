package seminar_ispit;

public class Seminar extends Dogadjaj {

	private String grad;
	private String organizator;
	private int trajanjeSati;
	private static double tezinskiKoeficijent = 1.0;

	public Seminar(String naziv, String predavaci, String kljucneRijeci, int godina, String grad, String organizator,
			int trajanjeSati) {
		super(naziv, predavaci, kljucneRijeci, godina);
		this.setGrad(grad);
		this.setOrganizator(organizator);
		this.setTrajanjeSati(trajanjeSati);
	}

	public String getGrad() {
		return grad;
	}

	public void setGrad(String grad) {
		this.grad = validiraj("grad", grad);
	}

	public String getOrganizator() {
		return organizator;
	}

	public void setOrganizator(String organizator) {
		this.organizator = validiraj("organizator", organizator);
	}

	public int getTrajanjeSati() {
		return trajanjeSati;
	}

	public void setTrajanjeSati(int trajanjeSati) {
		if (trajanjeSati < 1 || trajanjeSati > 40)
			throw new IllegalArgumentException("trajanjeSati: unos nije validan");
		this.trajanjeSati = trajanjeSati;
	}

	public static double getTezinskiKoeficijent() {
		return tezinskiKoeficijent;
	}

	public static void setTezinskiKoeficijent(double tezinskiKoeficijent) {
		if (!Double.isFinite(tezinskiKoeficijent) || tezinskiKoeficijent <= 0)
			throw new IllegalArgumentException("tezinskiKoeficijent: unos nije validan");
		Seminar.tezinskiKoeficijent = tezinskiKoeficijent;
	}

	@Override
	public String formatiraj(int stil) {
		switch (stil) {
		case 1:
			return String.format("%s. %s. %s, %s, %d. Trajanje: %d h.", getPredavaci(), getNaziv(), organizator, grad,
					getGodina(), trajanjeSati);
		case 2:
			return String.format("%s (%d), \"%s\", %s - %s (%d h).", getPredavaci(), getGodina(), getNaziv(),
					organizator, grad, trajanjeSati);
		default:
			throw new IllegalArgumentException("stil: unos nije validan");
		}
	}

	@Override
	public double obracunajKoeficijentPredavaca(String predavac) {
		predavac = validiraj("predavac", predavac).replaceAll("\\s+", " ");
		String[] imena = getPredavaci().split(",");
		for (int i = 0; i < imena.length; i++) {
			if (imena[i].trim().replaceAll("\\s+", " ").equalsIgnoreCase(predavac)) {
				if (i == 0 || i == imena.length - 1)
					return tezinskiKoeficijent;
				return tezinskiKoeficijent / imena.length;
			}
		}
		return 0;
	}

	@Override
	public String toString() {
		return String.format(
				"Seminar[naziv=%s, predavaci=%s, kljucneRijeci=%s, godina=%d, grad=%s, organizator=%s, trajanjeSati=%d]",
				getNaziv(), getPredavaci(), getKljucneRijeci(), getGodina(), grad, organizator, trajanjeSati);
	}
}
