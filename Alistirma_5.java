// Alıştırma-5: Klavyeden girilen sıcaklığa göre maddenin durumunu (katı, sıvı veya gaz) gösteren program.
import java.util.Scanner;

public class Alistirma_5 {

	public static void main(String[] args) {
		Scanner input = new Scanner(System.in);

		System.out.print("Sicaklik degerini (C) giriniz: ");
		double sicaklik = input.nextDouble();

		if (sicaklik <= 0) {
			System.out.println("Maddenin durumu: Kati");
		} else if (sicaklik < 100) {
			System.out.println("Maddenin durumu: Sivi");
		} else {
			System.out.println("Maddenin durumu: Gaz");
		}
	}
}
/*
Sicaklik degerini (C) giriniz: 15
Maddenin durumu: Sivi
  */
