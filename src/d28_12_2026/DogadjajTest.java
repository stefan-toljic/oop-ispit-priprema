package d28_12_2026;

public class DogadjajTest {

	public static final String NAZIV = "Naziv";
	public static final String PREDAVACI = "Predavaci";
	public static final String RIJECI = "KljucneRijeci";
	public static final int GODINA = 2000;
	public static final String GRAD = "Grad";
	public static final String ORGANIZATOR = "Organizator";
	public static final int TRAJANJE = 1;

	public static void main(String args[]) {
		
		String[] rijeci = {
			    "Java, Swing",
			    "JavaScript, HTML",
			    "OOP, Java"
			};
		Dogadjaj[] dogadjaji = new Dogadjaj[3];
		for (int i = 0; i < dogadjaji.length; i++) {
			dogadjaji[i] = new Seminar(NAZIV + i, PREDAVACI + i, rijeci[i], GODINA + i, GRAD + i, ORGANIZATOR + i,
					TRAJANJE + i);
			System.out.println("[" + i + "]: " + dogadjaji[i].getNaziv());
			System.out.println("[" + i + "]: " + dogadjaji[i].formatiraj(2));
			if (dogadjaji[i].imaKljucnuRijec("Java"))
				System.out.println("[" + i + "]: [K.R.] " + dogadjaji[i].getNaziv());
			System.out.println("---");
		}
	}
}
