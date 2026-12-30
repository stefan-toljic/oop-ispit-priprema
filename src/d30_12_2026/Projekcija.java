package d30_12_2026;

public class Projekcija extends Film {

	private String nazivBioskopa;
	private String grad;
	private String organizator;
	private int brojSale;
	private static double tezinskiKoeficijent = 1.0;

	public Projekcija(String nazivFilma, String listaGlumaca, String zanrovi, int godinaIzlaska, String nazivBioskopa,
			String grad, String organizator, int brojSale) {
		super(nazivFilma, listaGlumaca, zanrovi, godinaIzlaska);
		this.setNazivBioskopa(nazivBioskopa);
		this.setGrad(grad);
		this.setOrganizator(organizator);
		this.setBrojSale(brojSale);
	}

	public String getNazivBioskopa() {
		return nazivBioskopa;
	}

	public void setNazivBioskopa(String nazivBioskopa) {
		if (nazivBioskopa == null || nazivBioskopa.isBlank())
			throw new IllegalArgumentException("nazivBioskopa: unos nije validan");
		this.nazivBioskopa = nazivBioskopa.trim();
	}

	public String getGrad() {
		return grad;
	}

	public void setGrad(String grad) {
		if (grad == null || grad.isBlank())
			throw new IllegalArgumentException("grad: unos nije validan");
		this.grad = grad.trim();
	}

	public String getOrganizator() {
		return organizator;
	}

	public void setOrganizator(String organizator) {
		if (organizator == null || organizator.isBlank())
			throw new IllegalArgumentException("organizator: unos nije validan");
		this.organizator = organizator.trim();
	}

	public int getBrojSale() {
		return brojSale;
	}

	public void setBrojSale(int brojSale) {
		if (brojSale < 1 || brojSale > 20)
			throw new IllegalArgumentException("brojSale: unos nije validan");
		this.brojSale = brojSale;
	}

	public static double getTezinskiKoeficijent() {
		return tezinskiKoeficijent;
	}

	public static void setTezinskiKoeficijent(double tezinskiKoeficijent) {
		if (!Double.isFinite(tezinskiKoeficijent) || tezinskiKoeficijent <= 0)
			throw new IllegalArgumentException("tezinskiKoeficijent: unos nije validan");
		Projekcija.tezinskiKoeficijent = tezinskiKoeficijent;
	}

	@Override
	public String formatiraj(int stil) {
		switch (stil) {
		case 1:
			return String.format("%s. %s. %s, %s, %d. Sala: %d. Organizator: %s.", this.getListaGlumaca(),
					this.getNazivFilma(), this.getNazivBioskopa(), this.getGrad(), this.getGodinaIzlaska(),
					this.getBrojSale(), this.getOrganizator());
		case 2:
			return String.format("%s (%d), \"%s\", %s (%d), %s - %s.", this.getListaGlumaca(), this.getGodinaIzlaska(),
					this.getNazivFilma(), this.getNazivBioskopa(), this.getBrojSale(), this.getGrad(),
					this.getOrganizator());
		default:
			throw new IllegalArgumentException("stil: unos nije validan");
		}
	}

	@Override
	public double obracunajKoeficijentGlumca(String glumac) {
		if (glumac == null || glumac.isBlank())
			throw new IllegalArgumentException("glumac: unos nije validan");
		String[] g = this.getListaGlumaca().split(",");
		for (int i = 0; i < g.length; i++)
			if (g[i].trim().equalsIgnoreCase(glumac.trim()))
				if (i == 0)
					return tezinskiKoeficijent;
				else if (i == g.length - 1)
					return tezinskiKoeficijent / 2;
				else
					return tezinskiKoeficijent / g.length;
		return 0;
	}	
	
	@Override
	public String toString() {
		return String.format(
				"Projekcija[nazivFilma=%s, listaGlumaca=%s, zanrovi=%s, godinaIzlaska=%d, nazivBioskopa=%s, grad=%s, organizator=%s, brojSale=%d]",
				this.getNazivFilma(), this.getListaGlumaca(), this.getZanrovi(), this.getGodinaIzlaska(),
				this.getNazivBioskopa(), this.getGrad(), this.getOrganizator(), this.getBrojSale());
	}
}
