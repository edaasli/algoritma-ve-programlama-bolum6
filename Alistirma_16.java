// Alıştırma-16: Klavyeden girilen iki doğrunun birbirine göre durumunu (dik, paralel veya kesişiyor) bulan program.
import java.util.Scanner;

public class Alistirma_16 {

	public static void main(String[] args) {
		Scanner input = new Scanner(System.in);

		System.out.print("1. dogrunun egimini (m1) giriniz: ");
		double m1 = input.nextDouble();

		System.out.print("1. dogrunun sabit terimini (n1) giriniz: ");
		double n1 = input.nextDouble();

		System.out.print("2. dogrunun egimini (m2) giriniz: ");
		double m2 = input.nextDouble();

		System.out.print("2. dogrunun sabit terimini (n2) giriniz: ");
		double n2 = input.nextDouble();

		if (m1 == m2 && n1 == n2) {
			System.out.println("Bu iki dogru cakisiktir.");
		} else if (m1 == m2) {
			System.out.println("Bu iki dogru birbirine paraleldir.");
		} else if (m1 * m2 == -1) {
			System.out.println("Bu iki dogru birbirine diktir.");
		} else {
			System.out.println("Bu iki dogru bir noktada kesisir.");
		}
	}
}
/*
1. dogrunun egimini (m1) giriniz: 5
1. dogrunun sabit terimini (n1) giriniz: 3
2. dogrunun egimini (m2) giriniz: 6
2. dogrunun sabit terimini (n2) giriniz: 4
Bu iki dogru bir noktada kesisir.
  */
