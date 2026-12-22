package d20_12_2026;

import java.util.Scanner;

public class Main {

	public static void main(String args[]) {
//		System.out.println("hello world");
//		v1();
//		v2();
//		try {
//			v3();
//		} catch (IllegalArgumentException e) {
//			System.out.println("Greska: " + e.getMessage());
//		}
		v4();
	}

	private static void v1() {
		Scanner sc = new Scanner(System.in);
		System.out.println("Unesi A:");
		int a = sc.nextInt();
		System.out.println("Unesi B:");
		int b = sc.nextInt();
		double zbir, proizvod, kolicnik;
		zbir = a + b;
		proizvod = a * b;
		kolicnik = (double) a / b;
		System.out.println("Zbir: " + zbir);
		System.out.println("Proizvod: " + proizvod);
		System.out.printf("Kolicnik: %.2f", kolicnik);
		sc.close();
	}

	private static void v2() {
		Scanner sc = new Scanner(System.in);
		System.out.println("Broj sekundi:");
		int sekunde = sc.nextInt();
		// 1x sat = 60x min = 3600x sek
		int sati = sekunde / 3600;
		int minuti = (sekunde % 3600) / 60;
		sekunde %= 60;
		System.out.printf("%02d:%02d:%02d", sati, minuti, sekunde);
		sc.close();
	}

	private static void v3() {
		Scanner sc = new Scanner(System.in);
		String ocjena;
		System.out.println("Broj bodova:");
		int broj = sc.nextInt();
		sc.close();
		if (broj < 0 || broj > 100)
			throw new IllegalArgumentException("Neispravan unos");
		if (broj < 50)
			ocjena = "F";
		else if (broj < 60)
			ocjena = "E";
		else if (broj < 70)
			ocjena = "D";
		else if (broj < 80)
			ocjena = "C";
		else if (broj < 90)
			ocjena = "B";
		else
			ocjena = "A";
		System.out.println("Ocjena: " + ocjena);
	}

	// VELIKI_NAPOR + ONLINE_HELP = OVO_NE_ZNAM_DOBRO
	private static void v4() {
		Scanner sc = new Scanner(System.in);
		int broj = 0;
		while (broj <= 0) {
			try {
				System.out.println("Broj:");
				broj = Integer.parseInt(sc.nextLine().trim());
				if (broj <= 0) {
					throw new IllegalArgumentException("Broj mora biti pozitivan");
				}
			} catch (NumberFormatException e) {
				System.out.println("Unos mora biti cijeli broj");
			} catch (IllegalArgumentException e) {
				System.out.println(e.getMessage());
			}
		}
		sc.close();
		int brojCifara = 0, zbirCifara = 0, parneCifre = 0;
		while (broj > 0) {
			brojCifara++;
			zbirCifara += broj % 10;
			if ((broj % 10) % 2 == 0)
				parneCifre++;
			broj /= 10;
		}
		System.out.println(
				"Broj cifara: " + brojCifara + "\nZbir cifara: " + zbirCifara + "\nParnih cifara: " + parneCifre);
	}
}
