// Örnek-6.52: Klavyeden girilen x değerinin kosinüsünü belirtilen terim sayısına kadar Maclaurin serisiyle hesaplayan program.
import java.util.Scanner;

public class Ornek_6_52 {

	public static void main(String[] args) {
		Scanner input = new Scanner(System.in);

		System.out.print("x degerini (radyan) giriniz: ");
		double x = input.nextDouble();

		System.out.print("Terim sayisini giriniz: ");
		int n = input.nextInt();

		while (n <= 0) {
			System.out.print("Hatali giris! Pozitif bir terim sayisi giriniz: ");
			n = input.nextInt();
		}

		double toplam = 0.0;

		for (int i = 0; i < n; i++) {
			int us = 2 * i;
			double faktoriyel = 1.0;

			for (int j = 1; j <= us; j++) {
				faktoriyel = faktoriyel * j;
			}

			double terim = Math.pow(x, us) / faktoriyel;

			if (i % 2 == 1) {
				terim = -terim;
			}

			toplam = toplam + terim;
		}

		System.out.println("Seri acilimi ile Cos(" + x + ") = " + toplam);
	}
}
/*
x degerini (radyan) giriniz: 0
Terim sayisini giriniz: 5
Seri acilimi ile Cos(0.0) = 1.0
  */
