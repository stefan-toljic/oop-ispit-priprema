package d26_12_2026;

public class Ulaznica {

	private String sifra;
	private int brojSjedista;
	private double cijena;
	private char zona;
	private boolean iskoriscena;

	public Ulaznica(String sifra, int brojSjedista, double cijena, char zona, boolean iskoriscena) {
		this.setSifra(sifra);
		this.setBrojSjedista(brojSjedista);
		this.setCijena(cijena);
		this.setZona(zona);
		this.setIskoriscena(iskoriscena);
	}

	public String getSifra() {
		return sifra;
	}

	public void setSifra(String sifra) {
		if (sifra == null || sifra.isBlank())
			throw new IllegalArgumentException("Sifra nije validna");
		this.sifra = sifra.trim().replaceAll("-", "/");
	}

	public int getBrojSjedista() {
		return brojSjedista;
	}

	public void setBrojSjedista(int brojSjedista) {
		if (brojSjedista < 1 || brojSjedista > 120)
			throw new IllegalArgumentException("Broj sjedista nije validan");
		this.brojSjedista = brojSjedista;
	}

	public double getCijena() {
		return cijena;
	}

	public void setCijena(double cijena) {
		if (!Double.isFinite(cijena) || cijena <= 0)
			throw new IllegalArgumentException("Cijena nije validna");
		this.cijena = cijena;
	}

	public char getZona() {
		return zona;
	}

	public void setZona(char zona) {
		if (zona != 'A' && zona != 'B' && zona != 'C')
			throw new IllegalArgumentException("Zona nije validna");
		this.zona = zona;
	}

	public boolean isIskoriscena() {
		return iskoriscena;
	}

	public void setIskoriscena(boolean iskoriscena) {
		this.iskoriscena = iskoriscena;
	}

	public boolean isVazeca() {
		return !iskoriscena;
	}

	public double izracunajCijenu(int popust) {
		if (popust < 0 || popust > 100)
			throw new IllegalArgumentException("Popust nije validan");
		return cijena * ((100 - popust) / 100.0);
	}
}
