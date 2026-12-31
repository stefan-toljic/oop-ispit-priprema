package d31_12_2026_sim3;

import java.util.ArrayList;

public abstract class Inovacija {

	private String nazivInovacije;
	private String listaInovatora;
	private String tehnologije;
	private int godinaRazvoja;

	public Inovacija(String nazivInovacije, String listaInovatora, String tehnologije, int godinaRazvoja) {
		this.setNazivInovacije(nazivInovacije);
		this.setListaInovatora(listaInovatora);
		this.setTehnologije(tehnologije);
		this.setGodinaRazvoja(godinaRazvoja);
	}

	public String getNazivInovacije() {
		return nazivInovacije;
	}

	public void setNazivInovacije(String nazivInovacije) {
		if (nazivInovacije == null || nazivInovacije.isBlank())
			throw new IllegalArgumentException("nazivInovacije: unos nije validan");
		this.nazivInovacije = nazivInovacije.trim();
	}

	public String getListaInovatora() {
		return listaInovatora;
	}

	public void setListaInovatora(String listaInovatora) {
		if (listaInovatora == null || listaInovatora.isBlank())
			throw new IllegalArgumentException("listaInovatora: unos nije validan");
		for (String inovator : listaInovatora.split(",", -1)) {
			String[] imePrezime = inovator.trim().split("\\s+");
			if (imePrezime.length < 2)
				throw new IllegalArgumentException("inovator: mora da ima ime i prezime");
			for (String rijec : imePrezime)
				if (!rijec.matches("[a-zA-Z]+"))
					throw new IllegalArgumentException("imePrezime: mora da ima samo slova");
		}
		this.listaInovatora = listaInovatora.trim();
	}

	public String getTehnologije() {
		return tehnologije;
	}

	public void setTehnologije(String tehnologije) {
		if (tehnologije == null || tehnologije.isBlank())
			throw new IllegalArgumentException("tehnologije: unos nije validan");
		this.tehnologije = tehnologije.trim();
	}

	public int getGodinaRazvoja() {
		return godinaRazvoja;
	}

	public void setGodinaRazvoja(int godinaRazvoja) {
		if (godinaRazvoja < 1 || godinaRazvoja > 2027)
			throw new IllegalArgumentException("godinaRazvoja: unos nije validan");
		this.godinaRazvoja = godinaRazvoja;
	}

	public boolean imaTehnologiju(String tehnologija) {
		if (tehnologija == null || tehnologija.isBlank())
			throw new IllegalArgumentException("tehnologija: unos nije validan");
		String[] niz = tehnologije.split(",");
		for (String t : niz)
			if (t.trim().equalsIgnoreCase(tehnologija.trim()))
				return true;
		return false;
	}

	public static Inovacija[] pretrazi(Inovacija[] niz, String t1, String t2) {
		if (niz == null || t1 == null || t1.isBlank() || t2 == null || t2.isBlank())
			throw new IllegalArgumentException("niz, t1, t2: unos nije validan");
		ArrayList<Inovacija> lista = new ArrayList<>();
		for (Inovacija i : niz)
			if (i != null && !lista.contains(i) && (i.imaTehnologiju(t1) || i.imaTehnologiju(t2)))
				lista.add(i);
		return lista.toArray(new Inovacija[0]);
	}

	public abstract double obracunajKoeficijentInovatora(String inovator);
}
