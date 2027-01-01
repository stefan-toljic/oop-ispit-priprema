package d01_01_2027;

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
		this.grad = validiraj("setGrad", grad);
	}

	public String getOrganizator() {
		return organizator;
	}

	public void setOrganizator(String organizator) {
		this.organizator = validiraj("setOrganizator", organizator);
	}

	public int getTrajanjeSati() {
		return trajanjeSati;
	}

	public void setTrajanjeSati(int trajanjeSati) {
		if (trajanjeSati < 1 || trajanjeSati > 40)
			throw new IllegalArgumentException("setTrajanjeSati: unos nije validan");
		this.trajanjeSati = trajanjeSati;
	}

	public static double getTezinskiKoeficijent() {
		return tezinskiKoeficijent;
	}

	public static void setTezinskiKoeficijent(double tezinskiKoeficijent) {
		if (!Double.isFinite(tezinskiKoeficijent) || tezinskiKoeficijent <= 0)
			throw new IllegalArgumentException("setTezinskiKoeficijent: unos nije validan");
		Seminar.tezinskiKoeficijent = tezinskiKoeficijent;
	}

	@Override
	public double obracunajKoeficijentPredavaca(String predavac) {
		predavac = validiraj("obracunajKoeficijentPredavaca", predavac).replaceAll("\\s+", " ");
		String[] p = this.getPredavaci().split(",");
		for (int i = 0; i < p.length; i++)
			if (p[i].trim().replaceAll("\\s+", " ").equalsIgnoreCase(predavac))
				if (i == 0 || i == p.length - 1)
					return tezinskiKoeficijent;
				else
					return tezinskiKoeficijent / p.length;
		return 0;
	}

	@Override
	public String formatiraj(int stil) {
		switch (stil) {
		case 1:
			return String.format("%s. %s. %s, %s, %d. Trajanje: %d h.", this.getPredavaci(), this.getNaziv(),
					this.getOrganizator(), this.getGrad(), this.getGodina(), this.getTrajanjeSati());
		case 2:
			return String.format("%s (%d), \"%s\", %s - %s (%d h).", this.getPredavaci(), this.getGodina(),
					this.getNaziv(), this.getOrganizator(), this.getGrad(), this.getTrajanjeSati());
		default:
			throw new IllegalArgumentException("formatiraj: unos nije validan");
		}
	}

	@Override
	public String toString() {
		return String.format(
				"Seminar[naziv=%s, predavaci=%s, rijeci=%s, godina=%d, grad=%s, organizator=%s, trajanje=%d]",
				this.getNaziv(), this.getPredavaci(), this.getKljucneRijeci(), this.getGodina(), this.grad,
				this.organizator, this.trajanjeSati);
	}
}
