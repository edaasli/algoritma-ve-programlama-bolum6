// Alıştırma-20: Klavyeden girilen x değerine ve terim sayısına göre Cosh(x) seri açılımını hesaplayan program.
import java.util.Scanner;

public class Alistirma_20 {

	public static void main(String[] args) {
		Scanner input = new Scanner(System.in);

		System.out.print("x degerini giriniz: ");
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
			toplam = toplam + terim;
		}

		System.out.println("Seri acilimi ile Cosh(" + x + ") = " + toplam);
	}
}
/*
x degerini giriniz: 5
Terim sayisini giriniz: 3
Seri acilimi ile Cosh(5.0) = 39.54166666666667
  */
