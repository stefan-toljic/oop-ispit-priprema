package d30_12_2026_sim1;

public class IzlozenoDjelo extends UmjetnickoDjelo {

	private String nazivIzlozbe;
	private String mjestoOdrzavanja;
	private String organizator;
	private int brojIzlozbe;
	private static double tezinskiKoeficijentIzlozbe = 1.0;

	public IzlozenoDjelo(String nazivDjela, String listaAutora, String tehnike, int godinaNastanka, String nazivIzlozbe,
			String mjestoOdrzavanja, String organizator, int brojIzlozbe) {
		super(nazivDjela, listaAutora, tehnike, godinaNastanka);
		this.setNazivIzlozbe(nazivIzlozbe);
		this.setMjestoOdrzavanja(mjestoOdrzavanja);
		this.setOrganizator(organizator);
		this.setBrojIzlozbe(brojIzlozbe);
	}

	public String getNazivIzlozbe() {
		return nazivIzlozbe;
	}

	public void setNazivIzlozbe(String nazivIzlozbe) {
		if (nazivIzlozbe == null || nazivIzlozbe.isBlank())
			throw new IllegalArgumentException("nazivIzlozbe: unos nije validan");
		this.nazivIzlozbe = nazivIzlozbe.trim();
	}

	public String getMjestoOdrzavanja() {
		return mjestoOdrzavanja;
	}

	public void setMjestoOdrzavanja(String mjestoOdrzavanja) {
		if (mjestoOdrzavanja == null || mjestoOdrzavanja.isBlank())
			throw new IllegalArgumentException("mjestoOdrzavanja: unos nije validan");
		this.mjestoOdrzavanja = mjestoOdrzavanja.trim();
	}

	public String getOrganizator() {
		return organizator;
	}

	public void setOrganizator(String organizator) {
		if (organizator == null || organizator.isBlank())
			throw new IllegalArgumentException("organizator: unos nije validan");
		this.organizator = organizator.trim();
	}

	public int getBrojIzlozbe() {
		return brojIzlozbe;
	}

	public void setBrojIzlozbe(int brojIzlozbe) {
		if (brojIzlozbe <= 0)
			throw new IllegalArgumentException("brojIzlozbe: unos nije validan");
		this.brojIzlozbe = brojIzlozbe;
	}

	public static double getTezinskiKoeficijentIzlozbe() {
		return tezinskiKoeficijentIzlozbe;
	}

	public static void setTezinskiKoeficijentIzlozbe(double tezinskiKoeficijentIzlozbe) {
		if (!Double.isFinite(tezinskiKoeficijentIzlozbe) || tezinskiKoeficijentIzlozbe <= 0)
			throw new IllegalArgumentException("tezinskiKoeficijentIzlozbe: unos nije validan");
		IzlozenoDjelo.tezinskiKoeficijentIzlozbe = tezinskiKoeficijentIzlozbe;
	}

	public String formatirajZapisDjela(int stil) {
		switch (stil) {
		case 1:
			return String.format("%s. %s. %d. %s, %s, %d.", this.getListaAutora(), this.getNazivDjela(),
					this.getBrojIzlozbe(), this.getNazivIzlozbe(), this.getMjestoOdrzavanja(),
					this.getGodinaNastanka());
		case 2:
			return String.format("%s (%d), \"%s\", %s (%d), %s.", this.getListaAutora(), this.getGodinaNastanka(),
					this.getNazivDjela(), this.getNazivIzlozbe(), this.getBrojIzlozbe(), this.getMjestoOdrzavanja());
		default:
			throw new IllegalArgumentException("stil: unos nije validan");
		}
	}

	@Override
	public double obracunajKoeficijentAutora(String autor) {
		if (autor == null || autor.isBlank())
			throw new IllegalArgumentException("autor: unos nije validan");
		String[] autori = this.getListaAutora().split(",");
		for (int i = 0; i < autori.length; i++)
			if (autori[i].trim().equalsIgnoreCase(autor.trim()))
				if (i == 0)
					return tezinskiKoeficijentIzlozbe;
				else
					return tezinskiKoeficijentIzlozbe / autori.length;
		return 0;
	}

	@Override
	public String toString() {
		return String.format(
				"IzlozenoDjelo[nazivDjela=%s, listaAutora=%s, tehnike=%s, godinaNastanka=%d, nazivIzlozbe=%s, mjestoOdrzavanja=%s, organizator=%s, brojIzlozbe=%d]",
				this.getNazivDjela(), this.getListaAutora(), this.getTehnike(), this.getGodinaNastanka(),
				this.getNazivIzlozbe(), this.getMjestoOdrzavanja(), this.getOrganizator(), this.getBrojIzlozbe());
	}
}
