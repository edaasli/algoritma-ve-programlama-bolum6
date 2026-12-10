// Alıştırma-1: Klavyeden girilen sayının pozitif, negatif veya sıfır olduğunu belirleyen program.
import java.util.Scanner;

public class Alistirma_1 {

	public static void main(String[] args) {
		Scanner input = new Scanner(System.in);

		System.out.print("Bir sayi giriniz: ");
		double sayi = input.nextDouble();

		if (sayi > 0) {
			System.out.println("Girilen sayi pozitiftir.");
		} else if (sayi < 0) {
			System.out.println("Girilen sayi negatiftir.");
		} else {
			System.out.println("Girilen sayi sifirdir.");
		}
	}
}
/* örnek
Bir sayi giriniz: -45
Girilen sayi negatiftir.
*/
