package d26_12_2026;

public class Rezervacija {

	private String sifra;
	private int brojGostiju;
	private double cijenaPoNoci;
	private char tipSobe;
	private boolean otkazana;

	public Rezervacija(String sifra, int brojGostiju, double cijenaPoNoci, char tipSobe, boolean otkazana) {
		this.setSifra(sifra);
		this.setBrojGostiju(brojGostiju);
		this.setCijenaPoNoci(cijenaPoNoci);
		this.setTipSobe(tipSobe);
		this.setOtkazana(otkazana);
	}

	public String getSifra() {
		return sifra;
	}

	public void setSifra(String sifra) {
		if (sifra == null || sifra.isBlank())
			throw new IllegalArgumentException("Sifra nije validna");
		this.sifra = sifra.trim().replace('_', '-');
	}

	public int getBrojGostiju() {
		return brojGostiju;
	}

	public void setBrojGostiju(int brojGostiju) {
		if (brojGostiju < 1 || brojGostiju > 6)
			throw new IllegalArgumentException("Broj gostiju nije validan");
		this.brojGostiju = brojGostiju;
	}

	public double getCijenaPoNoci() {
		return cijenaPoNoci;
	}

	public void setCijenaPoNoci(double cijenaPoNoci) {
		if (!Double.isFinite(cijenaPoNoci) || cijenaPoNoci <= 0)
			throw new IllegalArgumentException("Cijena po noci nije validna");
		this.cijenaPoNoci = cijenaPoNoci;
	}

	public char getTipSobe() {
		return tipSobe;
	}

	public void setTipSobe(char tipSobe) {
		if (tipSobe != 'S' && tipSobe != 'D' && tipSobe != 'A')
			throw new IllegalArgumentException("Tip sobe nije validan");
		this.tipSobe = tipSobe;
	}

	public boolean isOtkazana() {
		return otkazana;
	}

	public void setOtkazana(boolean otkazana) {
		this.otkazana = otkazana;
	}
	
	public boolean isAktivna() {
		return !otkazana;
	}

	public double izracunajCijenu(int brojNoci) {
		if (brojNoci < 1 || brojNoci > 30)
			throw new IllegalArgumentException("Broj noci nije validan");
		return cijenaPoNoci * brojNoci;
	}
}
