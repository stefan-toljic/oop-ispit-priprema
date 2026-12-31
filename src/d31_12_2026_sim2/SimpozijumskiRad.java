package d31_12_2026_sim2;

public class SimpozijumskiRad extends NaucniPrilog {

	private String nazivSimpozijuma;
	private String mjestoOdrzavanja;
	private String organizator;
	private int brojSimpozijuma;
	private static double tezinskiKoeficijentSimpozijuma = 1.0;

	public SimpozijumskiRad(String nazivRada, String listaAutora, String kljucneRijeci, int godinaObjave,
			String nazivSimpozijuma, String mjestoOdrzavanja, String organizator, int brojSimpozijuma) {
		super(nazivRada, listaAutora, kljucneRijeci, godinaObjave);
		this.setNazivSimpozijuma(nazivSimpozijuma);
		this.setMjestoOdrzavanja(mjestoOdrzavanja);
		this.setOrganizator(organizator);
		this.setBrojSimpozijuma(brojSimpozijuma);
	}

	public String getNazivSimpozijuma() {
		return nazivSimpozijuma;
	}

	public void setNazivSimpozijuma(String nazivSimpozijuma) {
		if (nazivSimpozijuma == null || nazivSimpozijuma.isBlank())
			throw new IllegalArgumentException("nazivSimpozijuma: unos nije validan");
		this.nazivSimpozijuma = nazivSimpozijuma.trim();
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

	public int getBrojSimpozijuma() {
		return brojSimpozijuma;
	}

	public void setBrojSimpozijuma(int brojSimpozijuma) {
		if (brojSimpozijuma < 1)
			throw new IllegalArgumentException("brojSimpozijuma: unos nije validan");
		this.brojSimpozijuma = brojSimpozijuma;
	}

	public static double getTezinskiKoeficijentSimpozijuma() {
		return tezinskiKoeficijentSimpozijuma;
	}

	public static void setTezinskiKoeficijentSimpozijuma(double tezinskiKoeficijentSimpozijuma) {
		if (!Double.isFinite(tezinskiKoeficijentSimpozijuma) || tezinskiKoeficijentSimpozijuma <= 0)
			throw new IllegalArgumentException("tezinskiKoeficijentSimpozijuma: unos nije validan");
		SimpozijumskiRad.tezinskiKoeficijentSimpozijuma = tezinskiKoeficijentSimpozijuma;
	}

	@Override
	public double obracunajKoeficijentAutora(String autor) {
		if (autor == null || autor.isBlank())
			throw new IllegalArgumentException("autor: unos nije validan");
		String[] a = this.getListaAutora().split(",");
		for (int i = 0; i < a.length; i++)
			if (a[i].trim().equalsIgnoreCase(autor.trim()))
				if (i == 0 || i == a.length - 1)
					return tezinskiKoeficijentSimpozijuma;
				else
					return tezinskiKoeficijentSimpozijuma / a.length;
		return 0;
	}

	public String formatirajZapisRada(int stil) {
		switch (stil) {
		case 1:
			return String.format("%s. %s. %d. %s, %s, %d.", this.getListaAutora(), this.getNazivRada(),
					this.getBrojSimpozijuma(), this.getNazivSimpozijuma(), this.getMjestoOdrzavanja(),
					this.getGodinaObjave());
		case 2:
			return String.format("%s (%d), \"%s\", %s (%d), %s.", this.getListaAutora(), this.getGodinaObjave(),
					this.getNazivRada(), this.getNazivSimpozijuma(), this.getBrojSimpozijuma(),
					this.getMjestoOdrzavanja());
		default:
			throw new IllegalArgumentException("stil: unos nije validan");
		}
	}

	@Override
	public String toString() {
		return String.format(
				"SimpozijumskiRad[nazivRada=%s, listaAutora=%s, kljucneRijeci=%s, godinaObjave=%d, nazivSimpozijuma=%s, mjestoOdrzavanja=%s, organizator=%s, brojSimpozijuma=%d]",
				this.getNazivRada(), this.getListaAutora(), this.getKljucneRijeci(), this.getGodinaObjave(),
				this.nazivSimpozijuma, this.mjestoOdrzavanja, this.organizator, this.brojSimpozijuma);
	}
}
