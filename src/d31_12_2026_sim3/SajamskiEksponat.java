package d31_12_2026_sim3;

public class SajamskiEksponat extends Inovacija {

	private String nazivSajma;
	private String mjestoOdrzavanja;
	private String organizator;
	private int brojSajma;
	private static double tezinskiKoeficijentSajma = 1.0;

	public SajamskiEksponat(String nazivInovacije, String listaInovatora, String tehnologije, int godinaRazvoja,
			String nazivSajma, String mjestoOdrzavanja, String organizator, int brojSajma) {
		super(nazivInovacije, listaInovatora, tehnologije, godinaRazvoja);
		this.setNazivSajma(nazivSajma);
		this.setMjestoOdrzavanja(mjestoOdrzavanja);
		this.setOrganizator(organizator);
		this.setBrojSajma(brojSajma);
	}

	public String getNazivSajma() {
		return nazivSajma;
	}

	public void setNazivSajma(String nazivSajma) {
		if (nazivSajma == null || nazivSajma.isBlank())
			throw new IllegalArgumentException("nazivSajma: unos nije validan");
		this.nazivSajma = nazivSajma.trim();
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

	public int getBrojSajma() {
		return brojSajma;
	}

	public void setBrojSajma(int brojSajma) {
		if (brojSajma < 1)
			throw new IllegalArgumentException("brojSajma: unos nije validan");
		this.brojSajma = brojSajma;
	}

	public static double getTezinskiKoeficijentSajma() {
		return tezinskiKoeficijentSajma;
	}

	public static void setTezinskiKoeficijentSajma(double tezinskiKoeficijentSajma) {
		if (!Double.isFinite(tezinskiKoeficijentSajma) || tezinskiKoeficijentSajma <= 0)
			throw new IllegalArgumentException("tezinskiKoeficijentSajma: unos nije validan");
		SajamskiEksponat.tezinskiKoeficijentSajma = tezinskiKoeficijentSajma;
	}

	@Override
	public double obracunajKoeficijentInovatora(String inovator) {
		if (inovator == null || inovator.isBlank())
			throw new IllegalArgumentException("inovator: unos nije validan");
		String[] niz = getListaInovatora().split(",");
		if (niz.length == 1) {
			if (niz[0].trim().equalsIgnoreCase(inovator.trim()))
				return tezinskiKoeficijentSajma;
		} else
			for (int i = 0; i < niz.length; i++)
				if (niz[i].trim().equalsIgnoreCase(inovator.trim()))
					if (i == 0)
						return tezinskiKoeficijentSajma / 2;
					else
						return (tezinskiKoeficijentSajma / 2) / (niz.length - 1);
		return 0;
	}

	public String formatirajZapisEksponata(int stil) {
		switch (stil) {
		case 1:
			return String.format("%s. %s (%d). %d. %s, %s. Organizator: %s.", this.getListaInovatora(),
					this.getNazivInovacije(), this.getGodinaRazvoja(), this.getBrojSajma(), this.getNazivSajma(),
					this.getMjestoOdrzavanja(), this.getOrganizator());
		case 2:
			return String.format("\"%s\" - %s (%d), %s (%d), %s, %s.", this.getNazivInovacije(),
					this.getListaInovatora(), this.getGodinaRazvoja(), this.getNazivSajma(), this.getBrojSajma(),
					this.getOrganizator(), this.getMjestoOdrzavanja());
		default:
			throw new IllegalArgumentException("stil: unos nije validan");
		}
	}

	@Override
	public String toString() {
		return String.format(
				"SajamskiEksponat[nazivInovacije=%s, listaInovatora=%s, tehnologije=%s, godinaRazvoja=%d, nazivSajma=%s, mjestoOdrzavanja=%s, organizator=%s, brojSajma=%d]",
				this.getNazivInovacije(), this.getListaInovatora(), this.getTehnologije(), this.getGodinaRazvoja(),
				this.getNazivSajma(), this.getMjestoOdrzavanja(), this.getOrganizator(), this.getBrojSajma());
	}
}
