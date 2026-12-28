package d28_12_2026;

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

	public int getTrajanjeSati() {
		return trajanjeSati;
	}

	public void setTrajanjeSati(int trajanjeSati) {
		if (trajanjeSati < 1 || trajanjeSati > 40)
			throw new IllegalArgumentException("TrajanjeSati: unos nije validan");
		this.trajanjeSati = trajanjeSati;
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
			throw new IllegalArgumentException("Stil: unos nije validan");
		}
	}

	public static double getTezinskiKoeficijent() {
		return tezinskiKoeficijent;
	}

	public static void setTezinskiKoeficijent(double tezinskiKoeficijent) {
		if (!Double.isFinite(tezinskiKoeficijent) || tezinskiKoeficijent <= 0)
			throw new IllegalArgumentException("TezinskiKoeficijent: unos nije validan");
		Seminar.tezinskiKoeficijent = tezinskiKoeficijent;
	}

	@Override
	public String toString() {
		return String.format(
				"Seminar[naziv=%s, predavaci=%s, kljucneRijeci=%s, godina=%d, grad=%s, organizator=%s, trajanjeSati=%d]",
				getNaziv(), getPredavaci(), getKljucneRijeci(), getGodina(), grad, organizator, trajanjeSati);
	}

	@Override
	public double obracunajKoeficijentPredavaca(String predavac) {
		if (predavac == null || predavac.isBlank())
			throw new IllegalArgumentException("Predavac: unos nije validan");
		String[] predavaci = getPredavaci().split(",");
		predavac = predavac.trim();
		for (int i = 0; i < predavaci.length; i++) {
			if (predavaci[i].trim().equalsIgnoreCase(predavac)) {
				if (i == 0 || i == predavaci.length - 1)
					return tezinskiKoeficijent;
				return tezinskiKoeficijent / predavaci.length;
			}
		}
		return 0;
	}
}
