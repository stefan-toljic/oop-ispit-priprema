package d21_12_2026;

import java.util.Scanner;
import java.util.function.Function;
import java.util.function.Predicate;

public class Main {

	public static void main(String args[]) {
//		v1();
//		v2();
//		v3b();	// CUDNO
//		v3c();	// CUDNO
//		v4();
		v5();
	}
	
	private static void v1() {
		Scanner sc = new Scanner(System.in); int broj = 0;
		while (broj <= 0) {
			try { System.out.println("Broj:");
				broj = Integer.parseInt(sc.nextLine().trim());
				if (broj <= 0) throw new IllegalArgumentException(
					"Broj mora biti veci od 0");
			} catch (NumberFormatException e) {
				System.out.println("Unos mora biti cijeli broj");
			} catch (IllegalArgumentException e) {
			System.out.println(e.getMessage()); 
			}
		} sc.close(); System.out.println("Broj: " + broj);
	}
	
	// LOSI_UNOSI:
	//	1. Nije broj				abcd
	//	2. Nije izmedju 0 i 100		-1, 101
	//	3. Nije djeljiv sa 0.5		27.3
	private static void v2() {
		Scanner sc = new Scanner(System.in);
		double broj = 0; boolean validan = false;
		while (!validan) {
			try { System.out.println("Broj:");
			broj = Double.parseDouble(sc.nextLine().trim());
				if (broj < 0 || broj > 100) throw
					new IllegalArgumentException(
					"Broj mora biti izmedju 0 i 100");
				if ((broj % 0.5) != 0) throw
					new IllegalArgumentException(
					"Broj mora biti djeljiv sa 0.5");
				validan = true;
			} catch (NumberFormatException e) {
				System.out.println("Unos mora biti broj");
			} catch (IllegalArgumentException e) {
				System.out.println(e.getMessage());
			}
		} System.out.println("Broj: " + broj); sc.close();
	}
	
	// LOSI_UNOSI:
	//	1. Ime:		manje od dva karaktera
	//	2. Godine:	17, 66, abcd
	//	3. Prosjek:	5.9, 10.1, abcd
	private static void v3a() {
		// INFORMACIJE_O_STUDENTU
		String ime = null;		// Najmanje 2 karaktera +
		int godine = 0;		// 18-65				+
		double prosjek = 0;	// 6-10					+
		boolean validan = false;
		Scanner sc = new Scanner(System.in); while (!validan) {
			try { System.out.println("Ime:"); ime = sc.nextLine();
				if (ime == null || ime.length() < 2) throw new
					IllegalArgumentException("Ime nema najmanje 2 karaktera");
				System.out.println("Godine:"); godine = Integer.parseInt(
					sc.nextLine().trim());
				if (godine < 18 || godine > 65) throw new 
					IllegalArgumentException("Godine moraju biti izmedju"
						+ " 18 i 65");
				System.out.println("Prosjek"); prosjek = Double.parseDouble(
					sc.nextLine().trim());
				if (prosjek < 6 || prosjek > 10) throw new
					IllegalArgumentException("Prosjek mora biti izmedju"
						+ "6 i 10");
				validan = true;
			} catch (NumberFormatException e) {
				System.out.println("Unos nije broj");
			} catch (IllegalArgumentException e) {
				System.out.println(e.getMessage());
			} 
		} System.out.println("Ime: " + ime + "\nGodine: " + godine
			+ "\nProsjek: " + prosjek); sc.close();
	} // OVO_JE_LOSE: ZASTO? Zato sto los unos ponisti dobre prethodne unose
	
	// TESTIRANJE: GENERICKI PRISTUP
	private static void v3b() {
		Scanner sc = new Scanner(System.in);
		String ime = unesi(sc, "Ime:",
			s -> s,
			s -> s != null && s.trim().length() >= 2);
		int godine = unesi(sc, "Godine:",
			Integer::parseInt,
			g -> g >= 18 && g <= 65);
		double prosjek = unesi(sc, "Prosjek:",
			Double::parseDouble,
			p -> p >= 6 && p <= 10);
		System.out.println("\nIme: " + ime + "\nGodine: " + godine
			+ "\nProsjek: " + prosjek);
	}
	private static <T> T unesi(
			Scanner sc,
			String poruka,
			Function<String, T> parser,
			Predicate<T> validator) {
		
		while (true) {
			try {
				System.out.println(poruka);
				T podatak = parser.apply(sc.nextLine().trim());
				if (!validator.test(podatak))
					throw new IllegalArgumentException("Neispravan unos");
				return podatak;
			} catch (IllegalArgumentException e) {
				System.out.println(e.getMessage());
			}
		}
	}
	// TESTIRANJE: OVAKO_TREBA_DA_SE_RADI
	private static <T> T vrati(T podatak) {
		return podatak;
	}
	private static void v3c() {
		// GENERICKI_TIP
		String ime = vrati("Stefan");
		Integer godine = vrati(21);
		Double prosjek = vrati(9.5);
		System.out.println("Ime: " + ime);
		System.out.println("Godine: " + godine);
		System.out.println("Prosjek: " + prosjek);
		// TRANSFORMACIJA_PODATAKA
		Function<String, Integer> parserInt = Integer::parseInt;
		Function<String, Double> parserDouble = Double::parseDouble;
		godine = parserInt.apply("25");
		prosjek = parserDouble.apply("9.99");
		System.out.println("\nGodine: " + godine);
		System.out.println("Prosjek: " + prosjek);
		// PROVJERA_USLOVA
		Predicate<Integer> validator = x -> x > 0;
		String unos0 = "25", unos1 = "-5";
		System.out.println("\n" + validator.test(parserInt.apply(unos0)));
		System.out.println(validator.test(parserInt.apply(unos1)));
	}
	
	private static void v4() {
		String ime = null;
		int godine = 0;
		double prosjek = 0.0;
		Scanner sc = new Scanner(System.in);
		boolean validno = false;
		/* IME */ while (!validno) {
			try { System.out.println("Ime:");
				ime = sc.nextLine().trim();
				if (ime == null || ime.length() < 2)
					throw new IllegalArgumentException(
						"Ime mora da ima najmanje dva karaktera");
				validno = true;
			} catch (IllegalArgumentException e) {
				System.out.println(e.getMessage());
			}
		} validno = false; /* GODINE */ while (!validno) {
			try { System.out.println("Godine:");
				godine = Integer.parseInt(sc.nextLine().trim());
				if (godine < 18 || godine > 65)
					throw new IllegalArgumentException(
						"Godine moraju da budu od 18 do 65");
				validno = true;
			} catch (NumberFormatException e) {
				System.out.println("Unos mora da bude broj");
			} catch (IllegalArgumentException e) {
				System.out.println(e.getMessage());
			}
		} validno = false; /* PROSJEK */ while (!validno) {
			try { System.out.println("Prosjek");
				prosjek = Double.parseDouble(sc.nextLine().trim());
				if (Double.isNaN(prosjek) || prosjek < 6 || prosjek > 10)
					throw new IllegalArgumentException(
						"Prosjek mora da bude od 6 do 10");
				validno = true; System.out.println();
			} catch (NumberFormatException e) {
				System.out.println("Unos mora da bude broj");
			} catch (IllegalArgumentException e) {
				System.out.println(e.getMessage());
			}
		} sc.close(); System.out.println("Ime: " + ime + "\nGodine: "
			+ godine + "\nProsjek: " + prosjek);
	}
	
	private static void v5() {
		Scanner sc = new Scanner(System.in);
		int broj = 0;
		boolean validno = false, prost = true;
		while (!validno) {
			try { System.out.println("Broj:");
				broj = Integer.parseInt(sc.nextLine().trim());
				if (broj < 1) 
					throw new IllegalArgumentException(
						"Broj mora da bude prirodan");
				for (int i = 2; i <= Math.sqrt(broj); i++)
					if (broj % i == 0) {
						prost = false; break;
					} validno = true;
			} catch (NumberFormatException e) {
				System.out.println("Unos mora da bude broj");
			} catch (IllegalArgumentException e) {
				System.out.println(e.getMessage());
			} if (broj == 1) prost = false;
		} sc.close(); System.out.println(prost ? "Jeste" : "Nije");
	}
}
