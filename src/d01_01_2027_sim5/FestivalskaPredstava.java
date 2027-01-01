package d01_01_2027_sim5;

public class FestivalskaPredstava extends ScenskoDjelo {

	private String nazivFestivala;
	private String grad;
	private String pozoriste;
	private int brojFestivala;
	private static double tezinskiKoeficijentFestivala = 1.0;

	public FestivalskaPredstava(String nazivPredstave, String listaGlumaca, String oznake, int godinaPremijere,
			String nazivFestivala, String grad, String pozoriste, int brojFestivala) {
		super(nazivPredstave, listaGlumaca, oznake, godinaPremijere);
		this.setNazivFestivala(nazivFestivala);
		this.setGrad(grad);
		this.setPozoriste(pozoriste);
		this.setBrojFestivala(brojFestivala);
	}

	public String getNazivFestivala() {
		return nazivFestivala;
	}

	public void setNazivFestivala(String nazivFestivala) {
		this.nazivFestivala = validiraj("setNazivFestivala", nazivFestivala);
	}

	public String getGrad() {
		return grad;
	}

	public void setGrad(String grad) {
		this.grad = validiraj("setGrad", grad);
	}

	public String getPozoriste() {
		return pozoriste;
	}

	public void setPozoriste(String pozoriste) {
		this.pozoriste = validiraj("setPozoriste", pozoriste);
	}

	public int getBrojFestivala() {
		return brojFestivala;
	}

	public void setBrojFestivala(int brojFestivala) {
		if (brojFestivala < 1)
			throw new IllegalArgumentException("setBrojFestivala: unos nije validan");
		this.brojFestivala = brojFestivala;
	}

	public static double getTezinskiKoeficijentFestivala() {
		return tezinskiKoeficijentFestivala;
	}

	public static void setTezinskiKoeficijentFestivala(double tezinskiKoeficijentFestivala) {
		if (!Double.isFinite(tezinskiKoeficijentFestivala) || tezinskiKoeficijentFestivala <= 0)
			throw new IllegalArgumentException("setTezinskiKoeficijentFestivala: unos nije validan");
		FestivalskaPredstava.tezinskiKoeficijentFestivala = tezinskiKoeficijentFestivala;
	}

	@Override
	public double obracunajKoeficijentGlumca(String glumac) {
		glumac = validiraj("obracunajKoeficijentGlumca", glumac);
		String[] g = this.getListaGlumaca().split(",");
		for (int i = 0; i < g.length; i++)
			if (g[i].trim().equalsIgnoreCase(glumac))
				if (i == 0)
					return tezinskiKoeficijentFestivala;
				else if (g.length > 1 && i == g.length - 1)
					return tezinskiKoeficijentFestivala / 2;
				else
					return tezinskiKoeficijentFestivala / g.length;
		return 0;
	}

	public String formatirajZapisPredstave(int stil) {
		switch (stil) {
		case 1:
			return String.format("%s (%d). %s. %s, %s. %d. %s.", this.getNazivPredstave(), this.getGodinaPremijere(),
					this.getListaGlumaca(), this.getPozoriste(), this.getGrad(), this.getBrojFestivala(),
					this.getNazivFestivala());
		case 2:
			return String.format("%s, \"%s\", %s (%d), %s - %s, %d.", this.getListaGlumaca(), this.getNazivPredstave(),
					this.getNazivFestivala(), this.getBrojFestivala(), this.getPozoriste(), this.getGrad(),
					this.getGodinaPremijere());
		default:
			throw new IllegalArgumentException("formatirajZapisPredstave: unos nije validan");
		}
	}

	@Override
	public String toString() {
		return String.format(
				"Predstava[predstava=%s, glumci=%s, oznake=%s, godina=%d, festival=%s, grad=%s, pozoriste=%s, broj=%d]",
				this.getNazivPredstave(), this.getListaGlumaca(), this.getOznake(), this.getGodinaPremijere(),
				this.nazivFestivala, this.grad, this.pozoriste, this.brojFestivala);
	}
}
