package d26_12_2026;

public class Vozilo {

	private String registracija;
	private int brojSjedista;
	private double cijenaPoDanu;
	private char kategorija;
	private boolean iznajmljeno;
	
	public Vozilo(String registracija, int brojSjedista, double cijenaPoDanu, char kategorija, boolean iznajmljeno) {
		this.setRegistracija(registracija);
		this.setBrojSjedista(brojSjedista);
		this.setCijenaPoDanu(cijenaPoDanu);
		this.setKategorija(kategorija);
		this.setIznajmljeno(iznajmljeno);
	}
	
	public String getRegistracija() {
		return registracija;
	}
	public void setRegistracija(String registracija) {
		if (registracija == null || registracija.isBlank())
			throw new IllegalArgumentException("Registracija nije validna");
		this.registracija = registracija.toUpperCase().trim();
	}
	public int getBrojSjedista() {
		return brojSjedista;
	}
	public void setBrojSjedista(int brojSjedista) {
		if (brojSjedista < 2 || brojSjedista > 9)
			throw new IllegalArgumentException("Broj sjedista nije validan");
		this.brojSjedista = brojSjedista;
	}
	public double getCijenaPoDanu() {
		return cijenaPoDanu;
	}
	public void setCijenaPoDanu(double cijenaPoDanu) {
		if (!Double.isFinite(cijenaPoDanu) || cijenaPoDanu <= 0)
			throw new IllegalArgumentException("Cijena po danu nije validna");
		this.cijenaPoDanu = cijenaPoDanu;
	}
	public char getKategorija() {
		return kategorija;
	}
	public void setKategorija(char kategorija) {
		if (kategorija != 'A' && kategorija != 'B' && kategorija != 'C')
			throw new IllegalArgumentException("Kategorija nije validna");
		this.kategorija = kategorija;
	}
	public boolean isIznajmljeno() {
		return iznajmljeno;
	}
	public void setIznajmljeno(boolean iznajmljeno) {
		this.iznajmljeno = iznajmljeno;
	}
	
	public boolean isDostupno() {
		return !iznajmljeno;
	}
	
	public double izracunajCijenu(int brojDana) {
		if (brojDana <= 0)
			throw new IllegalArgumentException("Broj dana nije validan");
		return cijenaPoDanu * brojDana;
	}
}
