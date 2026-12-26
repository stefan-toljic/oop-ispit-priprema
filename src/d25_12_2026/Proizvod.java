package d25_12_2026;

public class Proizvod {

	private String naziv;
	private double cijena;
	private int kolicina;

	public Proizvod(String naziv, double cijena, int kolicina) {
		this.setNaziv(naziv);
		this.setCijena(cijena);
		this.setKolicina(kolicina);
	}

	public String getNaziv() {
		return naziv;
	}

	public void setNaziv(String naziv) {
		if (naziv == null || naziv.isBlank())
			throw new IllegalArgumentException("Naziv nije ispravan");
		this.naziv = naziv.trim();
	}

	public double getCijena() {
		return cijena;
	}

	public void setCijena(double cijena) {
		if (!Double.isFinite(cijena) || cijena <= 0)
			throw new IllegalArgumentException("Cijena nije ispravna");
		this.cijena = cijena;
	}

	public int getKolicina() {
		return kolicina;
	}

	public void setKolicina(int kolicina) {
		if (kolicina < 0)
			throw new IllegalArgumentException("Kolicina nije ispravna");
		this.kolicina = kolicina;
	}

	public double getUkupnaVrijednost() {
		return cijena * kolicina;
	}

	public boolean isDostupan() {
		return kolicina > 0;
	}
}
