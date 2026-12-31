package d31_12_2026_sim4;

public class PoglavljeZbornika extends StrucniTekst {

	private String nazivZbornika;
	private String izdavac;
	private int prvaStrana, posljednjaStrana;
	private static double tezinskiKoeficijentZbornika = 1.0;

	public PoglavljeZbornika(String naslovPoglavlja, String listaAutora, String oblasti, int godinaIzdavanja,
			String nazivZbornika, String izdavac, int prvaStrana, int posljednjaStrana) {
		super(naslovPoglavlja, listaAutora, oblasti, godinaIzdavanja);
		this.setNazivZbornika(nazivZbornika);
		this.setIzdavac(izdavac);
		this.setPrvaStrana(prvaStrana);
		this.setPosljednjaStrana(posljednjaStrana);
	}

	public String getNazivZbornika() {
		return nazivZbornika;
	}

	public void setNazivZbornika(String nazivZbornika) {
		if (nazivZbornika == null || nazivZbornika.isBlank())
			throw new IllegalArgumentException("nazivZbornika: unos nije validan");
		this.nazivZbornika = nazivZbornika.trim();
	}

	public String getIzdavac() {
		return izdavac;
	}

	public void setIzdavac(String izdavac) {
		if (izdavac == null || izdavac.isBlank())
			throw new IllegalArgumentException("izdavac: unos nije validan");
		this.izdavac = izdavac.trim();
	}

	public int getPrvaStrana() {
		return prvaStrana;
	}

	public void setPrvaStrana(int prvaStrana) {
		if (prvaStrana < 1 || (posljednjaStrana != 0 && prvaStrana > posljednjaStrana))
			throw new IllegalArgumentException("prvaStrana: unos nije validan");
		this.prvaStrana = prvaStrana;
	}

	public int getPosljednjaStrana() {
		return posljednjaStrana;
	}

	public void setPosljednjaStrana(int posljednjaStrana) {
		if (posljednjaStrana < prvaStrana || posljednjaStrana < 1)
			throw new IllegalArgumentException("posljednjaStrana: unos nije validan");
		this.posljednjaStrana = posljednjaStrana;
	}

	public static double getTezinskiKoeficijentZbornika() {
		return tezinskiKoeficijentZbornika;
	}

	public static void setTezinskiKoeficijentZbornika(double tezinskiKoeficijentZbornika) {
		if (!Double.isFinite(tezinskiKoeficijentZbornika) || tezinskiKoeficijentZbornika <= 0)
			throw new IllegalArgumentException("tezinskiKoeficijentZbornika: unos nije validan");
		PoglavljeZbornika.tezinskiKoeficijentZbornika = tezinskiKoeficijentZbornika;
	}

	@Override
	public double obracunajKoeficijentAutora(String autor) {
		if (autor == null || autor.isBlank())
			throw new IllegalArgumentException("autor: unos nije validan");
		String[] autori = this.getListaAutora().split(",");
		for (int i = 0; i < autori.length; i++)
			if (autori[i].trim().equalsIgnoreCase(autor.trim()))
				if (i == autori.length - 1)
					return tezinskiKoeficijentZbornika;
				else
					return tezinskiKoeficijentZbornika / autori.length;

		return 0;
	}

	public String formatirajZapisPoglavlja(int stil) {
		switch (stil) {
		case 1:
			return String.format("%s. %s. U: %s, %s, %d, str. %d-%d.", this.getListaAutora(), this.getNaslovPoglavlja(),
					this.getNazivZbornika(), this.getIzdavac(), this.getGodinaIzdavanja(), this.getPrvaStrana(),
					this.getPosljednjaStrana());
		case 2:
			return String.format("%s (%d), \"%s\", %s, %s (str. %d-%d).", this.getListaAutora(),
					this.getGodinaIzdavanja(), this.getNaslovPoglavlja(), this.getNazivZbornika(), this.getIzdavac(),
					this.getPrvaStrana(), this.getPosljednjaStrana());
		default:
			throw new IllegalArgumentException("stil: unos nije validan");
		}
	}

	@Override
	public String toString() {
		return String.format(
				"PoglavljeZbornika[poglavlje=%s, autori=%s, oblasti=%s, godina=%d, zbornik=%s, izdavac=%s, prvaStr=%d, posljStr=%d]",
				this.getNaslovPoglavlja(), this.getListaAutora(), this.getOblasti(), this.getGodinaIzdavanja(),
				this.getNazivZbornika(), this.getIzdavac(), this.getPrvaStrana(), this.getPosljednjaStrana());
	}
}
